package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;
import org.json.JSONObject;

/* renamed from: X.2080  reason: invalid class name */
final class AnonymousClass2080 implements View.OnClickListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f47short = {476, 465, 1587, 1588, 1578, 1560, 1559, 1565, 1547, 1558, 1552, 1565, 1623, 1552, 1559, 1549, 1564, 1559, 1549, 1623, 1560, 1562, 1549, 1552, 1558, 1559, 1623, 1583, 1584, 1596, 1582};
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(84);
    }

    AnonymousClass2080(Activity activity2, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog2) {
        this.activity = activity2;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native Dialog ccco(Object obj);

    public static native short[] onnc();

    public static native void scoo();

    public static native Activity snnc(Object obj);

    public static native JSONObject snsn(Object obj);

    public native void onClick(View view);
}
