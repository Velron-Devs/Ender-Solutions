package velrondevs.endersolutions.lib.inventory.container.data;

import velrondevs.endersolutions.lib.data.MCDataInput;
import velrondevs.endersolutions.lib.data.MCDataOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;

public class DoubleData extends AbstractDataStore<Double> {

    public DoubleData() {
        super(0D);
    }

    public DoubleData(double defaultValue) {
        super(defaultValue);
    }

    @Override
    public void toBytes(MCDataOutput buf) {
        buf.writeDouble(value);
    }

    @Override
    public void fromBytes(MCDataInput buf) {
        value = buf.readDouble();
    }

    @Override
    public Tag toTag(HolderLookup.Provider holders) {
        return DoubleTag.valueOf(value);
    }

    @Override
    public void fromTag(HolderLookup.Provider holders, Tag tag) {
        value = ((NumericTag) tag).getAsDouble();
    }
}
