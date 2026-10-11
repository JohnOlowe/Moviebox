package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

/* renamed from: X.2076  reason: invalid class name */
final class AnonymousClass2076 implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;

    /* renamed from: id  reason: collision with root package name */
    private final int f77740id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(22);
    }

    AnonymousClass2076(Context context2, int i11, CompoundButton compoundButton, Dialog dialog2) {
        this.context = context2;
        this.f77740id = i11;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native void csso();

    public static native int ncco(Object obj);

    public static native Context noso(Object obj);

    public static native Dialog sccc(Object obj);

    public native void onClick(View view);
}
