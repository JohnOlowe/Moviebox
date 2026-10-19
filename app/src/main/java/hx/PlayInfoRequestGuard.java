package hx;

/** Keeps internal play-info retrieval raw even when it uses the app's patched HTTP client. */
final class PlayInfoRequestGuard {
    static final Object RAW_REQUEST = new Object();
    private static final ThreadLocal<Integer> RAW_DEPTH = new ThreadLocal<Integer>();

    private PlayInfoRequestGuard() {}

    static boolean shouldBypass(Object requestTag) {
        Integer depth = RAW_DEPTH.get();
        return requestTag == RAW_REQUEST || (depth != null && depth.intValue() > 0);
    }

    static Scope enter() {
        Integer previous = RAW_DEPTH.get();
        RAW_DEPTH.set(Integer.valueOf(previous == null ? 1 : previous.intValue() + 1));
        return new Scope(previous);
    }

    /** Scope nesting and finally cleanup are important on reused DefaultDispatcher/OkHttp threads. */
    static final class Scope implements AutoCloseable {
        private final Integer previous;
        private boolean closed;

        private Scope(Integer previous) { this.previous = previous; }

        @Override public void close() {
            if (closed) return;
            closed = true;
            if (previous == null) RAW_DEPTH.remove();
            else RAW_DEPTH.set(previous);
        }
    }
}
