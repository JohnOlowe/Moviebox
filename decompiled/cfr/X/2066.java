/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GETMODPC;

final class 2066
implements View.OnClickListener,
ViewTreeObserver.OnGlobalLayoutListener {
    private final TextView message;
    private final TextView more;

    static {
        GETMODPC.classesInit0(12);
    }

    2066(TextView textView, TextView textView2) {
        this.message = textView;
        this.more = textView2;
    }

    public static native TextView ncsn(Object var0);

    public static native TextView ocns(Object var0);

    public native void onClick(View var1);

    public native void onGlobalLayout();
}

