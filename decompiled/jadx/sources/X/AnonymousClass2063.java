package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

/* renamed from: X.2063  reason: invalid class name */
final class AnonymousClass2063 implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;

    /* renamed from: id  reason: collision with root package name */
    private final int f77739id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(9);
    }

    AnonymousClass2063(Context context2, int i11, CompoundButton compoundButton, Dialog dialog2) {
        this.context = context2;
        this.f77739id = i11;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native Context ooos(Object obj);

    public static native int scsc(Object obj);

    public static native void sosn();

    public static native Dialog ssco(Object obj);

    public native void onClick(View view);
}
