/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.widget.TextView;
import com.GETMODPC;
import java.lang.ref.WeakReference;

public final class 2027
implements Runnable {
    private final WeakReference textRef;

    static {
        GETMODPC.classesInit0(50);
    }

    public 2027(TextView textView) {
        WeakReference<TextView> weakReference;
        this.textRef = weakReference = new WeakReference<TextView>(textView);
    }

    public static native WeakReference ssso(Object var0);

    public native void run();
}

