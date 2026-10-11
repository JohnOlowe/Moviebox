/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.content.Context;
import com.GETMODPC;
import java.util.concurrent.ConcurrentHashMap;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class 2102
implements Runnable {
    private static final short[] short;
    private final Context context;

    static {
        short[] sArray;
        GETMODPC.classesInit0(1);
        short[] sArray2 = sArray = new short[24];
        short[] sArray3 = sArray;
        sArray2[0] = 874;
        sArray3[1] = 891;
        sArray2[2] = 881;
        sArray3[3] = 893;
        sArray2[4] = 892;
        sArray3[5] = 2774;
        sArray2[6] = 2696;
        sArray3[7] = 2710;
        sArray2[8] = 2719;
        sArray3[9] = 3116;
        sArray2[10] = 3112;
        sArray3[11] = 3108;
        sArray2[12] = 3106;
        sArray3[13] = 3104;
        sArray2[14] = 3179;
        sArray3[15] = 3125;
        sArray2[16] = 3115;
        sArray3[17] = 3106;
        sArray2[18] = 2812;
        sArray3[19] = 2797;
        sArray2[20] = 2791;
        sArray3[21] = 2795;
        sArray2[22] = 2794;
        sArray3[23] = 2731;
        short = sArray;
    }

    2102(Context context) {
        this.context = context;
    }

    public static native ConcurrentHashMap ccsn();

    public static native Context onnn(Object var0);

    public static native short[] snco();

    public native void run();
}

