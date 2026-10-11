package X;

import android.os.Handler;
import android.widget.TextView;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/* renamed from: X.2025  reason: invalid class name */
public final class AnonymousClass2025 implements Runnable {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f32short = {2994, 2949, 2962, 2970, 2975, 2962, 2961, 2975, 2966};
    private final Handler handler;
    private boolean showUpdateText = true;
    private final WeakReference textRef;
    private final String versionValue;

    static {
        GETMODPC.classesInit0(48);
    }

    public AnonymousClass2025(Handler handler2, TextView textView, String str) {
        this.handler = handler2;
        this.textRef = new WeakReference(textView);
        this.versionValue = str;
    }

    public static native boolean nocc(Object obj);

    public static native short[] nscn();

    public static native WeakReference nsno(Object obj);

    public static native Handler nsso(Object obj);

    public static native String ocss(Object obj);

    public native void run();
}
