/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GETMODPC;

final class 2006
implements View.OnClickListener,
ViewTreeObserver.OnGlobalLayoutListener {
    private final TextView message;
    private final TextView more;

    static {
        GETMODPC.classesInit0(70);
    }

    2006(TextView textView, TextView textView2) {
        this.message = textView;
        this.more = textView2;
    }

    public static native TextView ococ(Object var0);

    public static native TextView snnn(Object var0);

    public native void onClick(View var1);

    public native void onGlobalLayout();
}

