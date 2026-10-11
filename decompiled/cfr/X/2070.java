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
final class 2070
implements DialogInterface.OnDismissListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        short[] sArray;
        GETMODPC.classesInit0(26);
        short[] sArray2 = sArray = new short[11];
        short[] sArray3 = sArray;
        sArray2[0] = 2660;
        sArray3[1] = 2663;
        sArray2[2] = 2666;
        sArray3[3] = 2672;
        sArray2[4] = 2673;
        sArray3[5] = 2623;
        sArray2[6] = 2663;
        sArray3[7] = 2665;
        sArray2[8] = 2660;
        sArray3[9] = 2667;
        sArray3[10] = 2670;
        short = sArray;
    }

    2070(WebView webView, Activity activity, Dialog dialog) {
        this.webView = webView;
        this.activity = activity;
        this.dialog = dialog;
    }

    public static native WebView cccn(Object var0);

    public static native Activity cnnn(Object var0);

    public static native void nscc(Object var0, Object var1);

    public static native short[] ocns();

    public static native Dialog scco(Object var0);

    public native void onDismiss(DialogInterface var1);
}

