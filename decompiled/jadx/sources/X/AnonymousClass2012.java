package X;

import android.view.MotionEvent;
import android.view.View;
import com.GETMODPC;

/* renamed from: X.2012  reason: invalid class name */
final class AnonymousClass2012 implements View.OnTouchListener {
    private final View.OnClickListener listener;

    static {
        GETMODPC.classesInit0(101);
    }

    AnonymousClass2012(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public static native View.OnClickListener nonn(Object obj);

    public native boolean onTouch(View view, MotionEvent motionEvent);
}
