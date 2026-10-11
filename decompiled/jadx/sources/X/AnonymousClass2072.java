package X;

import android.view.MotionEvent;
import android.view.View;
import com.GETMODPC;

/* renamed from: X.2072  reason: invalid class name */
final class AnonymousClass2072 implements View.OnTouchListener {
    private final View.OnClickListener listener;

    static {
        GETMODPC.classesInit0(18);
    }

    AnonymousClass2072(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public static native View.OnClickListener cnos(Object obj);

    public native boolean onTouch(View view, MotionEvent motionEvent);
}
