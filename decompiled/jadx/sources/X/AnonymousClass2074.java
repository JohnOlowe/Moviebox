package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2074  reason: invalid class name */
final class AnonymousClass2074 implements Runnable {
    private final Activity activity;
    private final Bitmap bitmap;
    private final ImageView image;

    static {
        GETMODPC.classesInit0(20);
    }

    AnonymousClass2074(Activity activity2, ImageView imageView, Bitmap bitmap2) {
        this.activity = activity2;
        this.image = imageView;
        this.bitmap = bitmap2;
    }

    public static native Activity cnsc(Object obj);

    public static native Bitmap cosn(Object obj);

    public static native ImageView coss(Object obj);

    public native void run();
}
