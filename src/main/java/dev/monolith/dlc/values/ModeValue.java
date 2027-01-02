package dev.monolith.dlc.values;

import java.util.List;

public final class ModeValue extends Value<String> {
	private final List<String> modes;

	public ModeValue(String name, String defaultMode, String... modes) {
		List<String> copy = List.of(modes);
		if (copy.isEmpty()) {
			throw new IllegalArgumentException("No modes for value " + name);
		}
		for (int i = 0; i < copy.size(); i++) {
			String mode = copy.get(i);
			if (mode.isBlank() || copy.subList(0, i).stream().anyMatch(mode::equalsIgnoreCase)) {
				throw new IllegalArgumentException("Blank or duplicate mode in value " + name);
			}
		}
		this.modes = copy;
		super(name, defaultMode);
	}

	public List<String> modes() {
		return modes;
	}

	public boolean is(String mode) {
		return get().equalsIgnoreCase(mode);
	}

	public void next() {
		shift(1);
	}

	public void previous() {
		shift(-1);
	}

	@Override
	protected String validate(String candidate) {
		for (String mode : modes) {
			if (mode.equalsIgnoreCase(candidate)) {
				return mode;
			}
		}
		throw new IllegalArgumentException("Unknown mode " + candidate + " for value " + name());
	}

	private void shift(int offset) {
		set(modes.get(Math.floorMod(modes.indexOf(get()) + offset, modes.size())));
	}
}
