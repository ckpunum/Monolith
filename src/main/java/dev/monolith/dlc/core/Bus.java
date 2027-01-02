package dev.monolith.dlc.core;

import dev.monolith.dlc.MonolithDLC;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public final class Bus {
	private static final Map<Class<? extends Event>, Listener<?>[]> LISTENERS = new ConcurrentHashMap<>();

	private Bus() {
	}

	public static <E extends Event> Listener<E> subscribe(Class<E> type, Consumer<? super E> handler) {
		Listener<E> listener = new Listener<>(type, handler);
		subscribe(listener);
		return listener;
	}

	public static synchronized void subscribe(Listener<?> listener) {
		if (listener.active) {
			return;
		}
		Listener<?>[] current = LISTENERS.get(listener.type);
		Listener<?>[] updated = current == null ? new Listener<?>[1] : Arrays.copyOf(current, current.length + 1);
		updated[updated.length - 1] = listener;
		listener.failed = false;
		listener.active = true;
		LISTENERS.put(listener.type, updated);
	}

	public static synchronized void unsubscribe(Listener<?> listener) {
		if (!listener.active) {
			return;
		}
		listener.active = false;
		Listener<?>[] current = LISTENERS.get(listener.type);
		if (current.length == 1) {
			LISTENERS.remove(listener.type);
			return;
		}
		Listener<?>[] updated = new Listener<?>[current.length - 1];
		int index = 0;
		for (Listener<?> other : current) {
			if (other != listener) {
				updated[index++] = other;
			}
		}
		LISTENERS.put(listener.type, updated);
	}

	public static boolean hasListeners(Class<? extends Event> type) {
		return LISTENERS.containsKey(type);
	}

	public static <E extends Event> E post(E event) {
		Listener<?>[] listeners = LISTENERS.get(event.getClass());
		if (listeners != null) {
			for (Listener<?> listener : listeners) {
				listener.accept(event);
			}
		}
		return event;
	}

	public static final class Listener<E extends Event> {
		private final Class<E> type;
		private final Consumer<? super E> handler;
		private volatile boolean active;
		private volatile boolean failed;

		public Listener(Class<E> type, Consumer<? super E> handler) {
			this.type = Objects.requireNonNull(type, "type");
			this.handler = Objects.requireNonNull(handler, "handler");
		}

		private void accept(Event event) {
			if (!active) {
				return;
			}
			try {
				handler.accept(type.cast(event));
			} catch (RuntimeException exception) {
				if (!failed) {
					failed = true;
					MonolithDLC.LOGGER.error("Listener for {} failed", type.getName(), exception);
				}
			}
		}
	}
}
