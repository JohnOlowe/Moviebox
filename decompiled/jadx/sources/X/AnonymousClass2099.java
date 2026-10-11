package X;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import com.GETMODPC;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;

/* renamed from: X.2099  reason: invalid class name */
public final class AnonymousClass2099 {
    private static Application app;
    private static boolean callbacksRegistered;
    private static int featureMask = 254;
    private static long generation;
    private static Handler handler;
    private static int lastActivityId;
    private static WeakReference latest;
    private static int ownerActivityId;
    private static boolean pending;
    private static SharedPreferences prefs;
    private static int retryCount;
    private static Runnable runnable;

    /* renamed from: short  reason: not valid java name */
    private static final short[] f49short;

    static {
        GETMODPC.classesInit0(100);
        short[] sArr = new short[Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE];
        // fill-array-data instruction
        sArr[0] = 906;
        sArr[1] = 904;
        sArr[2] = 899;
        sArr[3] = 904;
        sArr[4] = 927;
        sArr[5] = 908;
        sArr[6] = 921;
        sArr[7] = 900;
        sArr[8] = 898;
        sArr[9] = 899;
        sArr[10] = 976;
        sArr[11] = 2862;
        sArr[12] = 2850;
        sArr[13] = 2930;
        sArr[14] = 2919;
        sArr[15] = 2924;
        sArr[16] = 2918;
        sArr[17] = 2923;
        sArr[18] = 2924;
        sArr[19] = 2917;
        sArr[20] = 2879;
        sArr[21] = 2229;
        sArr[22] = 2233;
        sArr[23] = 2283;
        sArr[24] = 2300;
        sArr[25] = 2285;
        sArr[26] = 2283;
        sArr[27] = 2272;
        sArr[28] = 2212;
        sArr[29] = 1208;
        sArr[30] = 1204;
        sArr[31] = 1275;
        sArr[32] = 1251;
        sArr[33] = 1274;
        sArr[34] = 1265;
        sArr[35] = 1254;
        sArr[36] = 1193;
        sArr[37] = 3069;
        sArr[38] = 3057;
        sArr[39] = 2999;
        sArr[40] = 3005;
        sArr[41] = 2992;
        sArr[42] = 2998;
        sArr[43] = 2978;
        sArr[44] = 3052;
        sArr[45] = 396;
        sArr[46] = 398;
        sArr[47] = 415;
        sArr[48] = 390;
        sArr[49] = 388;
        sArr[50] = 399;
        sArr[51] = 411;
        sArr[52] = 392;
        sArr[53] = 436;
        sArr[54] = 399;
        sArr[55] = 386;
        sArr[56] = 408;
        sArr[57] = 411;
        sArr[58] = 394;
        sArr[59] = 415;
        sArr[60] = 392;
        sArr[61] = 387;
        sArr[62] = 436;
        sArr[63] = 387;
        sArr[64] = 398;
        sArr[65] = 394;
        sArr[66] = 391;
        sArr[67] = 415;
        sArr[68] = 387;
        sArr[69] = 2165;
        sArr[70] = 2175;
        sArr[71] = 2146;
        sArr[72] = 2079;
        sArr[73] = 2166;
        sArr[74] = 2139;
        sArr[75] = 2113;
        sArr[76] = 2114;
        sArr[77] = 2131;
        sArr[78] = 2118;
        sArr[79] = 2129;
        sArr[80] = 2138;
        sArr[81] = 2135;
        sArr[82] = 2112;
        sArr[83] = 2654;
        sArr[84] = 2674;
        sArr[85] = 2685;
        sArr[86] = 2674;
        sArr[87] = 2676;
        sArr[88] = 2678;
        sArr[89] = 2657;
        sArr[90] = 2611;
        sArr[91] = 2682;
        sArr[92] = 2685;
        sArr[93] = 2682;
        sArr[94] = 2663;
        sArr[95] = 2611;
        sArr[96] = 2677;
        sArr[97] = 2674;
        sArr[98] = 2682;
        sArr[99] = 2687;
        sArr[100] = 2678;
        sArr[101] = 2679;
        sArr[102] = 2020;
        sArr[103] = 2025;
        sArr[104] = 2035;
        sArr[105] = 2032;
        sArr[106] = 2017;
        sArr[107] = 2036;
        sArr[108] = 2019;
        sArr[109] = 2024;
        sArr[110] = 2021;
        sArr[111] = 2034;
        sArr[112] = 2015;
        sArr[113] = 2022;
        sArr[114] = 2017;
        sArr[115] = 2025;
        sArr[116] = 2028;
        sArr[117] = 2037;
        sArr[118] = 2034;
        sArr[119] = 2021;
        sArr[120] = 2035;
        sArr[121] = 2144;
        sArr[122] = 2157;
        sArr[123] = 2167;
        sArr[124] = 2164;
        sArr[125] = 2149;
        sArr[126] = 2160;
        sArr[127] = 2151;
        sArr[128] = 2156;
        sArr[129] = 2145;
        sArr[130] = 2166;
        sArr[131] = 2139;
        sArr[132] = 2146;
        sArr[133] = 2149;
        sArr[134] = 2157;
        sArr[135] = 2152;
        sArr[136] = 2161;
        sArr[137] = 2166;
        sArr[138] = 2145;
        sArr[139] = 2167;
        sArr[140] = 681;
        sArr[141] = 683;
        sArr[142] = 672;
        sArr[143] = 689;
        sArr[144] = 680;
        sArr[145] = 673;
        sArr[146] = 667;
        sArr[147] = 683;
        sArr[148] = 687;
        sArr[149] = 667;
        sArr[150] = 1733;
        sArr[151] = 1735;
        sArr[152] = 1740;
        sArr[153] = 1757;
        sArr[154] = 1732;
        sArr[155] = 1741;
        sArr[156] = 1783;
        sArr[157] = 1742;
        sArr[158] = 1737;
        sArr[159] = 1729;
        sArr[160] = 1732;
        sArr[161] = 1783;
        sArr[162] = 1351;
        sArr[163] = 1357;
        sArr[164] = 1360;
        sArr[165] = 1325;
        sArr[166] = 1348;
        sArr[167] = 1385;
        sArr[168] = 1395;
        sArr[169] = 1392;
        sArr[170] = 1377;
        sArr[171] = 1396;
        sArr[172] = 1379;
        sArr[173] = 1384;
        sArr[174] = 1381;
        sArr[175] = 1394;
        sArr[176] = 1144;
        sArr[177] = 1116;
        sArr[178] = 1100;
        sArr[179] = 1116;
        sArr[180] = 1100;
        sArr[181] = 1033;
        sArr[182] = 1116;
        sArr[183] = 1113;
        sArr[184] = 1101;
        sArr[185] = 1096;
        sArr[186] = 1117;
        sArr[187] = 1100;
        sArr[188] = 1101;
        sArr[189] = 1033;
        sArr[190] = 1118;
        sArr[191] = 1088;
        sArr[192] = 1117;
        sArr[193] = 1089;
        sArr[194] = 1033;
        sArr[195] = 1093;
        sArr[196] = 1096;
        sArr[197] = 1117;
        sArr[198] = 1100;
        sArr[199] = 1114;
        sArr[200] = 1117;
        sArr[201] = 1033;
        sArr[202] = 1128;
        sArr[203] = 1098;
        sArr[204] = 1117;
        sArr[205] = 1088;
        sArr[206] = 1119;
        sArr[207] = 1088;
        sArr[208] = 1117;
        sArr[209] = 1104;
        sArr[210] = 1981;
        sArr[211] = 1975;
        sArr[212] = 1962;
        sArr[213] = 2007;
        sArr[214] = 1982;
        sArr[215] = 1939;
        sArr[216] = 1929;
        sArr[217] = 1930;
        sArr[218] = 1947;
        sArr[219] = 1934;
        sArr[220] = 1945;
        sArr[221] = 1938;
        sArr[222] = 1951;
        sArr[223] = 1928;
        sArr[224] = 2887;
        sArr[225] = 2915;
        sArr[226] = 2931;
        sArr[227] = 2915;
        sArr[228] = 2931;
        sArr[229] = 2930;
        sArr[230] = 2870;
        sArr[231] = 2930;
        sArr[232] = 2943;
        sArr[233] = 2917;
        sArr[234] = 2918;
        sArr[235] = 2935;
        sArr[236] = 2914;
        sArr[237] = 2933;
        sArr[238] = 2942;
        sArr[239] = 2870;
        sArr[240] = 2933;
        sArr[241] = 2937;
        sArr[242] = 2939;
        sArr[243] = 2918;
        sArr[244] = 2938;
        sArr[245] = 2931;
        sArr[246] = 2914;
        sArr[247] = 2931;
        sArr[248] = 2930;
        sArr[249] = 916;
        sArr[250] = 926;
        sArr[251] = 899;
        sArr[252] = 1022;
        sArr[253] = 919;
        sArr[254] = 954;
        sArr[255] = 928;
        sArr[256] = 931;
        sArr[257] = 946;
        sArr[258] = 935;
        sArr[259] = 944;
        sArr[260] = 955;
        sArr[261] = 950;
        sArr[262] = 929;
        sArr[263] = 390;
        sArr[264] = 418;
        sArr[265] = 434;
        sArr[266] = 418;
        sArr[267] = 434;
        sArr[268] = 435;
        sArr[269] = 503;
        sArr[270] = 435;
        sArr[271] = 446;
        sArr[272] = 420;
        sArr[273] = 423;
        sArr[274] = 438;
        sArr[275] = 419;
        sArr[276] = 436;
        sArr[277] = 447;
        sArr[278] = 503;
        sArr[279] = 433;
        sArr[280] = 438;
        sArr[281] = 446;
        sArr[282] = 443;
        sArr[283] = 434;
        sArr[284] = 435;
        sArr[285] = 2282;
        sArr[286] = 2272;
        sArr[287] = 2301;
        sArr[288] = 2189;
        sArr[289] = 2281;
        sArr[290] = 2244;
        sArr[291] = 2252;
        sArr[292] = 2250;
        sArr[293] = 2243;
        sArr[294] = 2242;
        sArr[295] = 2270;
        sArr[296] = 2265;
        sArr[297] = 2244;
        sArr[298] = 2254;
        sArr[299] = 2270;
        sArr[300] = 2401;
        sArr[301] = 2382;
        sArr[302] = 2381;
        sArr[303] = 2385;
        sArr[304] = 2375;
        f49short = sArr;
    }

    public AnonymousClass2099() {
    }

    public static native void cocc(Object obj);

    public static native Handler cocs();

    public static native int csss();

    public static native String getDiagnostics();

    public static native int getOwnerActivityId();

    private static native synchronized void init(Activity activity);

    public static native void invalidateAll();

    public static native boolean isFeatureEnabled(int i11);

    public static native long nocc();

    public static native WeakReference noon();

    public static native boolean nsso();

    public static native int ocss();

    public static native void ooco();

    public static native int oscn();

    public static native boolean osno();

    private static native void recordDispatcherFailure();

    public static native void recordModule(int i11, boolean z10);

    public static native void releaseOwner();

    public static native synchronized void request(Activity activity);

    public static native synchronized void runQueued();

    public static native void setFeatureEnabled(int i11, boolean z10);

    public static native void showDebugDashboard(Activity activity);

    public static native Runnable snnc();

    public static native int socn();

    public static native short[] sons();

    public static native SharedPreferences sooo();

    public static native synchronized void updateActivity(Activity activity);
}
