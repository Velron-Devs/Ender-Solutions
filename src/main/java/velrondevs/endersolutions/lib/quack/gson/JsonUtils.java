package velrondevs.endersolutions.lib.quack.gson;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import velrondevs.endersolutions.lib.quack.annotation.Requires;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@Requires ("com.google.code.gson:gson")
public class JsonUtils {

    private static final Gson GSON = new Gson();

    public static <T> T parse(Gson gson, Path path, Type t) throws IOException, JsonParseException {
        return parse(gson, Files.newInputStream(path), t);
    }

    public static <T> T parse(Gson gson, Path path, Type t, Charset charset) throws IOException, JsonParseException {
        return parse(gson, Files.newInputStream(path), t, charset);
    }

    public static <T> T parse(Gson gson, String str, Type t) throws IOException, JsonParseException {
        return parse(gson, new StringReader(str), t);
    }

    public static <T> T parse(Gson gson, InputStream is, Type t) throws IOException, JsonParseException {
        return parse(gson, is, t, StandardCharsets.UTF_8);
    }

    public static <T> T parse(Gson gson, InputStream is, Type t, Charset charset) throws IOException, JsonParseException {
        return parse(gson, new InputStreamReader(is, charset), t);
    }

    public static <T> T parse(Gson gson, Reader reader, Type t) throws IOException, JsonParseException {
        try (Reader r = reader) {
            return gson.fromJson(r, t);
        }
    }

    public static JsonElement parseRaw(Path path) throws IOException, JsonParseException {
        return parseRaw(Files.newInputStream(path));
    }

    public static JsonElement parseRaw(Path path, Charset charset) throws IOException, JsonParseException {
        return parseRaw(Files.newInputStream(path), charset);
    }

    public static JsonElement parseRaw(String str) throws IOException, JsonParseException {
        return parseRaw(new StringReader(str));
    }

    public static JsonElement parseRaw(InputStream is) throws IOException, JsonParseException {
        return parseRaw(is, StandardCharsets.UTF_8);
    }

    public static JsonElement parseRaw(InputStream is, Charset charset) throws IOException, JsonParseException {
        return parseRaw(new InputStreamReader(is, charset));
    }

    public static JsonElement parseRaw(Reader reader) throws IOException, JsonParseException {
        try (Reader r = reader) {
            return GSON.fromJson(r, JsonElement.class);
        }
    }

    public static void write(Gson gson, Path path, Object instance) throws IOException, JsonIOException {
        write(gson, path, instance, StandardCharsets.UTF_8);
    }

    public static void write(Gson gson, Path path, Object instance, Charset charset) throws IOException, JsonIOException {
        write(gson, path, instance, instance.getClass(), charset);
    }

    public static void write(Gson gson, Path path, Object instance, Type t) throws IOException, JsonIOException {
        write(gson, path, instance, t, StandardCharsets.UTF_8);
    }

    public static void write(Gson gson, Path path, Object instance, Type t, Charset charset) throws IOException, JsonIOException {
        write(gson, Files.newOutputStream(path), instance, t, charset);
    }

    public static void write(Gson gson, OutputStream os, Object instance) throws IOException, JsonIOException {
        write(gson, os, instance, StandardCharsets.UTF_8);
    }

    public static void write(Gson gson, OutputStream os, Object instance, Charset charset) throws IOException, JsonIOException {
        write(gson, os, instance, instance.getClass(), charset);
    }

    public static void write(Gson gson, OutputStream os, Object instance, Type t) throws IOException, JsonIOException {
        write(gson, os, instance, t, StandardCharsets.UTF_8);
    }

    public static void write(Gson gson, OutputStream os, Object instance, Type t, Charset charset) throws IOException, JsonIOException {
        try (Writer writer = new OutputStreamWriter(os, charset)) {
            gson.toJson(instance, t, writer);
        }
    }

    public static JsonPrimitive getAsPrimitive(JsonObject obj, String key) throws JsonParseException {
        JsonElement element = obj.get(key);
        if (element == null) throw new JsonParseException("Did not find child '" + key + "'. '" + obj + "'");
        if (!element.isJsonPrimitive()) throw new JsonParseException("Expected Json Primitive. Got: '" + element + "'");
        return element.getAsJsonPrimitive();
    }

    @Nullable
    public static JsonPrimitive getAsPrimitiveOrNull(JsonObject obj, String key) {
        JsonElement element = obj.get(key);
        if (element == null) return null;
        if (!element.isJsonPrimitive()) return null;
        return element.getAsJsonPrimitive();
    }

    public static int getInt(JsonObject obj, String key) throws JsonParseException {
        JsonPrimitive prim = getAsPrimitive(obj, key);
        if (!prim.isNumber()) throw new JsonParseException("Expected Number. Got: '" + prim + "'");
        return prim.getAsInt();
    }

    public static int getInt(JsonObject obj, String key, int default_) {
        JsonPrimitive prim = getAsPrimitiveOrNull(obj, key);
        if (prim == null) return default_;
        if (!prim.isNumber()) return default_;
        return prim.getAsInt();
    }

    public static String getString(JsonObject obj, String key) throws JsonParseException {
        JsonPrimitive prim = getAsPrimitive(obj, key);
        if (!prim.isString()) throw new JsonParseException("Expected String. Got: '" + prim + "'");
        return prim.getAsString();
    }

    @Nullable
    @Contract ("_,_,!null->!null")
    public static String getString(JsonObject obj, String key, @Nullable String default_) {
        JsonPrimitive prim = getAsPrimitiveOrNull(obj, key);
        if (prim == null) return default_;
        if (!prim.isString()) return default_;
        return prim.getAsString();
    }
}
