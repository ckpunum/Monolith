package dev.monolith.dlc.values;

public final class BooleanValue extends Value<Boolean> {
	public BooleanValue(String name, boolean defaultValue) {
		super(name, defaultValue);
	}

	public void toggle() {
		set(!get());
	}

	@Override
	protected Boolean validate(Boolean candidate) {
		return candidate;
	}
}
