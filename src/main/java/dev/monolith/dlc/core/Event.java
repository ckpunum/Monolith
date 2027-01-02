package dev.monolith.dlc.core;

public abstract class Event {
    public abstract static class Cancellable extends Event {
        private volatile boolean cancelled;

        public final boolean isCancelled() {
            return cancelled;
        }

        public final void cancel() {
            cancelled = true;
        }
    }
}