package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2061  reason: invalid class name */
final class AnonymousClass2061 implements Runnable {
    private final Activity activity;
    private final Bitmap bitmap;
    private final ImageView image;

    static {
        GETMODPC.classesInit0(7);
    }

    AnonymousClass2061(Activity activity2, ImageView imageView, Bitmap bitmap2) {
        this.activity = activity2;
        this.image = imageView;
        this.bitmap = bitmap2;
    }

    public static native Bitmap ncos(Object obj);

    public static native ImageView nsoo(Object obj);

    public static native Activity snos(Object obj);

    public native void run();
}
