package X;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.GETMODPC;

/* renamed from: X.2050  reason: invalid class name */
public final /* synthetic */ class AnonymousClass2050 implements View.OnClickListener {
    public final /* synthetic */ boolean[] f$0;
    public final /* synthetic */ SharedPreferences f$1;
    public final /* synthetic */ Switch f$2;
    public final /* synthetic */ LinearLayout f$3;
    public final /* synthetic */ Dialog f$4;

    static {
        GETMODPC.classesInit0(40);
    }

    public /* synthetic */ AnonymousClass2050(boolean[] zArr, SharedPreferences sharedPreferences, Switch switchR, LinearLayout linearLayout, Dialog dialog) {
        this.f$0 = zArr;
        this.f$1 = sharedPreferences;
        this.f$2 = switchR;
        this.f$3 = linearLayout;
        this.f$4 = dialog;
    }

    public static native void nons(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    public final native void onClick(View view);
}
