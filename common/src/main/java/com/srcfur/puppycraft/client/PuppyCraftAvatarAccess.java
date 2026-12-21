package com.srcfur.puppycraft.client;

import net.minecraft.resources.Identifier;

import java.util.Optional;

public interface PuppyCraftAvatarAccess {
    void SetPacifierTexture(Optional<Identifier> texture);
    boolean ShouldDrawPacifier();
    Identifier PacifierTexture();

    void SetDiaperTexture(Optional<Identifier> texture);
    Optional<Identifier> DiaperTexture();

    void SetDiaperUse(int wet, int soiled);
    int GetDiaperWet();
    int GetDiaperSoiled();
}
