package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2065  reason: invalid class name */
final class AnonymousClass2065 implements Runnable {
    private final Activity activity;
    private final ImageView image;
    private final String url;

    static {
        GETMODPC.classesInit0(11);
    }

    AnonymousClass2065(Activity activity2, ImageView imageView, String str) {
        this.activity = activity2;
        this.image = imageView;
        this.url = str;
    }

    public static native ImageView cocn(Object obj);

    public static native Activity oncn(Object obj);

    public static native String ooos(Object obj);

    public native void run();
}
