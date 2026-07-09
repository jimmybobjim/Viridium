package net.junedev.viridium.mixin.client;

import net.junedev.viridium.registry.worldgen.ViridiumWorldType;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiCreateWorld.class)
public abstract class GuiCreateWorldMixin {
    @Shadow
    private int field_146331_K;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void setDefaultWorldType(GuiScreen p_i1030_1_, CallbackInfo ci) {
        field_146331_K = ViridiumWorldType.INSTANCE.getWorldTypeID();
    }
}
