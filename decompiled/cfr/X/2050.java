/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.GETMODPC;

public final class 2050
implements View.OnClickListener {
    public final /* synthetic */ boolean[] f$0;
    public final /* synthetic */ SharedPreferences f$1;
    public final /* synthetic */ Switch f$2;
    public final /* synthetic */ LinearLayout f$3;
    public final /* synthetic */ Dialog f$4;

    static {
        GETMODPC.classesInit0(40);
    }

    public /* synthetic */ 2050(boolean[] blArray, SharedPreferences sharedPreferences, Switch switch_, LinearLayout linearLayout, Dialog dialog) {
        this.f$0 = blArray;
        this.f$1 = sharedPreferences;
        this.f$2 = switch_;
        this.f$3 = linearLayout;
        this.f$4 = dialog;
    }

    public static native void nons(Object var0, Object var1, Object var2, Object var3, Object var4, Object var5);

    public final native void onClick(View var1);
}

