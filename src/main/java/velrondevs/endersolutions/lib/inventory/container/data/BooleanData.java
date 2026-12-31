package velrondevs.endersolutions.lib.inventory.container.data;

import velrondevs.endersolutions.lib.data.MCDataInput;
import velrondevs.endersolutions.lib.data.MCDataOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;

public class BooleanData extends AbstractDataStore<Boolean> {

    public BooleanData() {
        super(false);
    }

    public BooleanData(boolean defaultValue) {
        super(defaultValue);
    }

    @Override
    public void toBytes(MCDataOutput buf) {
        buf.writeBoolean(value);
    }

    @Override
    public void fromBytes(MCDataInput buf) {
        value = buf.readBoolean();
    }

    @Override
    public Tag toTag(HolderLookup.Provider holders) {
        return ByteTag.valueOf(value);
    }

    @Override
    public void fromTag(HolderLookup.Provider holders, Tag tag) {
        value = ((NumericTag) tag).getAsByte() != 0;
    }
}
