/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GETMODPC;

final class 2065
implements Runnable {
    private final Activity activity;
    private final ImageView image;
    private final String url;

    static {
        GETMODPC.classesInit0(11);
    }

    2065(Activity activity, ImageView imageView, String string2) {
        this.activity = activity;
        this.image = imageView;
        this.url = string2;
    }

    public static native ImageView cocn(Object var0);

    public static native Activity oncn(Object var0);

    public static native String ooos(Object var0);

    public native void run();
}

