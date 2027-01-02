package dev.monolith.dlc.mixin.client;

import dev.monolith.dlc.hooks.TickHook;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
abstract class MinecraftClientMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	private void monolith$tick(CallbackInfo ci) {
		TickHook.client();
	}
}
