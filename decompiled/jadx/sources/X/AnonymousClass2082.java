package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2082  reason: invalid class name */
final class AnonymousClass2082 implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(86);
    }

    AnonymousClass2082(Activity activity2, JSONObject jSONObject) {
        this.activity = activity2;
        this.json = jSONObject;
    }

    public static native Activity ccss(Object obj);

    public static native void nsco(Object obj, Object obj2);

    public static native JSONObject ooon(Object obj);

    public static native void snon();

    public native void run();
}
