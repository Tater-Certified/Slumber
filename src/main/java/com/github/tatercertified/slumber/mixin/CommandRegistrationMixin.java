/**
 * Copyright (c) 2026 QPCrummer
 * This project is Licensed under <a href="https://github.com/Tater-Certified/Slumber/blob/main/LICENSE">MIT</a>
 */
package com.github.tatercertified.slumber.mixin;

import com.github.tatercertified.slumber.SlumberCommand;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import java.util.function.Consumer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public class CommandRegistrationMixin {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void slumber$registerCommand(Consumer commandRegistration, CallbackInfo ci, @Local(name = "dispatcher") CommandDispatcher<CommandSourceStack> dispatcher) {
        SlumberCommand.register(dispatcher);
    }
}
