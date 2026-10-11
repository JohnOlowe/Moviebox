/*
 * Decompiled with CFR 0.152.
 */
package X;

import X.2107;
import android.content.Context;
import com.GETMODPC;
import java.lang.ref.WeakReference;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class 2023
implements Runnable {
    private static final short[] short;
    private final WeakReference contextRef;
    private volatile int phase;
    private String result;
    private String url;

    static {
        short[] sArray;
        GETMODPC.classesInit0(55);
        short[] sArray2 = sArray = new short[239];
        short[] sArray3 = sArray;
        sArray2[0] = 550;
        sArray3[1] = 551;
        sArray2[2] = 613;
        sArray3[3] = 571;
        sArray2[4] = 572;
        sArray3[5] = 551;
        sArray2[6] = 570;
        sArray3[7] = 557;
        sArray2[8] = 612;
        sArray3[9] = 616;
        sArray2[10] = 550;
        sArray3[11] = 551;
        sArray2[12] = 613;
        sArray3[13] = 555;
        sArray2[14] = 553;
        sArray3[15] = 555;
        sArray2[16] = 544;
        sArray3[17] = 557;
        sArray2[18] = 612;
        sArray3[19] = 616;
        sArray2[20] = 549;
        sArray3[21] = 573;
        sArray2[22] = 571;
        sArray3[23] = 572;
        sArray2[24] = 613;
        sArray3[25] = 570;
        sArray2[26] = 557;
        sArray3[27] = 574;
        sArray2[28] = 553;
        sArray3[29] = 548;
        sArray2[30] = 545;
        sArray3[31] = 556;
        sArray2[32] = 553;
        sArray3[33] = 572;
        sArray2[34] = 557;
        sArray3[35] = 612;
        sArray2[36] = 616;
        sArray3[37] = 549;
        sArray2[38] = 553;
        sArray3[39] = 560;
        sArray2[40] = 613;
        sArray3[41] = 553;
        sArray2[42] = 559;
        sArray3[43] = 557;
        sArray2[44] = 629;
        sArray3[45] = 632;
        sArray2[46] = 1655;
        sArray3[47] = 1559;
        sArray2[48] = 1583;
        sArray3[49] = 1581;
        sArray2[50] = 1596;
        sArray3[51] = 1573;
        sArray2[52] = 1575;
        sArray3[53] = 1580;
        sArray2[54] = 1592;
        sArray3[55] = 1579;
        sArray2[56] = 1559;
        sArray3[57] = 1596;
        sArray2[58] = 1595;
        sArray3[59] = 1653;
        sArray2[60] = 1664;
        sArray3[61] = 1666;
        sArray2[62] = 1683;
        sArray3[63] = 2260;
        sArray2[64] = 2294;
        sArray3[65] = 2292;
        sArray2[66] = 2303;
        sArray3[67] = 2290;
        sArray2[68] = 2234;
        sArray3[69] = 2260;
        sArray2[70] = 2296;
        sArray3[71] = 2297;
        sArray2[72] = 2275;
        sArray3[73] = 2277;
        sArray2[74] = 2296;
        sArray3[75] = 2299;
        sArray2[76] = 920;
        sArray3[77] = 954;
        sArray2[78] = 937;
        sArray3[79] = 943;
        sArray2[80] = 933;
        sArray3[81] = 937;
        sArray2[82] = 513;
        sArray3[83] = 512;
        sArray2[84] = 578;
        sArray3[85] = 524;
        sArray2[86] = 526;
        sArray3[87] = 524;
        sArray2[88] = 519;
        sArray3[89] = 522;
        sArray2[90] = 990;
        sArray3[91] = 995;
        sArray2[92] = 1003;
        sArray3[93] = 1010;
        sArray2[94] = 1001;
        sArray3[95] = 1022;
        sArray2[96] = 1000;
        sArray3[97] = 566;
        sArray2[98] = 2982;
        sArray3[99] = 2961;
        sArray2[100] = 2961;
        sArray3[101] = 2956;
        sArray2[102] = 2961;
        sArray3[103] = 3011;
        sArray2[104] = 2949;
        sArray3[105] = 2950;
        sArray2[106] = 2967;
        sArray3[107] = 2944;
        sArray2[108] = 2955;
        sArray3[109] = 2954;
        sArray2[110] = 2957;
        sArray3[111] = 2948;
        sArray2[112] = 3011;
        sArray3[113] = 2966;
        sArray2[114] = 2963;
        sArray3[115] = 2951;
        sArray2[116] = 2946;
        sArray3[117] = 2967;
        sArray2[118] = 2950;
        sArray3[119] = 3011;
        sArray2[120] = 2951;
        sArray3[121] = 2946;
        sArray2[122] = 2967;
        sArray3[123] = 2946;
        sArray2[124] = 3033;
        sArray3[125] = 3011;
        sArray2[126] = 1615;
        sArray3[127] = 1657;
        sArray2[128] = 1663;
        sArray3[129] = 1656;
        sArray2[130] = 1635;
        sArray3[131] = 1633;
        sArray2[132] = 1625;
        sArray3[133] = 1660;
        sArray2[134] = 1640;
        sArray3[135] = 1645;
        sArray2[136] = 1656;
        sArray3[137] = 1641;
        sArray2[138] = 1608;
        sArray3[139] = 1637;
        sArray2[140] = 1645;
        sArray3[141] = 1632;
        sArray2[142] = 1635;
        sArray3[143] = 1643;
        sArray2[144] = 1508;
        sArray3[145] = 1513;
        sArray2[146] = 1532;
        sArray3[147] = 1517;
        sArray2[148] = 1531;
        sArray3[149] = 1532;
        sArray2[150] = 1502;
        sArray3[151] = 1517;
        sArray2[152] = 1530;
        sArray3[153] = 1531;
        sArray2[154] = 1505;
        sArray3[155] = 1511;
        sArray2[156] = 1510;
        sArray3[157] = 1483;
        sArray2[158] = 1511;
        sArray3[159] = 1516;
        sArray2[160] = 1517;
        sArray3[161] = 2468;
        sArray2[162] = 2473;
        sArray3[163] = 2492;
        sArray2[164] = 2477;
        sArray3[165] = 2491;
        sArray2[166] = 2492;
        sArray3[167] = 2462;
        sArray2[168] = 2477;
        sArray3[169] = 2490;
        sArray2[170] = 2491;
        sArray3[171] = 2465;
        sArray2[172] = 2471;
        sArray3[173] = 2470;
        sArray2[174] = 2438;
        sArray3[175] = 2473;
        sArray2[176] = 2469;
        sArray3[177] = 2477;
        sArray2[178] = 609;
        sArray3[179] = 598;
        sArray2[180] = 598;
        sArray3[181] = 587;
        sArray2[182] = 598;
        sArray3[183] = 516;
        sArray2[184] = 596;
        sArray3[185] = 581;
        sArray2[186] = 598;
        sArray3[187] = 599;
        sArray2[188] = 589;
        sArray3[189] = 586;
        sArray2[190] = 579;
        sArray3[191] = 516;
        sArray2[192] = 593;
        sArray3[193] = 596;
        sArray2[194] = 576;
        sArray3[195] = 581;
        sArray2[196] = 592;
        sArray3[197] = 577;
        sArray2[198] = 516;
        sArray3[199] = 622;
        sArray2[200] = 631;
        sArray3[201] = 619;
        sArray2[202] = 618;
        sArray3[203] = 542;
        sArray2[204] = 516;
        sArray3[205] = 2549;
        sArray2[206] = 2499;
        sArray3[207] = 2501;
        sArray2[208] = 2498;
        sArray3[209] = 2521;
        sArray2[210] = 2523;
        sArray3[211] = 2531;
        sArray2[212] = 2502;
        sArray3[213] = 2514;
        sArray2[214] = 2519;
        sArray3[215] = 2498;
        sArray2[216] = 2515;
        sArray3[217] = 2546;
        sArray2[218] = 2527;
        sArray3[219] = 2519;
        sArray2[220] = 2522;
        sArray3[221] = 2521;
        sArray2[222] = 2513;
        sArray3[223] = 1158;
        sArray2[224] = 1164;
        sArray3[225] = 1169;
        sArray2[226] = 1260;
        sArray3[227] = 1172;
        sArray2[228] = 1201;
        sArray3[229] = 1189;
        sArray2[230] = 1184;
        sArray3[231] = 1205;
        sArray2[232] = 1188;
        sArray3[233] = 1260;
        sArray2[234] = 1159;
        sArray3[235] = 1188;
        sArray2[236] = 1205;
        sArray3[237] = 1186;
        sArray3[238] = 1193;
        short = sArray;
    }

    2023(Context context) {
        Context context2 = context;
        2023 var3_3 = this;
        WeakReference<Context> weakReference = 2107.scco(context);
        if (weakReference != null) {
            context2 = weakReference;
        }
        var3_3.contextRef = weakReference = new WeakReference<Context>(context2);
    }

    public static native String cnsn(Object var0);

    public static native String cocc(Object var0, Object var1);

    public static native WeakReference coos(Object var0);

    public static native int nnos(Object var0);

    public static native short[] noos();

    public static native boolean nsno(Object var0, Object var1, Object var2);

    public static native String ocoo(Object var0);

    public static native void oooo(Object var0, Object var1);

    protected native String doInBackground(String ... var1);

    protected native void onPostExecute(String var1);

    public native void run();

    public native void start(String var1);
}

