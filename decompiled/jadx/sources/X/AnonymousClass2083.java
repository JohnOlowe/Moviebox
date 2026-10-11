package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.GETMODPC;

/* renamed from: X.2083  reason: invalid class name */
final class AnonymousClass2083 implements DialogInterface.OnDismissListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f48short = {2207, 2204, 2193, 2187, 2186, 2244, 2204, 2194, 2207, 2192, 2197};
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        GETMODPC.classesInit0(74);
    }

    AnonymousClass2083(WebView webView2, Activity activity2, Dialog dialog2) {
        this.webView = webView2;
        this.activity = activity2;
        this.dialog = dialog2;
    }

    public static native Dialog cocc(Object obj);

    public static native WebView cocs(Object obj);

    public static native Activity oncn(Object obj);

    public static native void onco(Object obj, Object obj2);

    public static native short[] sscc();

    public native void onDismiss(DialogInterface dialogInterface);
}
