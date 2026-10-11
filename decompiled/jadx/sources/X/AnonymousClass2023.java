package X;

import android.content.Context;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/* renamed from: X.2023  reason: invalid class name */
class AnonymousClass2023 implements Runnable {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f30short = {550, 551, 613, 571, 572, 551, 570, 557, 612, 616, 550, 551, 613, 555, 553, 555, 544, 557, 612, 616, 549, 573, 571, 572, 613, 570, 557, 574, 553, 548, 545, 556, 553, 572, 557, 612, 616, 549, 553, 560, 613, 553, 559, 557, 629, 632, 1655, 1559, 1583, 1581, 1596, 1573, 1575, 1580, 1592, 1579, 1559, 1596, 1595, 1653, 1664, 1666, 1683, 2260, 2294, 2292, 2303, 2290, 2234, 2260, 2296, 2297, 2275, 2277, 2296, 2299, 920, 954, 937, 943, 933, 937, 513, 512, 578, 524, 526, 524, 519, 522, 990, 995, 1003, 1010, 1001, 1022, 1000, 566, 2982, 2961, 2961, 2956, 2961, 3011, 2949, 2950, 2967, 2944, 2955, 2954, 2957, 2948, 3011, 2966, 2963, 2951, 2946, 2967, 2950, 3011, 2951, 2946, 2967, 2946, 3033, 3011, 1615, 1657, 1663, 1656, 1635, 1633, 1625, 1660, 1640, 1645, 1656, 1641, 1608, 1637, 1645, 1632, 1635, 1643, 1508, 1513, 1532, 1517, 1531, 1532, 1502, 1517, 1530, 1531, 1505, 1511, 1510, 1483, 1511, 1516, 1517, 2468, 2473, 2492, 2477, 2491, 2492, 2462, 2477, 2490, 2491, 2465, 2471, 2470, 2438, 2473, 2469, 2477, 609, 598, 598, 587, 598, 516, 596, 581, 598, 599, 589, 586, 579, 516, 593, 596, 576, 581, 592, 577, 516, 622, 631, 619, 618, 542, 516, 2549, 2499, 2501, 2498, 2521, 2523, 2531, 2502, 2514, 2519, 2498, 2515, 2546, 2527, 2519, 2522, 2521, 2513, 1158, 1164, 1169, 1260, 1172, 1201, 1189, 1184, 1205, 1188, 1260, 1159, 1188, 1205, 1186, 1193};
    private final WeakReference<Context> contextRef;
    private volatile int phase;
    private String result;
    private String url;

    static {
        GETMODPC.classesInit0(55);
    }

    AnonymousClass2023(Context context) {
        Context context2 = context;
        Context scco = AnonymousClass2107.scco(context2);
        this.contextRef = new WeakReference<>(scco != null ? scco : context2);
    }

    public static native String cnsn(Object obj);

    public static native String cocc(Object obj, Object obj2);

    public static native WeakReference coos(Object obj);

    public static native int nnos(Object obj);

    public static native short[] noos();

    public static native boolean nsno(Object obj, Object obj2, Object obj3);

    public static native String ocoo(Object obj);

    public static native void oooo(Object obj, Object obj2);

    /* access modifiers changed from: protected */
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        return cocc(this, (String[]) objArr);
    }

    /* access modifiers changed from: protected */
    public native String doInBackground(String... strArr);

    /* access modifiers changed from: protected */
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        oooo(this, (String) obj);
    }

    /* access modifiers changed from: protected */
    public native void onPostExecute(String str);

    public native void run();

    public native void start(String str);
}
