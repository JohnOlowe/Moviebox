/*
 * Decompiled with CFR 0.152.
 */
package X;

import X.2103;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.GradientDrawable;
import com.GETMODPC;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class 2013
implements DialogInterface.OnClickListener,
Runnable {
    private static volatile int blockedActivityId;
    private static final byte[] expectedSignature;
    private static final short[] short;
    private static volatile int state;
    private static volatile int warningActivityId;
    private static volatile int warningState;
    private final Activity activity;

    static {
        Object object;
        GETMODPC.classesInit0(102);
        short[] sArray = object = new short[366];
        short[] sArray2 = object;
        sArray[0] = 1382;
        sArray2[1] = 1329;
        sArray[2] = 1383;
        sArray2[3] = 1382;
        sArray[4] = 1381;
        sArray2[5] = 1329;
        sArray[6] = 1384;
        sArray2[7] = 1333;
        sArray[8] = 1380;
        sArray2[9] = 1381;
        sArray[10] = 1332;
        sArray2[11] = 1329;
        sArray[12] = 1330;
        sArray2[13] = 1382;
        sArray[14] = 1330;
        sArray2[15] = 1380;
        sArray[16] = 1384;
        sArray2[17] = 1329;
        sArray[18] = 1329;
        sArray2[19] = 1381;
        sArray[20] = 1330;
        sArray2[21] = 1334;
        sArray[22] = 1331;
        sArray2[23] = 1380;
        sArray[24] = 1333;
        sArray2[25] = 1384;
        sArray[26] = 1333;
        sArray2[27] = 1383;
        sArray[28] = 1376;
        sArray2[29] = 1382;
        sArray[30] = 1381;
        sArray2[31] = 1385;
        sArray[32] = 1330;
        sArray2[33] = 1379;
        sArray[34] = 1380;
        sArray2[35] = 1383;
        sArray[36] = 1383;
        sArray2[37] = 1384;
        sArray[38] = 1377;
        sArray2[39] = 1332;
        sArray[40] = 1333;
        sArray2[41] = 1382;
        sArray[42] = 1380;
        sArray2[43] = 1331;
        sArray[44] = 1379;
        sArray2[45] = 1334;
        sArray[46] = 1334;
        sArray2[47] = 1381;
        sArray[48] = 1379;
        sArray2[49] = 1376;
        sArray[50] = 1334;
        sArray2[51] = 1378;
        sArray[52] = 1383;
        sArray2[53] = 1332;
        sArray[54] = 1331;
        sArray2[55] = 1380;
        sArray[56] = 1379;
        sArray2[57] = 1334;
        sArray[58] = 1377;
        sArray2[59] = 1330;
        sArray[60] = 1333;
        sArray2[61] = 1385;
        sArray[62] = 1329;
        sArray2[63] = 1380;
        sArray[64] = 2425;
        sArray2[65] = -11954;
        sArray[66] = -10350;
        sArray2[67] = -2180;
        sArray[68] = 2387;
        sArray2[69] = 2336;
        sArray[70] = 2358;
        sArray2[71] = 2352;
        sArray[72] = 2342;
        sArray2[73] = 2337;
        sArray[74] = 2362;
        sArray2[75] = 2343;
        sArray[76] = 2346;
        sArray2[77] = 2387;
        sArray[78] = 2340;
        sArray2[79] = 2354;
        sArray[80] = 2337;
        sArray2[81] = 2365;
        sArray[82] = 2362;
        sArray2[83] = 2365;
        sArray[84] = 2356;
        sArray2[85] = 2387;
        sArray[86] = -11954;
        sArray2[87] = -10350;
        sArray[88] = -2180;
        sArray2[89] = 987;
        sArray[90] = 1020;
        sArray2[91] = 1014;
        sArray[92] = 1016;
        sArray2[93] = 957;
        sArray[94] = 974;
        sArray2[95] = 1010;
        sArray[96] = 1019;
        sArray2[97] = 1001;
        sArray[98] = 1002;
        sArray2[99] = 1020;
        sArray[100] = 1007;
        sArray2[101] = 1016;
        sArray[102] = 957;
        sArray2[103] = 985;
        sArray[104] = 1016;
        sArray2[105] = 1001;
        sArray[106] = 1016;
        sArray2[107] = 1022;
        sArray[108] = 1001;
        sArray2[109] = 1016;
        sArray[110] = 1017;
        sArray2[111] = 919;
        sArray[112] = 919;
        sArray2[113] = 969;
        sArray[114] = 1013;
        sArray2[115] = 1016;
        sArray[116] = 957;
        sArray2[117] = 1022;
        sArray[118] = 1000;
        sArray2[119] = 1007;
        sArray[120] = 1007;
        sArray2[121] = 1016;
        sArray[122] = 1011;
        sArray2[123] = 1001;
        sArray[124] = 957;
        sArray2[125] = 1003;
        sArray[126] = 1016;
        sArray2[127] = 1007;
        sArray[128] = 1006;
        sArray2[129] = 1012;
        sArray[130] = 1010;
        sArray2[131] = 1011;
        sArray[132] = 957;
        sArray2[133] = 1010;
        sArray[134] = 1019;
        sArray2[135] = 957;
        sArray[136] = 1001;
        sArray2[137] = 1013;
        sArray[138] = 1016;
        sArray2[139] = 957;
        sArray[140] = 1020;
        sArray2[141] = 1005;
        sArray[142] = 1005;
        sArray2[143] = 957;
        sArray[144] = 1012;
        sArray2[145] = 1006;
        sArray[146] = 957;
        sArray2[147] = 1011;
        sArray[148] = 1010;
        sArray2[149] = 1001;
        sArray[150] = 957;
        sArray2[151] = 1006;
        sArray[152] = 1016;
        sArray2[153] = 1022;
        sArray[154] = 1000;
        sArray2[155] = 1007;
        sArray[156] = 1016;
        sArray2[157] = 947;
        sArray[158] = 957;
        sArray2[159] = 985;
        sArray[160] = 1010;
        sArray2[161] = 1002;
        sArray[162] = 1011;
        sArray2[163] = 1009;
        sArray[164] = 1010;
        sArray2[165] = 1020;
        sArray[166] = 1017;
        sArray2[167] = 957;
        sArray[168] = 1001;
        sArray2[169] = 1013;
        sArray[170] = 1016;
        sArray2[171] = 957;
        sArray[172] = 1009;
        sArray2[173] = 1020;
        sArray[174] = 1001;
        sArray2[175] = 1016;
        sArray[176] = 1006;
        sArray2[177] = 1001;
        sArray[178] = 957;
        sArray2[179] = 1003;
        sArray[180] = 1016;
        sArray2[181] = 1007;
        sArray[182] = 1006;
        sArray2[183] = 1012;
        sArray[184] = 1010;
        sArray2[185] = 1011;
        sArray[186] = 957;
        sArray2[187] = 1019;
        sArray[188] = 1007;
        sArray2[189] = 1010;
        sArray[190] = 1008;
        sArray2[191] = 957;
        sArray[192] = 1010;
        sArray2[193] = 1000;
        sArray[194] = 1007;
        sArray2[195] = 957;
        sArray[196] = 1010;
        sArray2[197] = 1019;
        sArray[198] = 1019;
        sArray2[199] = 1012;
        sArray[200] = 1022;
        sArray2[201] = 1012;
        sArray[202] = 1020;
        sArray2[203] = 1009;
        sArray[204] = 957;
        sArray2[205] = 1002;
        sArray[206] = 1016;
        sArray2[207] = 1023;
        sArray[208] = 1006;
        sArray2[209] = 1012;
        sArray[210] = 1001;
        sArray2[211] = 1016;
        sArray[212] = 947;
        sArray2[213] = 919;
        sArray[214] = 2981;
        sArray2[215] = 2958;
        sArray[216] = 2966;
        sArray2[217] = 2959;
        sArray[218] = 2957;
        sArray2[219] = 2958;
        sArray[220] = 2944;
        sArray2[221] = 2949;
        sArray[222] = 3009;
        sArray2[223] = 2951;
        sArray[224] = 2963;
        sArray2[225] = 2958;
        sArray[226] = 2956;
        sArray2[227] = 3009;
        sArray[228] = 2998;
        sArray2[229] = 2948;
        sArray[230] = 2947;
        sArray2[231] = 2962;
        sArray[232] = 2952;
        sArray2[233] = 2965;
        sArray[234] = 2948;
        sArray2[235] = 678;
        sArray[236] = 700;
        sArray2[237] = 690;
        sArray[238] = 699;
        sArray2[239] = 700;
        sArray[240] = 699;
        sArray2[241] = 690;
        sArray[242] = 668;
        sArray2[243] = 699;
        sArray[244] = 691;
        sArray2[245] = 698;
        sArray[246] = 2941;
        sArray2[247] = 2932;
        sArray[248] = 2918;
        sArray2[249] = 2904;
        sArray[250] = 2912;
        sArray2[251] = 2937;
        sArray[252] = 2913;
        sArray2[253] = 2940;
        sArray[254] = 2917;
        sArray2[255] = 2937;
        sArray[256] = 2928;
        sArray2[257] = 2886;
        sArray[258] = 2940;
        sArray2[259] = 2930;
        sArray[260] = 2939;
        sArray2[261] = 2928;
        sArray[262] = 2919;
        sArray2[263] = 2918;
        sArray[264] = 1649;
        sArray2[265] = 1651;
        sArray[266] = 1634;
        sArray2[267] = 1623;
        sArray[268] = 1638;
        sArray2[269] = 1661;
        sArray[270] = 1621;
        sArray2[271] = 1657;
        sArray[272] = 1656;
        sArray2[273] = 1634;
        sArray[274] = 1651;
        sArray2[275] = 1656;
        sArray[276] = 1634;
        sArray2[277] = 1637;
        sArray[278] = 1605;
        sArray2[279] = 1663;
        sArray[280] = 1649;
        sArray2[281] = 1656;
        sArray[282] = 1651;
        sArray2[283] = 1636;
        sArray[284] = 1637;
        sArray2[285] = 1134;
        sArray[286] = 1132;
        sArray2[287] = 1149;
        sArray[288] = 1114;
        sArray2[289] = 1120;
        sArray[290] = 1134;
        sArray2[291] = 1127;
        sArray[292] = 1120;
        sArray2[293] = 1127;
        sArray[294] = 1134;
        sArray2[295] = 1098;
        sArray[296] = 1132;
        sArray2[297] = 1147;
        sArray[298] = 1149;
        sArray2[299] = 1120;
        sArray[300] = 1135;
        sArray2[301] = 1120;
        sArray[302] = 1130;
        sArray2[303] = 1128;
        sArray[304] = 1149;
        sArray2[305] = 1132;
        sArray[306] = 1089;
        sArray2[307] = 1120;
        sArray[308] = 1146;
        sArray2[309] = 1149;
        sArray[310] = 1126;
        sArray2[311] = 1147;
        sArray[312] = 1136;
        sArray2[313] = 286;
        sArray[314] = 261;
        sArray2[315] = 268;
        sArray[316] = 352;
        sArray2[317] = 383;
        sArray[318] = 376;
        sArray2[319] = 379;
        sArray[320] = 560;
        sArray2[321] = 575;
        sArray[322] = 565;
        sArray2[323] = 547;
        sArray[324] = 574;
        sArray2[325] = 568;
        sArray[326] = 565;
        sArray2[327] = 639;
        sArray[328] = 568;
        sArray2[329] = 575;
        sArray[330] = 549;
        sArray2[331] = 564;
        sArray[332] = 575;
        sArray2[333] = 549;
        sArray[334] = 639;
        sArray2[335] = 560;
        sArray[336] = 562;
        sArray2[337] = 549;
        sArray[338] = 568;
        sArray2[339] = 574;
        sArray[340] = 575;
        sArray2[341] = 639;
        sArray[342] = 519;
        sArray2[343] = 536;
        sArray[344] = 532;
        sArray2[345] = 518;
        sArray[346] = 1656;
        sArray2[347] = 1636;
        sArray[348] = 1636;
        sArray2[349] = 1632;
        sArray[350] = 1635;
        sArray2[351] = 1578;
        sArray[352] = 1599;
        sArray2[353] = 1599;
        sArray[354] = 1655;
        sArray2[355] = 1653;
        sArray[356] = 1636;
        sArray2[357] = 1661;
        sArray[358] = 1663;
        sArray2[359] = 1652;
        sArray[360] = 1632;
        sArray2[361] = 1651;
        sArray[362] = 1598;
        sArray2[363] = 1651;
        sArray[364] = 1663;
        sArray2[365] = 1661;
        short = object;
        String string2 = 2103.nono(2013.csss(), 0, 64, 1360);
        object = string2;
        expectedSignature = 2013.noco(string2);
    }

    private 2013(Activity activity) {
        this.activity = activity;
    }

    public static synchronized native void check(Context var0);

    public static native boolean coco(Object var0);

    private static native GradientDrawable createPanelBackground();

    private static native GradientDrawable createPrimaryButton();

    private static native GradientDrawable createSecondaryButton();

    public static native void cssc(Object var0);

    public static native short[] csss();

    private static synchronized native void deliverScheduledWarning(Context var0);

    private static native byte[] hexToBytes(String var0);

    public static native int nnoo();

    public static native byte[] noco(Object var0);

    public static native int nosc();

    public static native int nsns();

    public static native Activity onco(Object var0);

    public static native int onno();

    public static native int onoo(Object var0, Object var1);

    public static native void oooc(Object var0);

    public static native void osoc(Object var0);

    public static native void ossn(Object var0);

    private static synchronized native void prepareBlockedWindow(Context var0);

    private static synchronized native void requestWarningOnce(Context var0);

    public static native GradientDrawable sccn();

    private static native void scheduleWarning(Context var0);

    private static native boolean showWarning(Context var0);

    public static native boolean signature(Context var0);

    public static native void snos(Object var0);

    public static native int snsn(Object var0, Object var1);

    public static native GradientDrawable sooo();

    public static native int ssco(Object var0, boolean var1);

    public static native byte[] sscs();

    private static native void styleDialog(AlertDialog var0);

    private static native int verifyLegacy(PackageManager var0, String var1);

    private static native int verifyModern(PackageManager var0, String var1);

    private static native int verifySignatures(Signature[] var0, boolean var1);

    public native void onClick(DialogInterface var1, int var2);

    public native void run();
}

