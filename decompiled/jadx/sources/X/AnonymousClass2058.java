package X;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.GETMODPC;

/* renamed from: X.2058  reason: invalid class name */
final class AnonymousClass2058 extends CountDownTimer {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f39short = {3198, 3142, 3140, 3165, 3085, 3101, 3166, 1331, 1291, 1289, 1296, 1344, 2520};
    private final TextView target;

    static {
        GETMODPC.classesInit0(38);
    }

    AnonymousClass2058(TextView textView) {
        super(10000, 1000);
        this.target = textView;
    }

    public static native TextView onoo(Object obj);

    public static native short[] ooss();

    public native void onFinish();

    public native void onTick(long j11);
}
