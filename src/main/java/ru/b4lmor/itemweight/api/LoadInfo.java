package ru.b4lmor.itemweight.api;

/**
 * Snapshot of how loaded an entity is.
 *
 * @param weight   total carried weight
 * @param capacity max carry weight; {@link Double#POSITIVE_INFINITY} if the entity has no capacity attribute
 */
public record LoadInfo(double weight, double capacity) {

    /** True when carried weight is strictly greater than capacity. */
    public boolean overloaded() {
        return weight > capacity;
    }

    /** weight / capacity. 0 when capacity is infinite; +infinity when capacity is 0 and something is carried. */
    public double ratio() {
        if (Double.isInfinite(capacity)) return 0.0;
        if (capacity <= 0.0) return weight > 0.0 ? Double.POSITIVE_INFINITY : 0.0;
        return weight / capacity;
    }

    /** Remaining free capacity, never negative. */
    public double free() {
        return Math.max(0.0, capacity - weight);
    }

    /** How much weight is above capacity, 0 if not overloaded. */
    public double excess() {
        return Math.max(0.0, weight - capacity);
    }
}
