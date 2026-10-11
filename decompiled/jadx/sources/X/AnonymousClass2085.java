package X;

import android.view.MotionEvent;
import android.view.View;
import com.GETMODPC;

/* renamed from: X.2085  reason: invalid class name */
final class AnonymousClass2085 implements View.OnTouchListener {
    private final View.OnClickListener listener;

    static {
        GETMODPC.classesInit0(76);
    }

    AnonymousClass2085(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public static native View.OnClickListener onnn(Object obj);

    public native boolean onTouch(View view, MotionEvent motionEvent);
}
