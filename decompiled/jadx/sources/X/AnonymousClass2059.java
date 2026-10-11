package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.Switch;
import com.GETMODPC;

/* renamed from: X.2059  reason: invalid class name */
public final class AnonymousClass2059 extends Switch {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f40short = {576, 599, 594, 597, 602, 550, 594, 1499, 1483, 1465, 1484, 1480, 1485, 1486, 1619, 1590, 1590, 1590, 1590, 1590, 1590};
    private final Paint paint = new Paint(1);

    static {
        GETMODPC.classesInit0(39);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnonymousClass2059(Context context) {
        super(context);
        AnonymousClass2107.nson(this, false);
        AnonymousClass2103.csoo(this, true);
        AnonymousClass2103.nonn(this, true);
    }

    public static native Paint conn(Object obj);

    public static native short[] nnoc();

    public static native void nnos(Object obj, int i11, int i12);

    /* access modifiers changed from: protected */
    public native void onDraw(Canvas canvas);

    /* access modifiers changed from: protected */
    public native void onMeasure(int i11, int i12);

    public native void setChecked(boolean z10);
}
