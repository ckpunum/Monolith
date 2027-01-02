package dev.monolith.dlc.core;

import com.mojang.blaze3d.platform.InputConstants;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Modules {
	private static final List<Module> MODULES = new CopyOnWriteArrayList<>();
	private static final List<Module> VIEW = Collections.unmodifiableList(MODULES);

	private Modules() {
	}

	public static synchronized <M extends Module> M register(M module) {
		if (find(module.name()).isPresent()) {
			throw new IllegalArgumentException("Duplicate module " + module.name());
		}
		MODULES.add(module);
		return module;
	}

	public static List<Module> all() {
		return VIEW;
	}

	public static List<Module> byCategory(Category category) {
		return MODULES.stream().filter(module -> module.category() == category).toList();
	}

	public static Optional<Module> find(String name) {
		for (Module module : MODULES) {
			if (module.name().equalsIgnoreCase(name)) {
				return Optional.of(module);
			}
		}
		return Optional.empty();
	}

	public static <M extends Module> Optional<M> get(Class<M> type) {
		for (Module module : MODULES) {
			if (type.isInstance(module)) {
				return Optional.of(type.cast(module));
			}
		}
		return Optional.empty();
	}

	public static void press(int key) {
		if (key == InputConstants.UNKNOWN.getValue()) {
			return;
		}
		for (Module module : MODULES) {
			if (module.key() == key) {
				module.toggle();
			}
		}
	}

	public static void disableAll() {
		for (Module module : MODULES) {
			module.setEnabled(false);
		}
	}
}
