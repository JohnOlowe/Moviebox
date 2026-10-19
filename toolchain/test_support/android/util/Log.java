package android.util;

/** Host-only logging bridge. Not on the Android compilation/D8 path. */
public final class Log {
    public static int i(String tag, String msg) { return 0; }
    public static int d(String tag, String msg) { return 0; }
    public static int w(String tag, String msg) { return 0; }
    public static int e(String tag, String msg) { return 0; }
    public static int e(String tag, String msg, Throwable error) {
        if (Boolean.getBoolean("moviebox.test.log")) { System.err.println(tag + ": " + msg); error.printStackTrace(); }
        return 0;
    }
    public static int w(String tag, String msg, Throwable error) { return e(tag, msg, error); }
}
