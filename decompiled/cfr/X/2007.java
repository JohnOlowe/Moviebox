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
final class 2007
implements View.OnClickListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        short[] sArray;
        GETMODPC.classesInit0(71);
        short[] sArray2 = sArray = new short[31];
        short[] sArray3 = sArray;
        sArray2[0] = 2418;
        sArray3[1] = 2431;
        sArray2[2] = 1516;
        sArray3[3] = 1515;
        sArray2[4] = 1525;
        sArray3[5] = 785;
        sArray2[6] = 798;
        sArray3[7] = 788;
        sArray2[8] = 770;
        sArray3[9] = 799;
        sArray2[10] = 793;
        sArray3[11] = 788;
        sArray2[12] = 862;
        sArray3[13] = 793;
        sArray2[14] = 798;
        sArray3[15] = 772;
        sArray2[16] = 789;
        sArray3[17] = 798;
        sArray2[18] = 772;
        sArray3[19] = 862;
        sArray2[20] = 785;
        sArray3[21] = 787;
        sArray2[22] = 772;
        sArray3[23] = 793;
        sArray2[24] = 799;
        sArray3[25] = 798;
        sArray2[26] = 862;
        sArray3[27] = 806;
        sArray2[28] = 825;
        sArray3[29] = 821;
        sArray3[30] = 807;
        short = sArray;
    }

    2007(Activity activity, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog) {
        this.activity = activity;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native void coos();

    public static native short[] ncsn();

    public static native Dialog nsnn(Object var0);

    public static native Activity ocon(Object var0);

    public static native JSONObject scnn(Object var0);

    public native void onClick(View var1);
}

