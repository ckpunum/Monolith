package dev.monolith.dlc.core;

import com.mojang.blaze3d.platform.InputConstants;
import dev.monolith.dlc.MonolithDLC;
import dev.monolith.dlc.values.Value;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public abstract class Module {
	private final String name;
	private final Category category;
	private final List<Value<?>> values = new ArrayList<>();
	private final List<Bus.Listener<?>> listeners = new ArrayList<>();
	private volatile int key = InputConstants.UNKNOWN.getValue();
	private volatile boolean enabled;

	protected Module(String name, Category category) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Module name must not be blank");
		}
		this.name = name;
		this.category = Objects.requireNonNull(category, "category");
	}

	public final String name() {
		return name;
	}

	public final Category category() {
		return category;
	}

	public final List<Value<?>> values() {
		return Collections.unmodifiableList(values);
	}

	public final int key() {
		return key;
	}

	public final void setKey(int key) {
		this.key = key;
	}

	public final boolean isEnabled() {
		return enabled;
	}

	public final void toggle() {
		setEnabled(!enabled);
	}

	public final synchronized void setEnabled(boolean state) {
		if (enabled == state) {
			return;
		}
		if (state) {
			enable();
		} else {
			disable();
		}
	}

	protected final <V extends Value<?>> V add(V value) {
		for (Value<?> existing : values) {
			if (existing.name().equalsIgnoreCase(value.name())) {
				throw new IllegalArgumentException("Duplicate value " + value.name() + " in module " + name);
			}
		}
		values.add(value);
		return value;
	}

	protected final <E extends Event> void listen(Class<E> type, Consumer<? super E> handler) {
		Bus.Listener<E> listener = new Bus.Listener<>(type, handler);
		listeners.add(listener);
		if (enabled) {
			Bus.subscribe(listener);
		}
	}

	protected void onEnable() {
	}

	protected void onDisable() {
	}

	private void enable() {
		enabled = true;
		try {
			onEnable();
		} catch (RuntimeException exception) {
			MonolithDLC.LOGGER.error("Failed to enable module {}", name, exception);
			disable();
			return;
		}
		if (enabled) {
			listeners.forEach(Bus::subscribe);
		}
	}

	private void disable() {
		enabled = false;
		listeners.forEach(Bus::unsubscribe);
		try {
			onDisable();
		} catch (RuntimeException exception) {
			MonolithDLC.LOGGER.error("Failed to disable module {}", name, exception);
		}
	}
}
