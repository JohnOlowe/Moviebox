package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2069  reason: invalid class name */
final class AnonymousClass2069 implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(0);
    }

    AnonymousClass2069(Activity activity2, JSONObject jSONObject) {
        this.activity = activity2;
        this.json = jSONObject;
    }

    public static native void cnos(Object obj, Object obj2);

    public static native Activity ocss(Object obj);

    public static native JSONObject scso(Object obj);

    public static native void socn();

    public native void run();
}
