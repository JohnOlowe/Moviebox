package X;

import android.app.Activity;
import android.widget.ImageView;
import com.GETMODPC;

/* renamed from: X.2078  reason: invalid class name */
final class AnonymousClass2078 implements Runnable {
    private final Activity activity;
    private final ImageView image;
    private final String url;

    static {
        GETMODPC.classesInit0(24);
    }

    AnonymousClass2078(Activity activity2, ImageView imageView, String str) {
        this.activity = activity2;
        this.image = imageView;
        this.url = str;
    }

    public static native ImageView cncs(Object obj);

    public static native String onoo(Object obj);

    public static native Activity ooos(Object obj);

    public native void run();
}
