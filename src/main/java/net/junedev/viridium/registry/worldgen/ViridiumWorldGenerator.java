package net.junedev.viridium.registry.worldgen;

import com.cardinalstar.cubicchunks.api.ICube;
import com.cardinalstar.cubicchunks.api.worldgen.GenerationResult;
import com.cardinalstar.cubicchunks.api.worldgen.IWorldGenerator;
import com.cardinalstar.cubicchunks.world.cube.Cube;
import com.cardinalstar.cubicchunks.world.cube.blockview.UniformBlockView;
import com.gtnewhorizon.gtnhlib.util.data.BlockMeta;
import com.gtnewhorizon.gtnhlib.util.data.ImmutableBlockMeta;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Arrays;
import java.util.List;

@ParametersAreNonnullByDefault
public class ViridiumWorldGenerator implements IWorldGenerator {
    private final World world;

    public ViridiumWorldGenerator(World world) {
        this.world = world;
    }

    @Override
    public GenerationResult<Cube> provideCube(@Nullable Chunk chunk, int cubeX, int cubeY, int cubeZ) {
        boolean newChunkGenerated = false;

        if (chunk == null) {
            newChunkGenerated = true;
            chunk = provideColumn(world, cubeX, cubeZ).object;
        }

        // Fill cube with either air or wool temporarily
        ImmutableBlockMeta block = cubeY > 0 ? new BlockMeta(Blocks.air, 0) : new BlockMeta(Blocks.wool, 1);
        Cube cube = new Cube(chunk, cubeY, new UniformBlockView(block));

        if (newChunkGenerated) {
            chunk.generateSkylightMap();

            return new GenerationResult<>(cube, List.of(chunk), List.of());
        } else {
            return new GenerationResult<>(cube);
        }
    }

    @Override
    public GenerationResult<Chunk> provideColumn(World world, int columnX, int columnZ) {
        Chunk chunk = new Chunk(world, columnX, columnZ);

        byte[] biomeArray = chunk.getBiomeArray();
        Arrays.fill(biomeArray, 0, biomeArray.length, (byte) 0);    // Set all biomes to ocean (ID: 0) temporarily

        return new GenerationResult<>(chunk);
    }

    @Override
    public void populate(Cube cube) {
        cube.markPopulated(Cube.POP_ALL);
    }

    @Override
    public void recreateStructures(ICube cube) {

    }

    @Override
    public void recreateStructures(Chunk column) {

    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType type, int x, int y, int z) {
        return List.of();
    }

    @Nullable
    @Override
    public ChunkPosition getNearestStructure(String name, int x, int y, int z) {
        return null;
    }
}
