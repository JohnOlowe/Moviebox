package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.GETMODPC;

/* renamed from: X.2003  reason: invalid class name */
final class AnonymousClass2003 implements View.OnClickListener {
    private final Context context;
    private final Dialog dialog;

    /* renamed from: id  reason: collision with root package name */
    private final int f77737id;
    private final CompoundButton toggle;

    static {
        GETMODPC.classesInit0(67);
    }

    AnonymousClass2003(Context context2, int i11, CompoundButton compoundButton, Dialog dialog2) {
        this.context = context2;
        this.f77737id = i11;
        this.toggle = compoundButton;
        this.dialog = dialog2;
    }

    public static native void nccn();

    public static native int nssn(Object obj);

    public static native Dialog onos(Object obj);

    public static native Context sscn(Object obj);

    public native void onClick(View view);
}
