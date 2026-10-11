package X;

import android.widget.TextView;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/* renamed from: X.2027  reason: invalid class name */
public final class AnonymousClass2027 implements Runnable {
    private final WeakReference textRef;

    static {
        GETMODPC.classesInit0(50);
    }

    public AnonymousClass2027(TextView textView) {
        this.textRef = new WeakReference(textView);
    }

    public static native WeakReference ssso(Object obj);

    public native void run();
}
