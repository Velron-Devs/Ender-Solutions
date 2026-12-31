package velrondevs.endersolutions.lib.quack.platform;

import java.util.Locale;

public enum OperatingSystem {
    WINDOWS,
    MACOS,
    LINUX,
    SOLARIS,
    FREEBSD,
    UNKNOWN;

    private static final OperatingSystem CURRENT = parse(System.getProperty("os.name"));

    public static OperatingSystem current() {
        return CURRENT;
    }

    public static OperatingSystem parse(String name) {
        name = name.toLowerCase(Locale.ROOT);
        if (name.contains("windows")) {
            return WINDOWS;
        } else if (name.contains("linux")) {
            return LINUX;
        } else if (name.contains("osx") || name.contains("os x") || name.contains("darwin")) {
            return MACOS;
        } else if (name.contains("sunos") || name.contains("solaris")) {
            return SOLARIS;
        } else if (name.contains("freebsd")) {
            return FREEBSD;
        }
        return UNKNOWN;
    }

    public boolean isWindows() {
        return this == WINDOWS;
    }

    public boolean isMacos() {
        return this == MACOS;
    }

    public boolean isLinux() {
        return this == LINUX;
    }

    public boolean isSolaris() {
        return this == SOLARIS;
    }

    public boolean isFreebsd() {
        return this == FREEBSD;
    }

    public boolean isUnixLike() {
        return this == MACOS || this == LINUX || this == SOLARIS || this == FREEBSD;
    }

    public String exeSuffix(String file) {
        if (this == WINDOWS) {
            return file + ".exe";
        }
        return file;
    }
}
