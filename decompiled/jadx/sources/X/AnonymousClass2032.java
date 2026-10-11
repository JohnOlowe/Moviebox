package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

/* renamed from: X.2032  reason: invalid class name */
final class AnonymousClass2032 implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;

    /* renamed from: id  reason: collision with root package name */
    private final int f77738id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(63);
    }

    AnonymousClass2032(Context context2, int i11, CompoundButton compoundButton, Dialog dialog2) {
        this.context = context2;
        this.f77738id = i11;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native void cooo();

    public static native Dialog ncsn(Object obj);

    public static native int ocos(Object obj);

    public static native Context ssos(Object obj);

    public native void onClick(View view);
}
