package com.srcfur.puppycraft.mixin;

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
    @Unique Optional<Identifier> diaperTextureLocation = Optional.empty();
    @Unique int diaperWet;
    @Unique int diaperSoiled;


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

    @Override
    public void SetDiaperTexture(Optional<Identifier> texture) {
        diaperTextureLocation = texture;
    }

    @Override
    public Optional<Identifier> DiaperTexture() {
        return diaperTextureLocation;
    }

    @Override
    public void SetDiaperUse(int wet, int soiled) {
        diaperWet = wet; diaperSoiled = soiled;
    }

    @Override
    public int GetDiaperWet() {
        return diaperWet;
    }

    @Override
    public int GetDiaperSoiled() {
        return diaperSoiled;
    }
}