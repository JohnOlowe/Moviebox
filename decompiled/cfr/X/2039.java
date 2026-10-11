/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.GETMODPC;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class 2039
implements DialogInterface.OnDismissListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        short[] sArray;
        GETMODPC.classesInit0(60);
        short[] sArray2 = sArray = new short[11];
        short[] sArray3 = sArray;
        sArray2[0] = 1350;
        sArray3[1] = 1349;
        sArray2[2] = 1352;
        sArray3[3] = 1362;
        sArray2[4] = 1363;
        sArray3[5] = 1309;
        sArray2[6] = 1349;
        sArray3[7] = 1355;
        sArray2[8] = 1350;
        sArray3[9] = 1353;
        sArray3[10] = 1356;
        short = sArray;
    }

    2039(WebView webView, Activity activity, Dialog dialog) {
        this.webView = webView;
        this.activity = activity;
        this.dialog = dialog;
    }

    public static native void cosn(Object var0, Object var1);

    public static native Activity nssn(Object var0);

    public static native WebView onco(Object var0);

    public static native Dialog sosn(Object var0);

    public static native short[] ssos();

    public native void onDismiss(DialogInterface var1);
}

