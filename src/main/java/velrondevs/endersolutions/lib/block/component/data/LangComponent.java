package velrondevs.endersolutions.lib.block.component.data;

import velrondevs.endersolutions.lib.datagen.LanguageProvider;
import net.minecraft.data.DataProvider;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.ApiStatus;

import java.util.function.Supplier;

@ApiStatus.Experimental
public class LangComponent extends DataGenComponent {

    private final String locale;
    private final Supplier<String> key;
    private final String name;

    public LangComponent(Block block, String name) {
        this("en_us", block::getDescriptionId, name);
    }

    public LangComponent(String key, String name) {
        this("en_us", key, name);
    }

    public LangComponent(String locale, String key, String name) {
        this(locale, () -> key, name);
    }

    protected LangComponent(String locale, Supplier<String> key, String name) {
        this.locale = locale;
        this.key = key;
        this.name = name;
    }

    @Override
    protected void addToProvider(DataProvider provider) {
        if (provider instanceof LanguageProvider p && p.getLocale().equals(locale)) {
            p.add(key.get(), name);
        }
    }
}
