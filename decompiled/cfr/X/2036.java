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
final class 2036
implements View.OnClickListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        short[] sArray;
        GETMODPC.classesInit0(57);
        short[] sArray2 = sArray = new short[31];
        short[] sArray3 = sArray;
        sArray2[0] = 3098;
        sArray3[1] = 3095;
        sArray2[2] = 3125;
        sArray3[3] = 3122;
        sArray2[4] = 3116;
        sArray3[5] = 2693;
        sArray2[6] = 2698;
        sArray3[7] = 2688;
        sArray2[8] = 2710;
        sArray3[9] = 2699;
        sArray2[10] = 2701;
        sArray3[11] = 2688;
        sArray2[12] = 2762;
        sArray3[13] = 2701;
        sArray2[14] = 2698;
        sArray3[15] = 2704;
        sArray2[16] = 2689;
        sArray3[17] = 2698;
        sArray2[18] = 2704;
        sArray3[19] = 2762;
        sArray2[20] = 2693;
        sArray3[21] = 2695;
        sArray2[22] = 2704;
        sArray3[23] = 2701;
        sArray2[24] = 2699;
        sArray3[25] = 2698;
        sArray2[26] = 2762;
        sArray3[27] = 2738;
        sArray2[28] = 2733;
        sArray3[29] = 2721;
        sArray3[30] = 2739;
        short = sArray;
    }

    2036(Activity activity, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog) {
        this.activity = activity;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native short[] csss();

    public static native JSONObject osco(Object var0);

    public static native Dialog ossn(Object var0);

    public static native Activity scnc(Object var0);

    public static native void scoo();

    public native void onClick(View var1);
}

