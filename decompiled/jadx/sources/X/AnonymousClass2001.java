package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2001  reason: invalid class name */
final class AnonymousClass2001 implements Runnable {
    private final Activity activity;
    private final Bitmap bitmap;
    private final ImageView image;

    static {
        GETMODPC.classesInit0(81);
    }

    AnonymousClass2001(Activity activity2, ImageView imageView, Bitmap bitmap2) {
        this.activity = activity2;
        this.image = imageView;
        this.bitmap = bitmap2;
    }

    public static native Activity cnso(Object obj);

    public static native Bitmap sccn(Object obj);

    public static native ImageView scon(Object obj);

    public native void run();
}
