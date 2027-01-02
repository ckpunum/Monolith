package dev.monolith.dlc.hooks;

import dev.monolith.dlc.core.Bus;
import dev.monolith.dlc.core.Event;
import net.minecraft.client.player.LocalPlayer;

public final class TickHook {
	private static final Client CLIENT = new Client();

	private TickHook() {
	}

	public static void client() {
		Bus.post(CLIENT);
	}

	public static void player(LocalPlayer player) {
		if (Bus.hasListeners(Player.class)) {
			Bus.post(new Player(player));
		}
	}

	public static final class Client extends Event {
		private Client() {
		}
	}

	public static final class Player extends Event {
		private final LocalPlayer player;

		private Player(LocalPlayer player) {
			this.player = player;
		}

		public LocalPlayer player() {
			return player;
		}
	}
}
