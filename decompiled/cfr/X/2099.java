/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class 2099 {
    private static Application app;
    private static boolean callbacksRegistered;
    private static int featureMask;
    private static long generation;
    private static Handler handler;
    private static int lastActivityId;
    private static WeakReference latest;
    private static int ownerActivityId;
    private static boolean pending;
    private static SharedPreferences prefs;
    private static int retryCount;
    private static Runnable runnable;
    private static final short[] short;

    static {
        short[] sArray;
        GETMODPC.classesInit0(100);
        short[] sArray2 = sArray = new short[305];
        short[] sArray3 = sArray;
        sArray2[0] = 906;
        sArray3[1] = 904;
        sArray2[2] = 899;
        sArray3[3] = 904;
        sArray2[4] = 927;
        sArray3[5] = 908;
        sArray2[6] = 921;
        sArray3[7] = 900;
        sArray2[8] = 898;
        sArray3[9] = 899;
        sArray2[10] = 976;
        sArray3[11] = 2862;
        sArray2[12] = 2850;
        sArray3[13] = 2930;
        sArray2[14] = 2919;
        sArray3[15] = 2924;
        sArray2[16] = 2918;
        sArray3[17] = 2923;
        sArray2[18] = 2924;
        sArray3[19] = 2917;
        sArray2[20] = 2879;
        sArray3[21] = 2229;
        sArray2[22] = 2233;
        sArray3[23] = 2283;
        sArray2[24] = 2300;
        sArray3[25] = 2285;
        sArray2[26] = 2283;
        sArray3[27] = 2272;
        sArray2[28] = 2212;
        sArray3[29] = 1208;
        sArray2[30] = 1204;
        sArray3[31] = 1275;
        sArray2[32] = 1251;
        sArray3[33] = 1274;
        sArray2[34] = 1265;
        sArray3[35] = 1254;
        sArray2[36] = 1193;
        sArray3[37] = 3069;
        sArray2[38] = 3057;
        sArray3[39] = 2999;
        sArray2[40] = 3005;
        sArray3[41] = 2992;
        sArray2[42] = 2998;
        sArray3[43] = 2978;
        sArray2[44] = 3052;
        sArray3[45] = 396;
        sArray2[46] = 398;
        sArray3[47] = 415;
        sArray2[48] = 390;
        sArray3[49] = 388;
        sArray2[50] = 399;
        sArray3[51] = 411;
        sArray2[52] = 392;
        sArray3[53] = 436;
        sArray2[54] = 399;
        sArray3[55] = 386;
        sArray2[56] = 408;
        sArray3[57] = 411;
        sArray2[58] = 394;
        sArray3[59] = 415;
        sArray2[60] = 392;
        sArray3[61] = 387;
        sArray2[62] = 436;
        sArray3[63] = 387;
        sArray2[64] = 398;
        sArray3[65] = 394;
        sArray2[66] = 391;
        sArray3[67] = 415;
        sArray2[68] = 387;
        sArray3[69] = 2165;
        sArray2[70] = 2175;
        sArray3[71] = 2146;
        sArray2[72] = 2079;
        sArray3[73] = 2166;
        sArray2[74] = 2139;
        sArray3[75] = 2113;
        sArray2[76] = 2114;
        sArray3[77] = 2131;
        sArray2[78] = 2118;
        sArray3[79] = 2129;
        sArray2[80] = 2138;
        sArray3[81] = 2135;
        sArray2[82] = 2112;
        sArray3[83] = 2654;
        sArray2[84] = 2674;
        sArray3[85] = 2685;
        sArray2[86] = 2674;
        sArray3[87] = 2676;
        sArray2[88] = 2678;
        sArray3[89] = 2657;
        sArray2[90] = 2611;
        sArray3[91] = 2682;
        sArray2[92] = 2685;
        sArray3[93] = 2682;
        sArray2[94] = 2663;
        sArray3[95] = 2611;
        sArray2[96] = 2677;
        sArray3[97] = 2674;
        sArray2[98] = 2682;
        sArray3[99] = 2687;
        sArray2[100] = 2678;
        sArray3[101] = 2679;
        sArray2[102] = 2020;
        sArray3[103] = 2025;
        sArray2[104] = 2035;
        sArray3[105] = 2032;
        sArray2[106] = 2017;
        sArray3[107] = 2036;
        sArray2[108] = 2019;
        sArray3[109] = 2024;
        sArray2[110] = 2021;
        sArray3[111] = 2034;
        sArray2[112] = 2015;
        sArray3[113] = 2022;
        sArray2[114] = 2017;
        sArray3[115] = 2025;
        sArray2[116] = 2028;
        sArray3[117] = 2037;
        sArray2[118] = 2034;
        sArray3[119] = 2021;
        sArray2[120] = 2035;
        sArray3[121] = 2144;
        sArray2[122] = 2157;
        sArray3[123] = 2167;
        sArray2[124] = 2164;
        sArray3[125] = 2149;
        sArray2[126] = 2160;
        sArray3[127] = 2151;
        sArray2[128] = 2156;
        sArray3[129] = 2145;
        sArray2[130] = 2166;
        sArray3[131] = 2139;
        sArray2[132] = 2146;
        sArray3[133] = 2149;
        sArray2[134] = 2157;
        sArray3[135] = 2152;
        sArray2[136] = 2161;
        sArray3[137] = 2166;
        sArray2[138] = 2145;
        sArray3[139] = 2167;
        sArray2[140] = 681;
        sArray3[141] = 683;
        sArray2[142] = 672;
        sArray3[143] = 689;
        sArray2[144] = 680;
        sArray3[145] = 673;
        sArray2[146] = 667;
        sArray3[147] = 683;
        sArray2[148] = 687;
        sArray3[149] = 667;
        sArray2[150] = 1733;
        sArray3[151] = 1735;
        sArray2[152] = 1740;
        sArray3[153] = 1757;
        sArray2[154] = 1732;
        sArray3[155] = 1741;
        sArray2[156] = 1783;
        sArray3[157] = 1742;
        sArray2[158] = 1737;
        sArray3[159] = 1729;
        sArray2[160] = 1732;
        sArray3[161] = 1783;
        sArray2[162] = 1351;
        sArray3[163] = 1357;
        sArray2[164] = 1360;
        sArray3[165] = 1325;
        sArray2[166] = 1348;
        sArray3[167] = 1385;
        sArray2[168] = 1395;
        sArray3[169] = 1392;
        sArray2[170] = 1377;
        sArray3[171] = 1396;
        sArray2[172] = 1379;
        sArray3[173] = 1384;
        sArray2[174] = 1381;
        sArray3[175] = 1394;
        sArray2[176] = 1144;
        sArray3[177] = 1116;
        sArray2[178] = 1100;
        sArray3[179] = 1116;
        sArray2[180] = 1100;
        sArray3[181] = 1033;
        sArray2[182] = 1116;
        sArray3[183] = 1113;
        sArray2[184] = 1101;
        sArray3[185] = 1096;
        sArray2[186] = 1117;
        sArray3[187] = 1100;
        sArray2[188] = 1101;
        sArray3[189] = 1033;
        sArray2[190] = 1118;
        sArray3[191] = 1088;
        sArray2[192] = 1117;
        sArray3[193] = 1089;
        sArray2[194] = 1033;
        sArray3[195] = 1093;
        sArray2[196] = 1096;
        sArray3[197] = 1117;
        sArray2[198] = 1100;
        sArray3[199] = 1114;
        sArray2[200] = 1117;
        sArray3[201] = 1033;
        sArray2[202] = 1128;
        sArray3[203] = 1098;
        sArray2[204] = 1117;
        sArray3[205] = 1088;
        sArray2[206] = 1119;
        sArray3[207] = 1088;
        sArray2[208] = 1117;
        sArray3[209] = 1104;
        sArray2[210] = 1981;
        sArray3[211] = 1975;
        sArray2[212] = 1962;
        sArray3[213] = 2007;
        sArray2[214] = 1982;
        sArray3[215] = 1939;
        sArray2[216] = 1929;
        sArray3[217] = 1930;
        sArray2[218] = 1947;
        sArray3[219] = 1934;
        sArray2[220] = 1945;
        sArray3[221] = 1938;
        sArray2[222] = 1951;
        sArray3[223] = 1928;
        sArray2[224] = 2887;
        sArray3[225] = 2915;
        sArray2[226] = 2931;
        sArray3[227] = 2915;
        sArray2[228] = 2931;
        sArray3[229] = 2930;
        sArray2[230] = 2870;
        sArray3[231] = 2930;
        sArray2[232] = 2943;
        sArray3[233] = 2917;
        sArray2[234] = 2918;
        sArray3[235] = 2935;
        sArray2[236] = 2914;
        sArray3[237] = 2933;
        sArray2[238] = 2942;
        sArray3[239] = 2870;
        sArray2[240] = 2933;
        sArray3[241] = 2937;
        sArray2[242] = 2939;
        sArray3[243] = 2918;
        sArray2[244] = 2938;
        sArray3[245] = 2931;
        sArray2[246] = 2914;
        sArray3[247] = 2931;
        sArray2[248] = 2930;
        sArray3[249] = 916;
        sArray2[250] = 926;
        sArray3[251] = 899;
        sArray2[252] = 1022;
        sArray3[253] = 919;
        sArray2[254] = 954;
        sArray3[255] = 928;
        sArray2[256] = 931;
        sArray3[257] = 946;
        sArray2[258] = 935;
        sArray3[259] = 944;
        sArray2[260] = 955;
        sArray3[261] = 950;
        sArray2[262] = 929;
        sArray3[263] = 390;
        sArray2[264] = 418;
        sArray3[265] = 434;
        sArray2[266] = 418;
        sArray3[267] = 434;
        sArray2[268] = 435;
        sArray3[269] = 503;
        sArray2[270] = 435;
        sArray3[271] = 446;
        sArray2[272] = 420;
        sArray3[273] = 423;
        sArray2[274] = 438;
        sArray3[275] = 419;
        sArray2[276] = 436;
        sArray3[277] = 447;
        sArray2[278] = 503;
        sArray3[279] = 433;
        sArray2[280] = 438;
        sArray3[281] = 446;
        sArray2[282] = 443;
        sArray3[283] = 434;
        sArray2[284] = 435;
        sArray3[285] = 2282;
        sArray2[286] = 2272;
        sArray3[287] = 2301;
        sArray2[288] = 2189;
        sArray3[289] = 2281;
        sArray2[290] = 2244;
        sArray3[291] = 2252;
        sArray2[292] = 2250;
        sArray3[293] = 2243;
        sArray2[294] = 2242;
        sArray3[295] = 2270;
        sArray2[296] = 2265;
        sArray3[297] = 2244;
        sArray2[298] = 2254;
        sArray3[299] = 2270;
        sArray2[300] = 2401;
        sArray3[301] = 2382;
        sArray2[302] = 2381;
        sArray3[303] = 2385;
        sArray3[304] = 2375;
        short = sArray;
        featureMask = 254;
    }

    public static native void cocc(Object var0);

    public static native Handler cocs();

    public static native int csss();

    public static native String getDiagnostics();

    public static native int getOwnerActivityId();

    private static synchronized native void init(Activity var0);

    public static native void invalidateAll();

    public static native boolean isFeatureEnabled(int var0);

    public static native long nocc();

    public static native WeakReference noon();

    public static native boolean nsso();

    public static native int ocss();

    public static native void ooco();

    public static native int oscn();

    public static native boolean osno();

    private static native void recordDispatcherFailure();

    public static native void recordModule(int var0, boolean var1);

    public static native void releaseOwner();

    public static synchronized native void request(Activity var0);

    public static synchronized native void runQueued();

    public static native void setFeatureEnabled(int var0, boolean var1);

    public static native void showDebugDashboard(Activity var0);

    public static native Runnable snnc();

    public static native int socn();

    public static native short[] sons();

    public static native SharedPreferences sooo();

    public static synchronized native void updateActivity(Activity var0);
}

