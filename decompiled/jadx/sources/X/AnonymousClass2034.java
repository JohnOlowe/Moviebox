package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2034  reason: invalid class name */
final class AnonymousClass2034 implements Runnable {
    private final Activity activity;
    private final ImageView image;
    private final String url;

    static {
        GETMODPC.classesInit0(65);
    }

    AnonymousClass2034(Activity activity2, ImageView imageView, String str) {
        this.activity = activity2;
        this.image = imageView;
        this.url = str;
    }

    public static native Activity nsoo(Object obj);

    public static native String snsc(Object obj);

    public static native ImageView sonc(Object obj);

    public native void run();
}
