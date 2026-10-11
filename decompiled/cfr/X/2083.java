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
final class 2083
implements DialogInterface.OnDismissListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        short[] sArray;
        GETMODPC.classesInit0(74);
        short[] sArray2 = sArray = new short[11];
        short[] sArray3 = sArray;
        sArray2[0] = 2207;
        sArray3[1] = 2204;
        sArray2[2] = 2193;
        sArray3[3] = 2187;
        sArray2[4] = 2186;
        sArray3[5] = 2244;
        sArray2[6] = 2204;
        sArray3[7] = 2194;
        sArray2[8] = 2207;
        sArray3[9] = 2192;
        sArray3[10] = 2197;
        short = sArray;
    }

    2083(WebView webView, Activity activity, Dialog dialog) {
        this.webView = webView;
        this.activity = activity;
        this.dialog = dialog;
    }

    public static native Dialog cocc(Object var0);

    public static native WebView cocs(Object var0);

    public static native Activity oncn(Object var0);

    public static native void onco(Object var0, Object var1);

    public static native short[] sscc();

    public native void onDismiss(DialogInterface var1);
}

