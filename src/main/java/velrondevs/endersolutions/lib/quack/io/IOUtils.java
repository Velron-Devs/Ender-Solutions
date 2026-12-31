package velrondevs.endersolutions.lib.quack.io;

import javax.annotation.WillNotClose;
import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermission;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class IOUtils {

    private static final ThreadLocal<byte[]> arrayCache = ThreadLocal.withInitial(() -> new byte[32 * 1024]);
    private static final ThreadLocal<ByteBuffer> directBufferCache = ThreadLocal.withInitial(() -> ByteBuffer.allocateDirect(16 * 1024));
    private static final Map<String, String> jfsArgsCreate = Collections.singletonMap("create", "true");

    public static byte[] getCachedBuffer() {
        return arrayCache.get();
    }

    public static void copy(@WillNotClose InputStream is, @WillNotClose OutputStream os) throws IOException {
        byte[] buffer = arrayCache.get();
        int len;
        while ((len = is.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }
    }

    public static void copy(@WillNotClose ReadableByteChannel rc, @WillNotClose WritableByteChannel wc) throws IOException {
        ByteBuffer buffer = directBufferCache.get();
        buffer.clear();
        while (rc.read(buffer) != -1) {
            buffer.flip();
            while (buffer.hasRemaining()) {
                wc.write(buffer);
            }
            buffer.clear();
        }
    }

    public static void fill(@WillNotClose ReadableByteChannel channel, ByteBuffer buffer) throws IOException {
        int toRead = buffer.remaining();
        int read = 0;
        int len;
        while (buffer.hasRemaining() && (len = channel.read(buffer)) != -1) {
            read += len;
        }
        if (read < toRead) {
            throw new EOFException("Expected " + toRead + " Got " + read);
        }
    }

    public static byte[] toBytes(@WillNotClose InputStream is) throws IOException {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        copy(is, os);
        return os.toByteArray();
    }

    public static List<String> readAll(byte[] bytes) throws IOException {
        return readAll(bytes, StandardCharsets.UTF_8);
    }

    public static List<String> readAll(byte[] bytes, Charset charset) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes), charset))) {
            return reader.lines().collect(Collectors.toList());
        }
    }

    public static String readAll(Path path) throws IOException {
        return readAll(path, StandardCharsets.UTF_8);
    }

    public static String readAll(Path path, Charset charset) throws IOException {
        return new String(Files.readAllBytes(path), charset);
    }

    public static Path makeParents(Path path) throws IOException {
        path = path.toAbsolutePath();
        Path parent = path.getParent();
        if (Files.notExists(parent)) {
            Files.createDirectories(parent);
        }
        return path;
    }

    public static FileSystem getJarFileSystem(Path path, boolean create) throws IOException {
        return getJarFileSystem(path.toUri(), create);
    }

    public static FileSystem getJarFileSystem(URI path, boolean create) throws IOException {
        URI jarURI;
        try {
            jarURI = new URI("jar:file", null, path.getPath(), "");
        } catch (URISyntaxException e) {
            throw new IOException(e);
        }
        return getFileSystem(jarURI, create ? jfsArgsCreate : Collections.emptyMap());
    }

    public static FileSystem getFileSystem(URI uri) throws IOException {
        return getFileSystem(uri, Collections.emptyMap());
    }

    public static FileSystem getFileSystem(URI uri, Map<String, ?> env) throws IOException {
        FileSystem fs;
        boolean owner = true;
        try {
            fs = FileSystems.newFileSystem(uri, env);
        } catch (FileSystemAlreadyExistsException e) {
            fs = FileSystems.getFileSystem(uri);
            owner = false;
        }
        return owner ? fs : protectClose(fs);
    }

    public static FileSystem protectClose(FileSystem fs) {
        return new DelegateFileSystem(fs) {
            @Override
            public void close() {
            }
        };
    }

    public static InputStream protectClose(InputStream is) {
        return new FilterInputStream(is) {
            @Override
            public void close() {
            }
        };
    }

    public static OutputStream protectClose(OutputStream os) {
        return new FilterOutputStream(os) {
            @Override
            public void close() {
            }
        };
    }

    public static void stripJar(Path input, Path output, Predicate<Path> predicate) throws IOException {
        if (Files.notExists(input)) throw new FileNotFoundException("Input not found. " + input);
        if (Files.exists(output)) throw new IOException("Output already exists. " + output);

        try (FileSystem inFs = getJarFileSystem(input, true);
             FileSystem outFs = getJarFileSystem(output, true)
        ) {
            Path inRoot = inFs.getPath("/");
            Path outRoot = outFs.getPath("/");
            Files.walkFileTree(inRoot, new CopyingFileVisitor(inRoot, outRoot, predicate));
        }
    }

    public static Set<PosixFilePermission> parseMode(int mode) {
        Set<PosixFilePermission> perms = new HashSet<>();
        char[] ds = Integer.toString(mode).toCharArray();
        for (int i = ds.length - 1; i >= 0; i--) {
            int n = ds[i] - '0';
            if (i == ds.length - 1) {
                if ((n & 1) != 0) perms.add(PosixFilePermission.OTHERS_EXECUTE);
                if ((n & 2) != 0) perms.add(PosixFilePermission.OTHERS_WRITE);
                if ((n & 4) != 0) perms.add(PosixFilePermission.OTHERS_READ);
            } else if (i == ds.length - 2) {
                if ((n & 1) != 0) perms.add(PosixFilePermission.GROUP_EXECUTE);
                if ((n & 2) != 0) perms.add(PosixFilePermission.GROUP_WRITE);
                if ((n & 4) != 0) perms.add(PosixFilePermission.GROUP_READ);
            } else if (i == ds.length - 3) {
                if ((n & 1) != 0) perms.add(PosixFilePermission.OWNER_EXECUTE);
                if ((n & 2) != 0) perms.add(PosixFilePermission.OWNER_WRITE);
                if ((n & 4) != 0) perms.add(PosixFilePermission.OWNER_READ);
            }
        }
        return perms;
    }

    public static int writeMode(Set<PosixFilePermission> perms) {
        int[] segs = new int[3];
        if (perms.contains(PosixFilePermission.OTHERS_EXECUTE)) segs[2] |= 1;
        if (perms.contains(PosixFilePermission.OTHERS_WRITE)) segs[2] |= 2;
        if (perms.contains(PosixFilePermission.OTHERS_READ)) segs[2] |= 4;
        if (perms.contains(PosixFilePermission.GROUP_EXECUTE)) segs[1] |= 1;
        if (perms.contains(PosixFilePermission.GROUP_WRITE)) segs[1] |= 2;
        if (perms.contains(PosixFilePermission.GROUP_READ)) segs[1] |= 4;
        if (perms.contains(PosixFilePermission.OWNER_EXECUTE)) segs[0] |= 1;
        if (perms.contains(PosixFilePermission.OWNER_WRITE)) segs[0] |= 2;
        if (perms.contains(PosixFilePermission.OWNER_READ)) segs[0] |= 4;
        return Integer.parseInt(String.valueOf(segs[0]) + segs[1] + segs[2]);
    }
}
