/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.widget.TextView;
import com.GETMODPC;

final class 2068
implements Runnable {
    private final TextView button;

    static {
        GETMODPC.classesInit0(15);
    }

    2068(TextView textView) {
        this.button = textView;
    }

    public static native TextView ocos(Object var0);

    public native void run();
}

