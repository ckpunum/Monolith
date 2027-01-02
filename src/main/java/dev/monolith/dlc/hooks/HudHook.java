package dev.monolith.dlc.hooks;

import dev.monolith.dlc.core.Bus;
import dev.monolith.dlc.core.Event;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class HudHook {
	private HudHook() {
	}

	public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
		if (Bus.hasListeners(Render.class)) {
			Bus.post(new Render(graphics, deltaTracker));
		}
	}

	public static final class Render extends Event {
		private final GuiGraphicsExtractor graphics;
		private final DeltaTracker deltaTracker;

		private Render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
			this.graphics = graphics;
			this.deltaTracker = deltaTracker;
		}

		public GuiGraphicsExtractor graphics() {
			return graphics;
		}

		public DeltaTracker deltaTracker() {
			return deltaTracker;
		}
	}
}
