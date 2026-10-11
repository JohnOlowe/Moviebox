package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2067  reason: invalid class name */
final class AnonymousClass2067 implements View.OnClickListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f43short = {2501, 2504, 2291, 2292, 2282, 2432, 2447, 2437, 2451, 2446, 2440, 2437, 2511, 2440, 2447, 2453, 2436, 2447, 2453, 2511, 2432, 2434, 2453, 2440, 2446, 2447, 2511, 2487, 2472, 2468, 2486};
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(13);
    }

    AnonymousClass2067(Activity activity2, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog2) {
        this.activity = activity2;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native JSONObject coon(Object obj);

    public static native Activity ncoc(Object obj);

    public static native short[] nocn();

    public static native Dialog snnn(Object obj);

    public static native void snsc();

    public native void onClick(View view);
}
