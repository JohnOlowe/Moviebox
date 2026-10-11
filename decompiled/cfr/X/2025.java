/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.os.Handler;
import android.widget.TextView;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class 2025
implements Runnable {
    private static final short[] short;
    private final Handler handler;
    private boolean showUpdateText;
    private final WeakReference textRef;
    private final String versionValue;

    static {
        short[] sArray;
        GETMODPC.classesInit0(48);
        short[] sArray2 = sArray = new short[9];
        short[] sArray3 = sArray;
        sArray2[0] = 2994;
        sArray3[1] = 2949;
        sArray2[2] = 2962;
        sArray3[3] = 2970;
        sArray2[4] = 2975;
        sArray3[5] = 2962;
        sArray2[6] = 2961;
        sArray3[7] = 2975;
        sArray3[8] = 2966;
        short = sArray;
    }

    public 2025(Handler handler, TextView textView, String string2) {
        WeakReference<TextView> weakReference;
        this.handler = handler;
        this.textRef = weakReference = new WeakReference<TextView>(textView);
        this.versionValue = string2;
        this.showUpdateText = true;
    }

    public static native boolean nocc(Object var0);

    public static native short[] nscn();

    public static native WeakReference nsno(Object var0);

    public static native Handler nsso(Object var0);

    public static native String ocss(Object var0);

    public native void run();
}

