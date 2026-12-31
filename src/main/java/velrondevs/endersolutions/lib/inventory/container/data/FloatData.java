package velrondevs.endersolutions.lib.inventory.container.data;

import velrondevs.endersolutions.lib.data.MCDataInput;
import velrondevs.endersolutions.lib.data.MCDataOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;

public class FloatData extends AbstractDataStore<Float> {

    public FloatData() {
        super(0F);
    }

    public FloatData(float defaultValue) {
        super(defaultValue);
    }

    @Override
    public void toBytes(MCDataOutput buf) {
        buf.writeFloat(value);
    }

    @Override
    public void fromBytes(MCDataInput buf) {
        value = buf.readFloat();
    }

    @Override
    public Tag toTag(HolderLookup.Provider holders) {
        return FloatTag.valueOf(value);
    }

    @Override
    public void fromTag(HolderLookup.Provider holders, Tag tag) {
        value = ((NumericTag) tag).getAsFloat();
    }
}
