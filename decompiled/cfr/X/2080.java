/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;
import org.json.JSONObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class 2080
implements View.OnClickListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        short[] sArray;
        GETMODPC.classesInit0(84);
        short[] sArray2 = sArray = new short[31];
        short[] sArray3 = sArray;
        sArray2[0] = 476;
        sArray3[1] = 465;
        sArray2[2] = 1587;
        sArray3[3] = 1588;
        sArray2[4] = 1578;
        sArray3[5] = 1560;
        sArray2[6] = 1559;
        sArray3[7] = 1565;
        sArray2[8] = 1547;
        sArray3[9] = 1558;
        sArray2[10] = 1552;
        sArray3[11] = 1565;
        sArray2[12] = 1623;
        sArray3[13] = 1552;
        sArray2[14] = 1559;
        sArray3[15] = 1549;
        sArray2[16] = 1564;
        sArray3[17] = 1559;
        sArray2[18] = 1549;
        sArray3[19] = 1623;
        sArray2[20] = 1560;
        sArray3[21] = 1562;
        sArray2[22] = 1549;
        sArray3[23] = 1552;
        sArray2[24] = 1558;
        sArray3[25] = 1559;
        sArray2[26] = 1623;
        sArray3[27] = 1583;
        sArray2[28] = 1584;
        sArray3[29] = 1596;
        sArray3[30] = 1582;
        short = sArray;
    }

    2080(Activity activity, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog) {
        this.activity = activity;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native Dialog ccco(Object var0);

    public static native short[] onnc();

    public static native void scoo();

    public static native Activity snnc(Object var0);

    public static native JSONObject snsn(Object var0);

    public native void onClick(View var1);
}

