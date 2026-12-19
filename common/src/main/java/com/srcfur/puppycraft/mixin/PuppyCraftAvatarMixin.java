package com.srcfur.puppycraft.mixin;

import com.srcfur.badhygiene.client.BadHygieneAvatarAccess;
import com.srcfur.puppycraft.client.PuppyCraftAvatarAccess;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Optional;

@Mixin(AvatarRenderState.class)
public class PuppyCraftAvatarMixin implements PuppyCraftAvatarAccess {
    @Unique
    private Optional<Identifier> pacifierLocation = Optional.empty();


    @Override
    public void SetPacifierTexture(Optional<Identifier> texture) {
        pacifierLocation = texture;
    }

    @Override
    public boolean ShouldDrawPacifier() {
        return pacifierLocation.isPresent();
    }

    @Override
    public Identifier PacifierTexture() {
        return pacifierLocation.get();
    }
}