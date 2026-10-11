package X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.GradientDrawable;
import com.GETMODPC;

/* renamed from: X.2013  reason: invalid class name */
public final class AnonymousClass2013 implements DialogInterface.OnClickListener, Runnable {
    private static volatile int blockedActivityId;
    private static final byte[] expectedSignature = noco(AnonymousClass2103.nono(csss(), 0, 64, 1360));

    /* renamed from: short  reason: not valid java name */
    private static final short[] f27short = {1382, 1329, 1383, 1382, 1381, 1329, 1384, 1333, 1380, 1381, 1332, 1329, 1330, 1382, 1330, 1380, 1384, 1329, 1329, 1381, 1330, 1334, 1331, 1380, 1333, 1384, 1333, 1383, 1376, 1382, 1381, 1385, 1330, 1379, 1380, 1383, 1383, 1384, 1377, 1332, 1333, 1382, 1380, 1331, 1379, 1334, 1334, 1381, 1379, 1376, 1334, 1378, 1383, 1332, 1331, 1380, 1379, 1334, 1377, 1330, 1333, 1385, 1329, 1380, 2425, -11954, -10350, -2180, 2387, 2336, 2358, 2352, 2342, 2337, 2362, 2343, 2346, 2387, 2340, 2354, 2337, 2365, 2362, 2365, 2356, 2387, -11954, -10350, -2180, 987, 1020, 1014, 1016, 957, 974, 1010, 1019, 1001, 1002, 1020, 1007, 1016, 957, 985, 1016, 1001, 1016, 1022, 1001, 1016, 1017, 919, 919, 969, 1013, 1016, 957, 1022, 1000, 1007, 1007, 1016, 1011, 1001, 957, 1003, 1016, 1007, 1006, 1012, 1010, 1011, 957, 1010, 1019, 957, 1001, 1013, 1016, 957, 1020, 1005, 1005, 957, 1012, 1006, 957, 1011, 1010, 1001, 957, 1006, 1016, 1022, 1000, 1007, 1016, 947, 957, 985, 1010, 1002, 1011, 1009, 1010, 1020, 1017, 957, 1001, 1013, 1016, 957, 1009, 1020, 1001, 1016, 1006, 1001, 957, 1003, 1016, 1007, 1006, 1012, 1010, 1011, 957, 1019, 1007, 1010, 1008, 957, 1010, 1000, 1007, 957, 1010, 1019, 1019, 1012, 1022, 1012, 1020, 1009, 957, 1002, 1016, 1023, 1006, 1012, 1001, 1016, 947, 919, 2981, 2958, 2966, 2959, 2957, 2958, 2944, 2949, 3009, 2951, 2963, 2958, 2956, 3009, 2998, 2948, 2947, 2962, 2952, 2965, 2948, 678, 700, 690, 699, 700, 699, 690, 668, 699, 691, 698, 2941, 2932, 2918, 2904, 2912, 2937, 2913, 2940, 2917, 2937, 2928, 2886, 2940, 2930, 2939, 2928, 2919, 2918, 1649, 1651, 1634, 1623, 1638, 1661, 1621, 1657, 1656, 1634, 1651, 1656, 1634, 1637, 1605, 1663, 1649, 1656, 1651, 1636, 1637, 1134, 1132, 1149, 1114, 1120, 1134, 1127, 1120, 1127, 1134, 1098, 1132, 1147, 1149, 1120, 1135, 1120, 1130, 1128, 1149, 1132, 1089, 1120, 1146, 1149, 1126, 1147, 1136, 286, 261, 268, 352, 383, 376, 379, 560, 575, 565, 547, 574, 568, 565, 639, 568, 575, 549, 564, 575, 549, 639, 560, 562, 549, 568, 574, 575, 639, 519, 536, 532, 518, 1656, 1636, 1636, 1632, 1635, 1578, 1599, 1599, 1655, 1653, 1636, 1661, 1663, 1652, 1632, 1651, 1598, 1651, 1663, 1661};
    private static volatile int state;
    private static volatile int warningActivityId;
    private static volatile int warningState;
    private final Activity activity;

    static {
        GETMODPC.classesInit0(102);
    }

    private AnonymousClass2013(Activity activity2) {
        this.activity = activity2;
    }

    public static native synchronized void check(Context context);

    public static native boolean coco(Object obj);

    private static native GradientDrawable createPanelBackground();

    private static native GradientDrawable createPrimaryButton();

    private static native GradientDrawable createSecondaryButton();

    public static native void cssc(Object obj);

    public static native short[] csss();

    private static native synchronized void deliverScheduledWarning(Context context);

    private static native byte[] hexToBytes(String str);

    public static native int nnoo();

    public static native byte[] noco(Object obj);

    public static native int nosc();

    public static native int nsns();

    public static native Activity onco(Object obj);

    public static native int onno();

    public static native int onoo(Object obj, Object obj2);

    public static native void oooc(Object obj);

    public static native void osoc(Object obj);

    public static native void ossn(Object obj);

    private static native synchronized void prepareBlockedWindow(Context context);

    private static native synchronized void requestWarningOnce(Context context);

    public static native GradientDrawable sccn();

    private static native void scheduleWarning(Context context);

    private static native boolean showWarning(Context context);

    public static native boolean signature(Context context);

    public static native void snos(Object obj);

    public static native int snsn(Object obj, Object obj2);

    public static native GradientDrawable sooo();

    public static native int ssco(Object obj, boolean z10);

    public static native byte[] sscs();

    private static native void styleDialog(AlertDialog alertDialog);

    private static native int verifyLegacy(PackageManager packageManager, String str);

    private static native int verifyModern(PackageManager packageManager, String str);

    private static native int verifySignatures(Signature[] signatureArr, boolean z10);

    public native void onClick(DialogInterface dialogInterface, int i11);

    public native void run();
}
