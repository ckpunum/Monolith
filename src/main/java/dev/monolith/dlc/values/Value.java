package dev.monolith.dlc.values;

import java.util.Objects;

public abstract class Value<T> {
	private final String name;
	private final T defaultValue;
	private volatile T value;

	protected Value(String name, T defaultValue) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Value name must not be blank");
		}
		this.name = name;
		this.defaultValue = validate(Objects.requireNonNull(defaultValue, name));
		this.value = this.defaultValue;
	}

	public final String name() {
		return name;
	}

	public final T get() {
		return value;
	}

	public final T defaultValue() {
		return defaultValue;
	}

	public final void set(T candidate) {
		value = validate(Objects.requireNonNull(candidate, name));
	}

	public final void reset() {
		value = defaultValue;
	}

	protected abstract T validate(T candidate);
}
