package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.GETMODPC;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.2014  reason: invalid class name */
public class AnonymousClass2014 {
    private static final String GITHUB_JSON_URL = null;
    private static final String TAG = AnonymousClass2106.soco(nsos(), 0, 18, 674);
    private static WeakReference<Context> currentContextRef;
    private static WeakReference<Dialog> currentDialogRef;
    private static WeakReference currentOwnerRef;
    private static int fetchRetryCount;
    private static boolean hasShownThisSession;
    private static JSONObject latestUpdateData;
    private static boolean lifecycleRegistered;

    /* renamed from: short  reason: not valid java name */
    private static final short[] f28short = {737, 727, 721, 726, 717, 719, 759, 722, 710, 707, 726, 711, 742, 715, 707, 718, 717, 709, 2158, 2170, 2063, 2172, 2059, 2059, 2059, 1938, 1923, 2039, 1929, 1927, 2039, 2039, 3143, 3156, 3105, 3158, 3158, 3159, 3106, 2386, 2369, 2377, 2368, 2374, 2371, 2377, 2291, 2272, 2276, 2272, 2194, 2273, 2276, 908, 925, 1002, 922, 1005, 1001, 1001, 1012, 962, 964, 963, 984, 986, 994, 967, 979, 982, 963, 978, 1011, 990, 982, 987, 984, 976, 2760, 2815, 2815, 2786, 2815, 2733, 2815, 2792, 2795, 2815, 2792, 2814, 2789, 2788, 2787, 2794, 2733, 2793, 2788, 2796, 2785, 2786, 2794, 2733, 2786, 2787, 2733, 2809, 2789, 2792, 2784, 2792, 2733, 2798, 2789, 2796, 2787, 2794, 2792, 2743, 2733, 2871, 2816, 2816, 2845, 2816, 2898, 2843, 2844, 2898, 2842, 2835, 2844, 2838, 2846, 2839, 2865, 2845, 2844, 2836, 2843, 2837, 2823, 2816, 2835, 2822, 2843, 2845, 2844, 2865, 2842, 2835, 2844, 2837, 2839, 2838, 2888, 2898, 283, 276, 286, 264, 277, 275, 286, 340, 275, 276, 270, 287, 276, 270, 340, 283, 281, 270, 275, 277, 276, 340, 311, 315, 307, 308, 1488, 1503, 1493, 1475, 1502, 1496, 1493, 1439, 1496, 1503, 1477, 1492, 1503, 1477, 1439, 1490, 1488, 1477, 1492, 1494, 1502, 1475, 1480, 1439, 1529, 1534, 1532, 1524, 438, 385, 385, 412, 385, 467, 406, 395, 410, 391, 410, 413, 404, 467, 402, 387, 387, 457, 467, 414, 424, 430, 425, 434, 432, 392, 429, 441, 444, 425, 440, 409, 436, 444, 433, 434, 442, 1593, 1550, 1550, 1555, 1550, 1628, 1560, 1557, 1551, 1553, 1557, 1551, 1551, 1557, 1554, 1563, 1628, 1560, 1557, 1565, 1552, 1555, 1563, 1628, 1565, 1562, 1544, 1561, 1550, 1628, 1560, 1555, 1547, 1554, 1552, 1555, 1565, 1560, 1606, 1628, 918, 928, 934, 929, 954, 952, 896, 933, 945, 948, 929, 944, 913, 956, 948, 953, 954, 946, 877, 866, 872, 894, 867, 869, 872, 802, 869, 866, 888, 873, 866, 888, 802, 877, 879, 888, 869, 867, 866, 802, 858, 837, 841, 859, 425, 395, 388, 388, 389, 414, 458, 389, 410, 399, 388, 458, 398, 389, 413, 388, 390, 389, 395, 398, 458, 390, 387, 388, 385, 2608, 2567, 2567, 2586, 2567, 2645, 2586, 2565, 2576, 2587, 2588, 2587, 2578, 2645, 2577, 2586, 2562, 2587, 2585, 2586, 2580, 2577, 2645, 2585, 2588, 2587, 2590, 2639, 2645, 1773, 1755, 1757, 1754, 1729, 1731, 1787, 1758, 1738, 1743, 1754, 1739, 1770, 1735, 1743, 1730, 1729, 1737, 3279, 3321, 3327, 3320, 3299, 3297, 3289, 3324, 3304, 3309, 3320, 3305, 3272, 3301, 3309, 3296, 3299, 3307, 711, 729, 734, 724, 735, 711, 1285, 1376, 1376, 1376, 1376, 1376, 1376, 2529, 2546, 2554, 2547, 2549, 2544, 2554, 1048, 1061, 1080, 1056, 1065, 2219, 2224, 2238, 2225, 2221, 2236, 2230, 2220, 2218, 2182, 2219, 2236, 2238, 2220, 2229, 2232, 2219, 2295, 2221, 2221, 2239, 3154, 3173, 3173, 3192, 3173, 3127, 3195, 3192, 3190, 3187, 3198, 3193, 3184, 3127, 3188, 3170, 3172, 3171, 3192, 3194, 3127, 3185, 3192, 3193, 3171, 3117, 3127, 2106, 2143, 2143, 2143, 2143, 2143, 2143, 1942, 1959, 1959, 1945, 1974, 1978, 1970, 1781, 1680, 1680, 1680, 1680, 1680, 1680, 2133, 2096, 2096, 2096, 2096, 2096, 2096, 601, 634, 626, 566, 576, 627, 612, 613, 639, 633, 632, 566, 1394, 1381, 1388, 1381, 1377, 1395, 1381, 1348, 1377, 1396, 1381, 2366, 2351, 2392, 2344, 2399, 2395, 2395, 2299, 2282, 2205, 2285, 2202, 2206, 2206, 828, 770, 790, 3308, 3294, 3127, 10919, 2725, 8700, 510, 510, 726, 691, 691, 691, 691, 691, 691, 2918, 2819, 2819, 2819, 2819, 2819, 2819, 1225, 1236, 1221, 1240, 1556, 1650, 1650, 1650, 1650, 1650, 1650, 2461, 2456, 2444, 2441, 2460, 2445, 2536, 2438, 2439, 2463, 506, 493, 415, 495, 490, 415, 415, 1468, 1463, 1455, 1462, 1460, 1463, 1465, 1468, 1428, 1457, 1462, 1459, 1996, 1992, 1988, 1986, 1984, 1931, 2005, 1995, 1986, 3289, 3310, 3310, 3315, 3310, 3260, 3312, 3315, 3325, 3320, 3317, 3314, 3323, 3260, 3322, 3310, 3315, 3313, 3260, 3325, 3311, 3311, 3321, 3304, 3311, 3238, 3260, 678, 684, 656, 698, 703, 683, 686, 699, 682, 3150, 3160, 3147, 3165, 3147, 3144, 3142, 3151, 1512, 1503, 1503, 1474, 1503, 1421, 1473, 1474, 1484, 1481, 1476, 1475, 1482, 1421, 1483, 1503, 1474, 1472, 1421, 1481, 1503, 1484, 1498, 1484, 1487, 1473, 1480, 1431, 1421, 2932, 2883, 2883, 2910, 2883, 2833, 2884, 2882, 2904, 2911, 2902, 2833, 2896, 2881, 2881, 2833, 2904, 2898, 2910, 2911, 2827, 2833, 2926, 2905, 2905, 2884, 2905, 2827, 2904, 2883, 2884, 2908, 2882, 2885, 2892, 2827, 2910, 2907, 2895, 2890, 2911, 2894, 2827, 2895, 2882, 2890, 2887, 2884, 2892, 2833, 2827, 2541, 2535, 2554, 2517, 2540, 2533, 2552, 2537, 2543, 2517, 2559, 2554, 2542, 2539, 2558, 2543, 1755, 1742, 1733, 1743, 1730, 1733, 1740, 698, 675, 703, 702, 1498, 1495, 1474, 1491, 1477, 1474, 1504, 1491, 1476, 1477, 1503, 1497, 1496, 1525, 1497, 1490, 1491, 2674, 2687, 2666, 2683, 2669, 2666, 2632, 2683, 2668, 2669, 2679, 2673, 2672, 2640, 2687, 2675, 2683, 3020, 3033, 3026, 3032, 3029, 3026, 3035, 2977, 3000, 2980, 2981, 2466, 2472, 2485, 2458, 2467, 2474, 2487, 2470, 2464, 2458, 2480, 2485, 2465, 2468, 2481, 2464, 1419, 1438, 1429, 1439, 1426, 1429, 1436, 1686, 1679, 1683, 1682, 2539, 2534, 2547, 2530, 2548, 2547, 2513, 2530, 2549, 2548, 2542, 2536, 2537, 2500, 2536, 2531, 2530, 708, 713, 732, 717, 731, 732, 766, 717, 730, 731, 705, 711, 710, 742, 713, 709, 717, 854, 835, 840, 834, 847, 840, 833, 3084, 3093, 3081, 3080};

    static {
        GETMODPC.classesInit0(87);
    }

    public AnonymousClass2014() {
    }

    public static native boolean ccsn(Object obj, Object obj2, Object obj3);

    public static native synchronized void clearFetchedUpdate();

    public static native boolean cncs();

    public static native WeakReference cnno();

    public static native boolean cnos();

    public static native TextView coco(Object obj, Object obj2, int i11, int i12, boolean z10);

    public static native WeakReference cooc();

    public static native void cosn(Object obj, Object obj2);

    private static native GradientDrawable createPremiumButtonBackground();

    private static native GradientDrawable createPremiumDialogBackground();

    private static native TextView createTextViewButton(Context context, String str, int i11, int i12, boolean z10);

    private static native int dpToPx(Context context, int i11);

    private static native int getDarkerColor(int i11, float f11);

    public static native void handleConfigurationChanged(Configuration configuration);

    private static native boolean isUpdateNeeded(Context context, String str, String str2);

    static /* synthetic */ void lambda$showUpdateDialog$0() {
        AnonymousClass2104.ooon(AnonymousClass2105.cnss());
        AnonymousClass2105.ccoo(0);
    }

    static /* synthetic */ void lambda$showUpdateDialog$1() {
        AnonymousClass2104.ooon(AnonymousClass2105.cnss());
        AnonymousClass2105.ccoo(0);
    }

    static /* synthetic */ void lambda$showUpdateDialog$2(Dialog dialog, Context context, View view) {
        View view2 = view;
        Context context2 = context;
        Dialog dialog2 = dialog;
        try {
            if (AnonymousClass2105.ncco(dialog2)) {
                AnonymousClass2104.cscs(dialog2);
            }
            AnonymousClass2104.onos(cnno());
            if (context2 instanceof Activity) {
                AnonymousClass2105.cono((Activity) context2);
                AnonymousClass2105.nsoo(new Handler(AnonymousClass2107.ncos()), new AnonymousClass2015(), 200);
                return;
            }
            Intent intent = new Intent(AnonymousClass2103.nono(nsos(), 156, 26, 378));
            AnonymousClass2105.ssso(intent, AnonymousClass2104.oson(nsos(), 182, 28, 1457));
            AnonymousClass2105.ncso(intent, 268468224);
            AnonymousClass2104.snon(context2, intent);
            AnonymousClass2105.nsoo(new Handler(AnonymousClass2107.ncos()), new AnonymousClass2016(), 200);
        } catch (Exception e11) {
            String snoc = AnonymousClass2107.snoc(AnonymousClass2104.cnnc(AnonymousClass2104.cnnc(new StringBuilder(), AnonymousClass2104.oson(nsos(), Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 19, 499)), AnonymousClass2107.onco(e11)));
            String nono = AnonymousClass2103.nono(nsos(), 229, 18, 477);
            AnonymousClass2104.ooon(AnonymousClass2105.cnss());
            AnonymousClass2105.ccoo(0);
        }
    }

    static /* synthetic */ void lambda$showUpdateDialog$3(Dialog dialog) {
        Dialog dialog2 = dialog;
        try {
            if (AnonymousClass2105.ncco(dialog2)) {
                AnonymousClass2104.cscs(dialog2);
            }
            AnonymousClass2104.onos(cnno());
        } catch (Exception e11) {
            String snoc = AnonymousClass2107.snoc(AnonymousClass2104.cnnc(AnonymousClass2104.cnnc(new StringBuilder(), AnonymousClass2103.nono(nsos(), 247, 40, 1660)), AnonymousClass2107.onco(e11)));
            String soco = AnonymousClass2106.soco(nsos(), MBSupportMuteAdType.INTERSTITIAL_VIDEO, 18, 981);
        }
    }

    static /* synthetic */ void lambda$showUpdateDialog$4(String str, Context context, Dialog dialog, View view) {
        View view2 = view;
        Dialog dialog2 = dialog;
        Context context2 = context;
        try {
            AnonymousClass2104.snon(context2, new Intent(AnonymousClass2105.nons(nsos(), Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 26, 780), AnonymousClass2104.cooc(str)));
        } catch (Exception e11) {
            AnonymousClass2103.noco(AnonymousClass2104.ccoc(context2, AnonymousClass2103.nono(nsos(), 331, 25, 490), 0));
            String snoc = AnonymousClass2107.snoc(AnonymousClass2104.cnnc(AnonymousClass2104.cnnc(new StringBuilder(), AnonymousClass2104.oson(nsos(), 356, 29, 2677)), AnonymousClass2107.onco(e11)));
            String oson = AnonymousClass2104.oson(nsos(), 385, 18, 1710);
        }
    }

    static /* synthetic */ void lambda$showUpdateDialog$5(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = dialogInterface;
        try {
            WeakReference cnno = cnno();
            if (cnno != null && AnonymousClass2104.cnso(cnno) == dialogInterface2) {
                AnonymousClass2104.onos(cnno);
                currentDialogRef = null;
            }
            AnonymousClass2105.nsoo(new Handler(AnonymousClass2107.ncos()), new AnonymousClass2089(), 300);
        } catch (Throwable unused) {
        }
    }

    public static native short[] nsos();

    public static native JSONObject nsso();

    public static native WeakReference ocos();

    public static native synchronized void onFetchFinished(boolean z10);

    public static native int oocn(Object obj, int i11);

    public static native GradientDrawable oono();

    public static native int oosc(int i11, float f11);

    public static native void retryLatest();

    public static native synchronized void showFetchedUpdate(Context context, JSONObject jSONObject);

    private static native void showUpdateDialog(Context context, JSONObject jSONObject);

    public static native GradientDrawable sncn();

    public static native void snsn(Object obj, Object obj2);

    public static native int soco();

    public static native String sonn();

    public static native synchronized void update(Context context);

    private static native synchronized void updateLegacy(Context context);
}
