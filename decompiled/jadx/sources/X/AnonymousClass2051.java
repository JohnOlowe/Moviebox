package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.GETMODPC;

/* renamed from: X.2051  reason: invalid class name */
public final /* synthetic */ class AnonymousClass2051 implements View.OnClickListener {
    public final /* synthetic */ boolean[] f$0;
    public final /* synthetic */ SharedPreferences f$1;
    public final /* synthetic */ Switch f$2;
    public final /* synthetic */ LinearLayout f$3;
    public final /* synthetic */ Dialog f$4;
    public final /* synthetic */ Activity f$5;

    static {
        GETMODPC.classesInit0(41);
    }

    public /* synthetic */ AnonymousClass2051(boolean[] zArr, SharedPreferences sharedPreferences, Switch switchR, LinearLayout linearLayout, Dialog dialog, Activity activity) {
        this.f$0 = zArr;
        this.f$1 = sharedPreferences;
        this.f$2 = switchR;
        this.f$3 = linearLayout;
        this.f$4 = dialog;
        this.f$5 = activity;
    }

    public static native void sooo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7);

    public final native void onClick(View view);
}
