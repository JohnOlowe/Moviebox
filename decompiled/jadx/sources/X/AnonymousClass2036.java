package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2036  reason: invalid class name */
final class AnonymousClass2036 implements View.OnClickListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f36short = {3098, 3095, 3125, 3122, 3116, 2693, 2698, 2688, 2710, 2699, 2701, 2688, 2762, 2701, 2698, 2704, 2689, 2698, 2704, 2762, 2693, 2695, 2704, 2701, 2699, 2698, 2762, 2738, 2733, 2721, 2739};
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(57);
    }

    AnonymousClass2036(Activity activity2, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog2) {
        this.activity = activity2;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native short[] csss();

    public static native JSONObject osco(Object obj);

    public static native Dialog ossn(Object obj);

    public static native Activity scnc(Object obj);

    public static native void scoo();

    public native void onClick(View view);
}
