package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GETMODPC;

/* renamed from: X.2079  reason: invalid class name */
final class AnonymousClass2079 implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final TextView message;
    private final TextView more;

    static {
        GETMODPC.classesInit0(25);
    }

    AnonymousClass2079(TextView textView, TextView textView2) {
        this.message = textView;
        this.more = textView2;
    }

    public static native TextView nonn(Object obj);

    public static native TextView ocsc(Object obj);

    public native void onClick(View view);

    public native void onGlobalLayout();
}
