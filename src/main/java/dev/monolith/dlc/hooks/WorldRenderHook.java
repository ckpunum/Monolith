package dev.monolith.dlc.hooks;

import dev.monolith.dlc.core.Bus;
import dev.monolith.dlc.core.Event;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class WorldRenderHook {
	private WorldRenderHook() {
	}

	public static void submit(SubmitNodeCollector collector, CameraRenderState camera) {
		if (Bus.hasListeners(Submit.class)) {
			Bus.post(new Submit(collector, camera));
		}
	}

	public static final class Submit extends Event {
		private final SubmitNodeCollector collector;
		private final CameraRenderState camera;

		private Submit(SubmitNodeCollector collector, CameraRenderState camera) {
			this.collector = collector;
			this.camera = camera;
		}

		public SubmitNodeCollector collector() {
			return collector;
		}

		public CameraRenderState camera() {
			return camera;
		}
	}
}
