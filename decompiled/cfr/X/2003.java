/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

final class 2003
implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;
    private final int id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(67);
    }

    2003(Context context, int n8, CompoundButton compoundButton, Dialog dialog) {
        this.context = context;
        this.id = n8;
        this.toggle = compoundButton;
        this.dialog = dialog;
    }

    public static native void nccn();

    public static native int nssn(Object var0);

    public static native Dialog onos(Object var0);

    public static native Context sscn(Object var0);

    public native void onClick(View var1);
}

