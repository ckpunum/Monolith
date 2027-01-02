package dev.monolith.dlc.values;

public final class NumberValue extends Value<Double> {
	private final double min;
	private final double max;
	private final double step;

	public NumberValue(String name, double defaultValue, double min, double max, double step) {
		if (!Double.isFinite(min) || !Double.isFinite(max) || min > max) {
			throw new IllegalArgumentException("Invalid range for value " + name);
		}
		if (!Double.isFinite(step) || step < 0.0) {
			throw new IllegalArgumentException("Invalid step for value " + name);
		}
		this.min = min;
		this.max = max;
		this.step = step;
		super(name, defaultValue);
	}

	public double min() {
		return min;
	}

	public double max() {
		return max;
	}

	public double step() {
		return step;
	}

	public float asFloat() {
		return get().floatValue();
	}

	public int asInt() {
		return Math.toIntExact(Math.round(get()));
	}

	@Override
	protected Double validate(Double candidate) {
		if (!Double.isFinite(candidate)) {
			throw new IllegalArgumentException("Non-finite number for value " + name());
		}
		double result = Math.clamp(candidate, min, max);
		if (step > 0.0) {
			result = Math.clamp(min + Math.round((result - min) / step) * step, min, max);
		}
		return result;
	}
}
