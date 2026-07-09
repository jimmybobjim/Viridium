package net.junedev.viridium.registry.worldgen;

import com.cardinalstar.cubicchunks.api.IntRange;
import com.cardinalstar.cubicchunks.api.world.ICubicWorldType;
import com.cardinalstar.cubicchunks.api.worldgen.IWorldGenerator;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class ViridiumWorldType extends WorldType implements ICubicWorldType {
    public static final ViridiumWorldType INSTANCE = new ViridiumWorldType("viridium");

    public ViridiumWorldType(String name) {
        super(name);
    }

    @Override
    public @Nonnull IWorldGenerator createCubeGenerator(World world) {
        return new ViridiumWorldGenerator(world);
    }

    @Override
    public IntRange calculateGenerationHeightRange(WorldServer world) {
        return new IntRange(-128, 128);
    }

    @Override
    public boolean hasCubicGeneratorForWorld(World object) {
        return true;
    }

    public static void init() {

    }
}
