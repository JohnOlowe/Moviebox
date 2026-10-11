/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.GETMODPC;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class 2058
extends CountDownTimer {
    private static final short[] short;
    private final TextView target;

    static {
        short[] sArray;
        GETMODPC.classesInit0(38);
        short[] sArray2 = sArray = new short[13];
        short[] sArray3 = sArray;
        sArray2[0] = 3198;
        sArray3[1] = 3142;
        sArray2[2] = 3140;
        sArray3[3] = 3165;
        sArray2[4] = 3085;
        sArray3[5] = 3101;
        sArray2[6] = 3166;
        sArray3[7] = 1331;
        sArray2[8] = 1291;
        sArray3[9] = 1289;
        sArray2[10] = 1296;
        sArray3[11] = 1344;
        sArray3[12] = 2520;
        short = sArray;
    }

    2058(TextView textView) {
        super(10000L, 1000L);
        this.target = textView;
    }

    public static native TextView onoo(Object var0);

    public static native short[] ooss();

    public native void onFinish();

    public native void onTick(long var1);
}

