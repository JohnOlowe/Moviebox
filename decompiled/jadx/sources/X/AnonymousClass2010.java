package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.GETMODPC;

/* renamed from: X.2010  reason: invalid class name */
final class AnonymousClass2010 implements DialogInterface.OnDismissListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f26short = {731, 728, 725, 719, 718, 640, 728, 726, 731, 724, 721};
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        GETMODPC.classesInit0(97);
    }

    AnonymousClass2010(WebView webView2, Activity activity2, Dialog dialog2) {
        this.webView = webView2;
        this.activity = activity2;
        this.dialog = dialog2;
    }

    public static native WebView csns(Object obj);

    public static native Activity onnn(Object obj);

    public static native void onno(Object obj, Object obj2);

    public static native Dialog oson(Object obj);

    public static native short[] scsn();

    public native void onDismiss(DialogInterface dialogInterface);
}
