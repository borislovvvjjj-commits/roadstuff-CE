package net.killermapper.roadstuff.world;

import java.util.Random;
import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.blocks.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public class OreGeneration implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator generator,
            IChunkProvider provider) {
        if (!RoadStuff.enableBitumen || world.provider.getDimension() != 0) {
            return;
        }
        for (int i = 0; i < 10; i++) {
            int y = random.nextInt(128);
            if (y >= 32 && y <= 80) {
                BlockPos pos = new BlockPos(chunkX * 16 + random.nextInt(16), y, chunkZ * 16 + random.nextInt(16));
                new WorldGenMinable(ModBlocks.bitumenOre.getDefaultState(), 16).generate(world, random, pos);
            }
        }
    }
}
