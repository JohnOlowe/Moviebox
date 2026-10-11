/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GETMODPC;

final class 2030
implements Runnable {
    private final Activity activity;
    private final Bitmap bitmap;
    private final ImageView image;

    static {
        GETMODPC.classesInit0(61);
    }

    2030(Activity activity, ImageView imageView, Bitmap bitmap2) {
        this.activity = activity;
        this.image = imageView;
        this.bitmap = bitmap2;
    }

    public static native ImageView ncoo(Object var0);

    public static native Activity nons(Object var0);

    public static native Bitmap soos(Object var0);

    public native void run();
}

