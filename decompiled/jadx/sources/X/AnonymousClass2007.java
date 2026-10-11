package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2007  reason: invalid class name */
final class AnonymousClass2007 implements View.OnClickListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f25short = {2418, 2431, 1516, 1515, 1525, 785, 798, 788, 770, 799, 793, 788, 862, 793, 798, 772, 789, 798, 772, 862, 785, 787, 772, 793, 799, 798, 862, 806, 825, 821, 807};
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(71);
    }

    AnonymousClass2007(Activity activity2, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog2) {
        this.activity = activity2;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native void coos();

    public static native short[] ncsn();

    public static native Dialog nsnn(Object obj);

    public static native Activity ocon(Object obj);

    public static native JSONObject scnn(Object obj);

    public native void onClick(View view);
}
