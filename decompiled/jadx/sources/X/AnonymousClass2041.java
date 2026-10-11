package X;

import android.view.MotionEvent;
import android.view.View;
import com.GETMODPC;

/* renamed from: X.2041  reason: invalid class name */
final class AnonymousClass2041 implements View.OnTouchListener {
    private final View.OnClickListener listener;

    static {
        GETMODPC.classesInit0(32);
    }

    AnonymousClass2041(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public static native View.OnClickListener onoc(Object obj);

    public native boolean onTouch(View view, MotionEvent motionEvent);
}
