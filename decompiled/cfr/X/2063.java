/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

final class 2063
implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;
    private final int id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(9);
    }

    2063(Context context, int n8, CompoundButton compoundButton, Dialog dialog) {
        this.context = context;
        this.id = n8;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native Context ooos(Object var0);

    public static native int scsc(Object var0);

    public static native void sosn();

    public static native Dialog ssco(Object var0);

    public native void onClick(View var1);
}

