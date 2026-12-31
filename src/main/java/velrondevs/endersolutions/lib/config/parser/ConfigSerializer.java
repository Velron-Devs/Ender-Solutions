package velrondevs.endersolutions.lib.config.parser;

import velrondevs.endersolutions.lib.config.ConfigCategoryImpl;

import java.io.IOException;
import java.nio.file.Path;

public interface ConfigSerializer {

    ConfigSerializer LEGACY = new LegacyConfigSerializer();
    ConfigSerializer JSON = new JsonConfigSerializer();
    ConfigSerializer TOML = new TomlConfigSerializer();

    void parse(Path file, ConfigCategoryImpl rootTag) throws IOException;

    void save(Path file, ConfigCategoryImpl rootTag) throws IOException;
}
