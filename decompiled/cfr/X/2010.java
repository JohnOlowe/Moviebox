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
final class 2010
implements DialogInterface.OnDismissListener {
    private static final short[] short;
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        short[] sArray;
        GETMODPC.classesInit0(97);
        short[] sArray2 = sArray = new short[11];
        short[] sArray3 = sArray;
        sArray2[0] = 731;
        sArray3[1] = 728;
        sArray2[2] = 725;
        sArray3[3] = 719;
        sArray2[4] = 718;
        sArray3[5] = 640;
        sArray2[6] = 728;
        sArray3[7] = 726;
        sArray2[8] = 731;
        sArray3[9] = 724;
        sArray3[10] = 721;
        short = sArray;
    }

    2010(WebView webView, Activity activity, Dialog dialog) {
        this.webView = webView;
        this.activity = activity;
        this.dialog = dialog;
    }

    public static native WebView csns(Object var0);

    public static native Activity onnn(Object var0);

    public static native void onno(Object var0, Object var1);

    public static native Dialog oson(Object var0);

    public static native short[] scsn();

    public native void onDismiss(DialogInterface var1);
}

