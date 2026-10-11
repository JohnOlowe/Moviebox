/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.widget.TextView;
import com.GETMODPC;

final class 2008
implements Runnable {
    private final TextView button;

    static {
        GETMODPC.classesInit0(72);
    }

    2008(TextView textView) {
        this.button = textView;
    }

    public static native TextView scsc(Object var0);

    public native void run();
}

