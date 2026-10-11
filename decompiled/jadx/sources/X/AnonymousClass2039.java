package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.GETMODPC;

/* renamed from: X.2039  reason: invalid class name */
final class AnonymousClass2039 implements DialogInterface.OnDismissListener {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f37short = {1350, 1349, 1352, 1362, 1363, 1309, 1349, 1355, 1350, 1353, 1356};
    private final Activity activity;
    private final Dialog dialog;
    private final WebView webView;

    static {
        GETMODPC.classesInit0(60);
    }

    AnonymousClass2039(WebView webView2, Activity activity2, Dialog dialog2) {
        this.webView = webView2;
        this.activity = activity2;
        this.dialog = dialog2;
    }

    public static native void cosn(Object obj, Object obj2);

    public static native Activity nssn(Object obj);

    public static native WebView onco(Object obj);

    public static native Dialog sosn(Object obj);

    public static native short[] ssos();

    public native void onDismiss(DialogInterface dialogInterface);
}
