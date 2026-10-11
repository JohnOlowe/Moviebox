/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.GETMODPC;

public final class 2051
implements View.OnClickListener {
    public final /* synthetic */ boolean[] f$0;
    public final /* synthetic */ SharedPreferences f$1;
    public final /* synthetic */ Switch f$2;
    public final /* synthetic */ LinearLayout f$3;
    public final /* synthetic */ Dialog f$4;
    public final /* synthetic */ Activity f$5;

    static {
        GETMODPC.classesInit0(41);
    }

    public /* synthetic */ 2051(boolean[] blArray, SharedPreferences sharedPreferences, Switch switch_, LinearLayout linearLayout, Dialog dialog, Activity activity) {
        this.f$0 = blArray;
        this.f$1 = sharedPreferences;
        this.f$2 = switch_;
        this.f$3 = linearLayout;
        this.f$4 = dialog;
        this.f$5 = activity;
    }

    public static native void sooo(Object var0, Object var1, Object var2, Object var3, Object var4, Object var5, Object var6);

    public final native void onClick(View var1);
}

