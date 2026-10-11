/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

final class 2076
implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;
    private final int id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(22);
    }

    2076(Context context, int n8, CompoundButton compoundButton, Dialog dialog) {
        this.context = context;
        this.id = n8;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native void csso();

    public static native int ncco(Object var0);

    public static native Context noso(Object var0);

    public static native Dialog sccc(Object var0);

    public native void onClick(View var1);
}

