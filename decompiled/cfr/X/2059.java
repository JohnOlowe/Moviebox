/*
 * Decompiled with CFR 0.152.
 */
package X;

import X.2103;
import X.2107;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.Switch;
import com.GETMODPC;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class 2059
extends Switch {
    private static final short[] short;
    private final Paint paint;

    static {
        short[] sArray;
        GETMODPC.classesInit0(39);
        short[] sArray2 = sArray = new short[21];
        short[] sArray3 = sArray;
        sArray2[0] = 576;
        sArray3[1] = 599;
        sArray2[2] = 594;
        sArray3[3] = 597;
        sArray2[4] = 602;
        sArray3[5] = 550;
        sArray2[6] = 594;
        sArray3[7] = 1499;
        sArray2[8] = 1483;
        sArray3[9] = 1465;
        sArray2[10] = 1484;
        sArray3[11] = 1480;
        sArray2[12] = 1485;
        sArray3[13] = 1486;
        sArray2[14] = 1619;
        sArray3[15] = 1590;
        sArray2[16] = 1590;
        sArray3[17] = 1590;
        sArray2[18] = 1590;
        sArray3[19] = 1590;
        sArray3[20] = 1590;
        short = sArray;
    }

    public 2059(Context context) {
        super(context);
        Paint paint;
        boolean bl = true;
        this.paint = paint = new Paint(bl ? 1 : 0);
        2107.nson(this, false);
        2103.csoo(this, bl);
        2103.nonn(this, bl);
    }

    public static native Paint conn(Object var0);

    public static native short[] nnoc();

    public static native void nnos(Object var0, int var1, int var2);

    protected native void onDraw(Canvas var1);

    protected native void onMeasure(int var1, int var2);

    public native void setChecked(boolean var1);
}

