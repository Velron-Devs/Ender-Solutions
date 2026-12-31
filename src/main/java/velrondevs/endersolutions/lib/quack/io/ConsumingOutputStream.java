package velrondevs.endersolutions.lib.quack.io;

import java.io.OutputStream;
import java.util.function.Consumer;

public class ConsumingOutputStream extends OutputStream {

    private final Consumer<String> consumer;
    private final StringBuilder buffer = new StringBuilder();

    public ConsumingOutputStream(Consumer<String> consumer) {
        this.consumer = consumer;
    }

    @Override
    public void write(int b) {
        char ch = (char) (b & 0xFF);
        buffer.append(ch);
        if (ch == '\n') {
            flush();
        }
    }

    @Override
    public void flush() {
        if (buffer.length() == 0) {
            return;
        }
        int endIdx = buffer.length() - 1;
        if (buffer.charAt(endIdx) == '\n') {
            if (endIdx - 1 >= 0 && buffer.charAt(endIdx - 1) == '\r') {
                endIdx--;
            }
            consumer.accept(buffer.substring(0, endIdx));
            buffer.setLength(0);
        }
    }
}
