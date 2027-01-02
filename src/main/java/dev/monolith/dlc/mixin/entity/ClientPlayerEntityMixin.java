package dev.monolith.dlc.mixin.entity;

import dev.monolith.dlc.hooks.TickHook;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
abstract class ClientPlayerEntityMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	private void monolith$tick(CallbackInfo ci) {
		TickHook.player((LocalPlayer) (Object) this);
	}
}
