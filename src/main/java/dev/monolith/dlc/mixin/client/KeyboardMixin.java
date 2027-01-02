package dev.monolith.dlc.mixin.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.monolith.dlc.core.Modules;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
abstract class KeyboardMixin {
	@Shadow
	@Final
	private Minecraft minecraft;

	@Inject(method = "keyPress(JILnet/minecraft/client/input/KeyEvent;)V", at = @At("HEAD"))
	private void monolith$keyPress(long handle, int action, KeyEvent event, CallbackInfo ci) {
		if (action == InputConstants.PRESS
				&& handle == minecraft.getWindow().handle()
				&& minecraft.gui.screen() == null
				&& minecraft.gui.overlay() == null) {
			Modules.press(event.key());
		}
	}
}
