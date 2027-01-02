package dev.monolith.dlc.core;

public enum Category {
	COMBAT("Combat"),
	DISPLAY("Display"),
	MISCELLANEOUS("Miscellaneous"),
	MOVEMENT("Movement"),
	PLAYER("Player");

	private final String title;

	Category(String title) {
		this.title = title;
	}

	public String title() {
		return title;
	}
}
