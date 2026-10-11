/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.view.MotionEvent;
import android.view.View;
import com.GETMODPC;

final class 2012
implements View.OnTouchListener {
    private final View.OnClickListener listener;

    static {
        GETMODPC.classesInit0(101);
    }

    2012(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public static native View.OnClickListener nonn(Object var0);

    public native boolean onTouch(View var1, MotionEvent var2);
}

