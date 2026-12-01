package net.divinerpg.dimensions.vethea;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

/**
 * World access for Vethea decorations (ceiling patterns, cones, trees, flowers, forests, village spikes, population itself).
 * They placed blocks with neighbor notification and read blocks of neighbor chunks that did not exist yet, so those chunks were
 * created and populated in turn, and so on in a chain: fast flight over Vethea froze the server (88% of generation time was in
 * the ceiling patterns, single steps took up to 9 s). Here a block in a chunk that does not exist yet is not placed and reads as
 * air (the decoration is clipped at the edge), and blocks are placed without notifying neighbors (still sent to the client, light
 * is recomputed). Structures (boss arenas, crypts, houses) do not use this: they are built whole, as before.
 */
public final class VetheaGen {

    private VetheaGen() {}

    private static boolean exists(World w, int x, int z) {
        return w.getChunkProvider().chunkExists(x >> 4, z >> 4);
    }

    public static boolean setBlock(World w, int x, int y, int z, Block b) {
        return setBlock(w, x, y, z, b, 0, 3);
    }

    public static boolean setBlock(World w, int x, int y, int z, Block b, int meta, int flags) {
        return exists(w, x, z) && w.setBlock(x, y, z, b, meta, flags & ~1);
    }

    public static Block getBlock(World w, int x, int y, int z) {
        return exists(w, x, z) ? w.getBlock(x, y, z) : Blocks.air;
    }

    public static boolean isAirBlock(World w, int x, int y, int z) {
        return !exists(w, x, z) || w.isAirBlock(x, y, z);
    }

    public static int getBlockMetadata(World w, int x, int y, int z) {
        return exists(w, x, z) ? w.getBlockMetadata(x, y, z) : 0;
    }
}
