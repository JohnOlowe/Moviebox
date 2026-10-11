package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.GETMODPC;

/* renamed from: X.2070  reason: invalid class name */
final class AnonymousClass2070 implements DialogInterface.OnDismissListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f44short = {2660, 2663, 2666, 2672, 2673, 2623, 2663, 2665, 2660, 2667, 2670};
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        GETMODPC.classesInit0(26);
    }

    AnonymousClass2070(WebView webView2, Activity activity2, Dialog dialog2) {
        this.webView = webView2;
        this.activity = activity2;
        this.dialog = dialog2;
    }

    public static native WebView cccn(Object obj);

    public static native Activity cnnn(Object obj);

    public static native void nscc(Object obj, Object obj2);

    public static native short[] ocns();

    public static native Dialog scco(Object obj);

    public native void onDismiss(DialogInterface dialogInterface);
}
