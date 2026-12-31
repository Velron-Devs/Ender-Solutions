package velrondevs.endersolutions.lib.world;

import net.minecraft.world.level.chunk.LevelChunk;

public interface IChunkLoadTile {

    void onChunkLoad(LevelChunk chunk);
}
