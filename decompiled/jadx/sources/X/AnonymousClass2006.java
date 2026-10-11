package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GETMODPC;

/* renamed from: X.2006  reason: invalid class name */
final class AnonymousClass2006 implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final TextView message;
    private final TextView more;

    static {
        GETMODPC.classesInit0(70);
    }

    AnonymousClass2006(TextView textView, TextView textView2) {
        this.message = textView;
        this.more = textView2;
    }

    public static native TextView ococ(Object obj);

    public static native TextView snnn(Object obj);

    public native void onClick(View view);

    public native void onGlobalLayout();
}
