package velrondevs.endersolutions.lib.config.parser;

import java.io.IOException;

public class ConfigParseException extends IOException {

    public ConfigParseException(String message) {
        super(message);
    }

    public ConfigParseException(String format, Object... data) {
        this(String.format(format, data));
    }

    public ConfigParseException(Throwable cause, String format, Object... data) {
        this(cause, String.format(format, data));
    }

    public ConfigParseException(Throwable cause, String message) {
        super(message, cause);
    }

    public ConfigParseException(Throwable cause) {
        super(cause);
    }

}
