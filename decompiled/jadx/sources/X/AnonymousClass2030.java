package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2030  reason: invalid class name */
final class AnonymousClass2030 implements Runnable {
    private final Activity activity;
    private final Bitmap bitmap;
    private final ImageView image;

    static {
        GETMODPC.classesInit0(61);
    }

    AnonymousClass2030(Activity activity2, ImageView imageView, Bitmap bitmap2) {
        this.activity = activity2;
        this.image = imageView;
        this.bitmap = bitmap2;
    }

    public static native ImageView ncoo(Object obj);

    public static native Activity nons(Object obj);

    public static native Bitmap soos(Object obj);

    public native void run();
}
