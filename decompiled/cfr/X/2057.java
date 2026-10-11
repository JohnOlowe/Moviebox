/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GETMODPC;

final class 2057
implements ViewTreeObserver.OnScrollChangedListener,
Runnable {
    private final LinearLayout container;
    private boolean pending;

    static {
        GETMODPC.classesInit0(47);
    }

    2057(LinearLayout linearLayout) {
        this.container = linearLayout;
    }

    public static native LinearLayout nnco(Object var0);

    public static native boolean nooc(Object var0);

    public static native void oson(Object var0);

    public native void onScrollChanged();

    public native void run();
}

