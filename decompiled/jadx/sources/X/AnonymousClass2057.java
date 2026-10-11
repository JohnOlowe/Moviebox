package X;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GETMODPC;

/* renamed from: X.2057  reason: invalid class name */
final class AnonymousClass2057 implements ViewTreeObserver.OnScrollChangedListener, Runnable {
    private final LinearLayout container;
    private boolean pending;

    static {
        GETMODPC.classesInit0(47);
    }

    AnonymousClass2057(LinearLayout linearLayout) {
        this.container = linearLayout;
    }

    public static native LinearLayout nnco(Object obj);

    public static native boolean nooc(Object obj);

    public static native void oson(Object obj);

    public native void onScrollChanged();

    public native void run();
}
