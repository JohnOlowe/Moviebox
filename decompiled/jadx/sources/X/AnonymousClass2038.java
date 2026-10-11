package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2038  reason: invalid class name */
final class AnonymousClass2038 implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(59);
    }

    AnonymousClass2038(Activity activity2, JSONObject jSONObject) {
        this.activity = activity2;
        this.json = jSONObject;
    }

    public static native Activity cosn(Object obj);

    public static native void nnon(Object obj, Object obj2);

    public static native JSONObject nosc(Object obj);

    public static native void sons();

    public native void run();
}
