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
final class 2067
implements View.OnClickListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final JSONObject json;
    private final CompoundButton toggle;

    static {
        short[] sArray;
        GETMODPC.classesInit0(13);
        short[] sArray2 = sArray = new short[31];
        short[] sArray3 = sArray;
        sArray2[0] = 2501;
        sArray3[1] = 2504;
        sArray2[2] = 2291;
        sArray3[3] = 2292;
        sArray2[4] = 2282;
        sArray3[5] = 2432;
        sArray2[6] = 2447;
        sArray3[7] = 2437;
        sArray2[8] = 2451;
        sArray3[9] = 2446;
        sArray2[10] = 2440;
        sArray3[11] = 2437;
        sArray2[12] = 2511;
        sArray3[13] = 2440;
        sArray2[14] = 2447;
        sArray3[15] = 2453;
        sArray2[16] = 2436;
        sArray3[17] = 2447;
        sArray2[18] = 2453;
        sArray3[19] = 2511;
        sArray2[20] = 2432;
        sArray3[21] = 2434;
        sArray2[22] = 2453;
        sArray3[23] = 2440;
        sArray2[24] = 2446;
        sArray3[25] = 2447;
        sArray2[26] = 2511;
        sArray3[27] = 2487;
        sArray2[28] = 2472;
        sArray3[29] = 2468;
        sArray3[30] = 2486;
        short = sArray;
    }

    2067(Activity activity, JSONObject jSONObject, CompoundButton compoundButton, Dialog dialog) {
        this.activity = activity;
        this.json = jSONObject;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native JSONObject coon(Object var0);

    public static native Activity ncoc(Object var0);

    public static native short[] nocn();

    public static native Dialog snnn(Object var0);

    public static native void snsc();

    public native void onClick(View var1);
}

