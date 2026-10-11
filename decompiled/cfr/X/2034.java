/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GETMODPC;

final class 2034
implements Runnable {
    private final Activity activity;
    private final ImageView image;
    private final String url;

    static {
        GETMODPC.classesInit0(65);
    }

    2034(Activity activity, ImageView imageView, String string2) {
        this.activity = activity;
        this.image = imageView;
        this.url = string2;
    }

    public static native Activity nsoo(Object var0);

    public static native String snsc(Object var0);

    public static native ImageView sonc(Object var0);

    public native void run();
}

