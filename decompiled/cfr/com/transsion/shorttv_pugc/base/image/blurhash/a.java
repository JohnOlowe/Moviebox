/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class a {
    public static final a a;
    private static final HashMap b;
    private static final HashMap c;
    private static final Map d;

    static {
        boolean bl;
        Iterator iterator = new Iterator();
        a = iterator;
        iterator = new Iterator();
        b = iterator;
        iterator = new Iterator();
        c = iterator;
        int n8 = 48;
        Serializable serializable = Character.valueOf((char)n8);
        int n9 = 49;
        Character c9 = Character.valueOf((char)n9);
        int n10 = 50;
        Character c10 = Character.valueOf((char)n10);
        char c11 = '3';
        Character c12 = Character.valueOf(c11);
        char c13 = '4';
        Character c14 = Character.valueOf(c13);
        char c15 = '5';
        Character c16 = Character.valueOf(c15);
        char c17 = '6';
        Character c18 = Character.valueOf(c17);
        Character c19 = Character.valueOf('7');
        char c20 = '8';
        Character c21 = Character.valueOf(c20);
        char c22 = '9';
        Character c23 = Character.valueOf(c22);
        char c24 = 'A';
        Character c25 = Character.valueOf(c24);
        char c26 = 'B';
        Character c27 = Character.valueOf(c26);
        char c28 = 'C';
        Character c29 = Character.valueOf(c28);
        char c30 = 'D';
        Character c31 = Character.valueOf(c30);
        char c32 = 'E';
        Character c33 = Character.valueOf(c32);
        char c34 = 'F';
        Character c35 = Character.valueOf(c34);
        char c36 = 'G';
        Character c37 = Character.valueOf(c36);
        char c38 = 'H';
        Character c39 = Character.valueOf(c38);
        char c40 = 'I';
        Character c41 = Character.valueOf(c40);
        char c42 = 'J';
        Character c43 = Character.valueOf(c42);
        char c44 = 'K';
        Character c45 = Character.valueOf(c44);
        char c46 = 'L';
        Character c47 = Character.valueOf(c46);
        char c48 = 'M';
        Character c49 = Character.valueOf(c48);
        char c50 = 'N';
        Character c51 = Character.valueOf(c50);
        char c52 = 'O';
        Character c53 = Character.valueOf(c52);
        char c54 = 'P';
        Character c55 = Character.valueOf(c54);
        char c56 = 'Q';
        Character c57 = Character.valueOf(c56);
        char c58 = 'R';
        Character c59 = Character.valueOf(c58);
        char c60 = 'S';
        Character c61 = Character.valueOf(c60);
        char c62 = 'T';
        Character c63 = Character.valueOf(c62);
        char c64 = 'U';
        Character c65 = Character.valueOf(c64);
        char c66 = 'V';
        Character c67 = Character.valueOf(c66);
        char c68 = 'W';
        Character c69 = Character.valueOf(c68);
        char c70 = 'X';
        Character c71 = Character.valueOf(c70);
        char c72 = 'Y';
        Character c73 = Character.valueOf(c72);
        char c74 = 'Z';
        Character c75 = Character.valueOf(c74);
        char c76 = 'a';
        Character c77 = Character.valueOf(c76);
        char c78 = 'b';
        Character c79 = Character.valueOf(c78);
        char c80 = 'c';
        Character c81 = Character.valueOf(c80);
        char c82 = 'd';
        Character c83 = Character.valueOf(c82);
        char c84 = 'e';
        Character c85 = Character.valueOf(c84);
        char c86 = 'f';
        Character c87 = Character.valueOf(c86);
        char c88 = 'g';
        Character c89 = Character.valueOf(c88);
        char c90 = 'h';
        Character c91 = Character.valueOf(c90);
        char c92 = 'i';
        Character c93 = Character.valueOf(c92);
        char c94 = 'j';
        Character c95 = Character.valueOf(c94);
        char c96 = 'k';
        Character c97 = Character.valueOf(c96);
        char c98 = 'l';
        Character c99 = Character.valueOf(c98);
        char c100 = 'm';
        Character c101 = Character.valueOf(c100);
        char c102 = 'n';
        Character c103 = Character.valueOf(c102);
        char c104 = 'o';
        Character c105 = Character.valueOf(c104);
        char c106 = 'p';
        Character c107 = Character.valueOf(c106);
        char c108 = 'q';
        Character c109 = Character.valueOf(c108);
        char c110 = 'r';
        Character c111 = Character.valueOf(c110);
        char c112 = 's';
        Character c113 = Character.valueOf(c112);
        char c114 = 't';
        Character c115 = Character.valueOf(c114);
        char c116 = 'u';
        Character c117 = Character.valueOf(c116);
        char c118 = 'v';
        Character c119 = Character.valueOf(c118);
        char c120 = 'w';
        Character c121 = Character.valueOf(c120);
        char c122 = 'x';
        Character c123 = Character.valueOf(c122);
        char c124 = 'y';
        Character c125 = Character.valueOf(c124);
        char c126 = 'z';
        Character c127 = Character.valueOf(c126);
        char c128 = '#';
        Character c129 = Character.valueOf(c128);
        char c130 = '$';
        Character c131 = Character.valueOf(c130);
        char c132 = '%';
        Character c133 = Character.valueOf(c132);
        char c134 = '*';
        Character c135 = Character.valueOf(c134);
        char c136 = '+';
        Character c137 = Character.valueOf(c136);
        char c138 = ',';
        Character c139 = Character.valueOf(c138);
        char c140 = '-';
        Character c141 = Character.valueOf(c140);
        char c142 = '.';
        Character c143 = Character.valueOf(c142);
        char c144 = ':';
        Character c145 = Character.valueOf(c144);
        char c146 = ';';
        Character c147 = Character.valueOf(c146);
        char c148 = '=';
        Character c149 = Character.valueOf(c148);
        char c150 = '?';
        Character c151 = Character.valueOf(c150);
        char c152 = '@';
        Character c153 = Character.valueOf(c152);
        char c154 = '[';
        Character c155 = Character.valueOf(c154);
        char c156 = ']';
        Character c157 = Character.valueOf(c156);
        char c158 = '^';
        Character c159 = Character.valueOf(c158);
        char c160 = '_';
        Character c161 = Character.valueOf(c160);
        char c162 = '{';
        Character c163 = Character.valueOf(c162);
        char c164 = '|';
        Character c165 = Character.valueOf(c164);
        char c166 = '}';
        Character c167 = Character.valueOf(c166);
        char c168 = '~';
        Character c169 = Character.valueOf(c168);
        int n11 = 83;
        Object[] objectArray = new Character[n11];
        objectArray[0] = serializable;
        objectArray[1] = c9;
        objectArray[2] = c10;
        objectArray[3] = c12;
        objectArray[4] = c14;
        objectArray[5] = c16;
        objectArray[6] = c18;
        objectArray[7] = c19;
        objectArray[8] = c21;
        objectArray[9] = c23;
        objectArray[10] = c25;
        objectArray[11] = c27;
        objectArray[12] = c29;
        objectArray[13] = c31;
        objectArray[14] = c33;
        objectArray[15] = c35;
        objectArray[16] = c37;
        objectArray[17] = c39;
        objectArray[18] = c41;
        objectArray[19] = c43;
        objectArray[20] = c45;
        objectArray[21] = c47;
        objectArray[22] = c49;
        objectArray[23] = c51;
        objectArray[24] = c53;
        objectArray[25] = c55;
        objectArray[26] = c57;
        objectArray[27] = c59;
        objectArray[28] = c61;
        objectArray[29] = c63;
        objectArray[30] = c65;
        objectArray[31] = c67;
        objectArray[32] = c69;
        objectArray[33] = c71;
        objectArray[34] = c73;
        objectArray[35] = c75;
        objectArray[36] = c77;
        objectArray[37] = c79;
        objectArray[38] = c81;
        objectArray[39] = c83;
        objectArray[40] = c85;
        objectArray[41] = c87;
        objectArray[42] = c89;
        objectArray[43] = c91;
        objectArray[44] = c93;
        objectArray[45] = c95;
        objectArray[46] = c97;
        int n12 = 47;
        objectArray[n12] = c99;
        objectArray[n8] = c101;
        objectArray[n9] = c103;
        objectArray[n10] = c105;
        objectArray[c11] = c107;
        objectArray[c13] = c109;
        objectArray[c15] = c111;
        objectArray[c17] = c113;
        objectArray[55] = c115;
        objectArray[c20] = c117;
        objectArray[c22] = c119;
        objectArray[58] = c121;
        objectArray[59] = c123;
        objectArray[60] = c125;
        objectArray[61] = c127;
        objectArray[62] = c129;
        objectArray[63] = c131;
        objectArray[64] = c133;
        objectArray[c24] = c135;
        objectArray[c26] = c137;
        objectArray[c28] = c139;
        objectArray[c30] = c141;
        objectArray[c32] = c143;
        objectArray[c34] = c145;
        objectArray[c36] = c147;
        objectArray[c38] = c149;
        objectArray[c40] = c151;
        objectArray[c42] = c153;
        objectArray[c44] = c155;
        objectArray[c46] = c157;
        objectArray[77] = c159;
        objectArray[78] = c161;
        objectArray[79] = c163;
        objectArray[80] = c165;
        objectArray[81] = c167;
        n8 = 82;
        objectArray[n8] = c169;
        iterator = CollectionsKt.o(objectArray);
        n9 = CollectionsKt.v((Iterable)((Object)iterator), 10);
        serializable = new ArrayList(n9);
        iterator = iterator.iterator();
        n9 = 0;
        Serializable serializable2 = null;
        while (bl = iterator.hasNext()) {
            c9 = iterator.next();
            n10 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            c9.charValue();
            serializable2 = n9;
            serializable2 = TuplesKt.a(c9, serializable2);
            serializable.add(serializable2);
            n9 = n10;
        }
        d = MapsKt.s((Iterable)((Object)serializable));
    }

    private a() {
    }

    private final Bitmap a(int n8, int n9, int n10, int n11, float[][] fArray, boolean bl) {
        float f9;
        int n12;
        float f10;
        int n13;
        int n14;
        Object object;
        Object object2;
        a a9 = this;
        int n15 = n8;
        int n16 = n9;
        int n17 = n10;
        int n18 = n11;
        int n19 = n8 * n9;
        int[] nArray = new int[n19];
        int n20 = 1;
        float f11 = Float.MIN_VALUE;
        if (bl && (n19 = (int)((object2 = b).containsKey(object = Integer.valueOf(n14 = n8 * n10)) ? 1 : 0)) != 0) {
            n13 = 0;
            f10 = 0.0f;
        } else {
            n13 = n20;
            f10 = f11;
        }
        double[] dArray = a9.f(n13 != 0, n15, n17);
        if (bl && (n19 = (int)((object2 = c).containsKey(object = Integer.valueOf(n14 = n16 * n18)) ? 1 : 0)) != 0) {
            n12 = 0;
            f9 = 0.0f;
        } else {
            n12 = n20;
            f9 = f11;
        }
        double[] dArray2 = a9.g(n12 != 0, n16, n18);
        int n21 = 0;
        while (n21 < n16) {
            int n22;
            int n23;
            int n24 = 0;
            while (n24 < n15) {
                int n25;
                n19 = 0;
                float f12 = 0.0f;
                object2 = null;
                n14 = 0;
                object = null;
                Object object3 = 0.0f;
                int n26 = 0;
                float f13 = 0.0f;
                int n27 = 0;
                while (n27 < n18) {
                    int n28;
                    float f14 = f12;
                    float f15 = object3;
                    float f16 = f13;
                    n26 = 0;
                    f13 = 0.0f;
                    while (n26 < n17) {
                        object2 = this;
                        object = dArray;
                        int n29 = n26;
                        n26 = n13;
                        f13 = f10;
                        n28 = n27;
                        n27 = n29;
                        n25 = n24;
                        n24 = n10;
                        n23 = n21;
                        n21 = n25;
                        n22 = n12;
                        n12 = n8;
                        double d9 = this.h(dArray, n13 != 0, n29, n10, n25, n8);
                        object = dArray2;
                        n26 = n22;
                        f13 = f9;
                        n27 = n28;
                        n24 = n11;
                        n21 = n23;
                        n12 = n9;
                        double d10 = this.h(dArray2, n22 != 0, n28, n11, n23, n9) * d9;
                        f12 = (float)d10;
                        n27 = n28 * n17 + n29;
                        object = fArray[n27];
                        f13 = (float)(object[0] * f12);
                        f14 += f13;
                        f13 = (float)(object[n20] * f12);
                        f15 += f13;
                        f13 = 2.8E-45f;
                        object3 = object[2] * f12;
                        f16 += object3;
                        n26 = n29 + 1;
                        n27 = n28;
                        n24 = n25;
                        n12 = n22;
                    }
                    n28 = n27++;
                    n25 = n24;
                    n23 = n21;
                    n22 = n12;
                    f12 = f14;
                    object3 = f15;
                    f13 = f16;
                }
                n25 = n24;
                n23 = n21;
                n22 = n12;
                n27 = n15 * n21;
                n19 = a9.i(f12);
                n14 = a9.i((float)object3);
                n26 = a9.i(f13);
                nArray[n24 += n27] = n19 = Color.rgb(n19, n14, n26);
                n24 = n25 + 1;
            }
            n23 = n21++;
            n22 = n12;
        }
        object2 = Bitmap.Config.ARGB_8888;
        object2 = Bitmap.createBitmap(nArray, n15, n16, (Bitmap.Config)((Object)object2));
        Intrinsics.g(object2, "createBitmap(...)");
        return object2;
    }

    private final int c(String string2, int n8, int n9) {
        int n10 = 0;
        while (n8 < n9) {
            int n11;
            Object object = d;
            Character c9 = Character.valueOf(string2.charAt(n8));
            int n12 = (object = (Integer)object.get(c9)) != null ? (Integer)object : n11;
            if (n12 != (n11 = -1)) {
                n10 = n10 * 83 + n12;
            }
            ++n8;
        }
        return n10;
    }

    private final float[] d(int n8, float f9) {
        int n9 = n8 / 361;
        int n10 = n8 / 19 % 19;
        n8 %= 19;
        float f10 = n9 + -9;
        float f11 = 9.0f;
        f10 /= f11;
        f10 = this.j(f10) * f9;
        float f12 = (float)(n10 + -9) / f11;
        f12 = this.j(f12) * f9;
        float f13 = (float)(n8 + -9) / f11;
        f13 = this.j(f13) * f9;
        float[] fArray = new float[]{f10, f12, f13};
        return fArray;
    }

    private final float[] e(int n8) {
        int n9 = n8 >> 16;
        int n10 = n8 >> 8 & 0xFF;
        float f9 = this.k(n9);
        float f10 = this.k(n10);
        float f11 = this.k(n8 &= 0xFF);
        float[] fArray = new float[]{f9, f10, f11};
        return fArray;
    }

    private final double[] f(boolean bl, int n8, int n9) {
        Object object;
        if (bl) {
            object = new double[n8 *= n9];
            HashMap hashMap = b;
            Integer n10 = n8;
            hashMap.put(n10, object);
        } else {
            object = b;
            Integer n11 = n8 *= n9;
            object = ((HashMap)object).get(n11);
            Intrinsics.e(object);
            object = (double[])object;
        }
        return object;
    }

    private final double[] g(boolean bl, int n8, int n9) {
        Object object;
        if (bl) {
            object = new double[n8 *= n9];
            HashMap hashMap = c;
            Integer n10 = n8;
            hashMap.put(n10, object);
        } else {
            object = c;
            Integer n11 = n8 *= n9;
            object = ((HashMap)object).get(n11);
            Intrinsics.e(object);
            object = (double[])object;
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    private final double h(double[] dArray, boolean bl, int n8, int n9, int n10, int n11) {
        void var5_6;
        if (bl) {
            void var6_7;
            void var3_4;
            void var4_5;
            void var2_3 = var4_5 * var5_6 + var3_4;
            double d9 = (double)var5_6 * Math.PI;
            double d10 = (double)var3_4;
            d9 *= d10;
            d10 = (double)var6_7;
            d9 /= d10;
            dArray[var2_3] = d10 = Math.cos(d9);
        }
        return dArray[var3_4 += (var4_5 *= var5_6)];
    }

    /*
     * Enabled aggressive block sorting
     */
    private final int i(float f9) {
        f9 = RangesKt.l(f9, 0.0f, 1.0f);
        float f10 = 0.0031308f;
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        float f12 = 0.5f;
        if (f11 <= 0) {
            f9 *= 12.92f;
            f11 = 1132396544;
            f10 = 255.0f;
        } else {
            double d9 = f9;
            int n8 = 1054168405;
            double d10 = 0.41666666f;
            d9 = Math.pow(d9, d10);
            f9 = (float)d9 * 1.055f - 0.055f;
            f11 = 255;
            f10 = f11;
        }
        f9 = f9 * f10 + f12;
        return (int)f9;
    }

    private final float j(float f9) {
        double d9 = f9;
        double d10 = 2.0f;
        return Math.copySign((float)Math.pow(d9, d10), f9);
    }

    private final float k(int n8) {
        float f9 = (float)n8 / 255.0f;
        float f10 = 0.04045f;
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 <= 0) {
            f12 = 1095678034;
            f10 = 12.92f;
            f9 /= f10;
        } else {
            f12 = 1065814589;
            f10 = 1.055f;
            double d9 = (f9 += 0.055f) / f10;
            n8 = 1075419546;
            double d10 = 2.4f;
            d9 = Math.pow(d9, d10);
            f9 = (float)d9;
        }
        return f9;
    }

    public final Bitmap b(String string2, int n8, int n9, float f9, boolean bl) {
        int n10;
        int n11;
        int n12 = 0;
        if (string2 != null && (n11 = string2.length()) >= (n10 = 6)) {
            int n13;
            int n14 = 1;
            float f10 = Float.MIN_VALUE;
            int n15 = this.c(string2, 0, n14);
            int n16 = n15 % 9 + n14;
            n15 = n15 / 9 + n14;
            int n17 = string2.length();
            if (n17 != (n13 = n16 * 2 * n15 + 4)) {
                return null;
            }
            n12 = 2;
            f10 = this.c(string2, n14, n12) + n14;
            float f11 = 166.0f;
            f10 /= f11;
            n17 = n16 * n15;
            float[][] fArrayArray = new float[n17][];
            for (n11 = 0; n11 < n17; ++n11) {
                int n18;
                Object object;
                if (n11 == 0) {
                    object = a;
                    n18 = ((a)object).c(string2, n12, n10);
                    object = ((a)object).e(n18);
                } else {
                    int n19 = n11 * 2;
                    n18 = n19 + 4;
                    a a9 = a;
                    n19 += n10;
                    n19 = a9.c(string2, n18, n19);
                    float f12 = f10 * f9;
                    object = a9.d(n19, f12);
                }
                fArrayArray[n11] = (float[])object;
            }
            n12 = n8;
            n11 = n9;
            n10 = n16;
            n14 = n15;
            n16 = bl ? 1 : 0;
            return this.a(n8, n9, n10, n15, fArrayArray, bl);
        }
        return null;
    }
}

