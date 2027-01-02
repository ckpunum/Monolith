package dev.monolith.dlc.hooks;

import dev.monolith.dlc.core.Bus;
import dev.monolith.dlc.core.Event;
import net.minecraft.network.protocol.Packet;

public final class PacketHook {
	private PacketHook() {
	}

	public static boolean send(Packet<?> packet) {
		return Bus.hasListeners(Send.class) && Bus.post(new Send(packet)).isCancelled();
	}

	public static boolean receive(Packet<?> packet) {
		return Bus.hasListeners(Receive.class) && Bus.post(new Receive(packet)).isCancelled();
	}

	public static final class Send extends Event.Cancellable {
		private final Packet<?> packet;

		private Send(Packet<?> packet) {
			this.packet = packet;
		}

		public Packet<?> packet() {
			return packet;
		}
	}

	public static final class Receive extends Event.Cancellable {
		private final Packet<?> packet;

		private Receive(Packet<?> packet) {
			this.packet = packet;
		}

		public Packet<?> packet() {
			return packet;
		}
	}
}
