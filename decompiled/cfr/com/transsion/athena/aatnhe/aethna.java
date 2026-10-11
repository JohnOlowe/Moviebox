/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aatnhe;

import java.util.HashMap;
import java.util.Map;

public class aethna {
    private static final char[] a;
    private static final Map b;
    private long c;
    private byte d;

    static {
        Object object;
        int n8 = 32;
        char[] cArray = object = new char[n8];
        char[] cArray2 = object;
        cArray[0] = 48;
        cArray2[1] = 49;
        cArray[2] = 50;
        cArray2[3] = 51;
        cArray[4] = 52;
        cArray2[5] = 53;
        cArray[6] = 54;
        cArray2[7] = 55;
        cArray[8] = 56;
        cArray2[9] = 57;
        cArray[10] = 98;
        cArray2[11] = 99;
        cArray[12] = 100;
        cArray2[13] = 101;
        cArray[14] = 102;
        cArray2[15] = 103;
        cArray[16] = 104;
        cArray2[17] = 106;
        cArray[18] = 107;
        cArray2[19] = 109;
        cArray[20] = 110;
        cArray2[21] = 112;
        cArray[22] = 113;
        cArray2[23] = 114;
        cArray[24] = 115;
        cArray2[25] = 116;
        cArray[26] = 117;
        cArray2[27] = 118;
        cArray[28] = 119;
        cArray2[29] = 120;
        cArray[30] = 121;
        cArray2[31] = 122;
        a = object;
        object = new HashMap;
        object();
        b = object;
        object = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            Map map2 = b;
            char c9 = a[i8];
            Character c10 = Character.valueOf(c9);
            Integer n9 = i8;
            map2.put(c10, n9);
        }
    }

    private aethna(double d9, double d10, int n8) {
        byte by;
        boolean bl;
        long l8;
        this.c = l8 = 0L;
        this.d = 0;
        int n9 = 64;
        n8 = Math.min(n8, n9);
        int n10 = 2;
        double[] dArray = new double[n10];
        dArray[0] = -90.0;
        dArray[1] = 90.0;
        double[] dArray2 = new double[n10];
        dArray2[0] = -180.0;
        dArray2[1] = 180.0;
        boolean bl2 = bl = true;
        while ((by = this.d) < n8) {
            if (bl2) {
                this.a(d10, dArray2);
            } else {
                this.a(d9, dArray);
            }
            bl2 ^= bl;
        }
        long l9 = this.c;
        this.c = l9 <<= (n9 -= n8);
    }

    public static aethna a(double d9, double d10, int n8) {
        int n9 = 12;
        if (n8 <= n9) {
            n9 = 60;
            int n10 = (n8 *= 5) <= n9 ? n8 : n9;
            aethna aethna2 = new aethna(d9, d10, n10);
            return aethna2;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("A geohash can only be 12 character long.");
        throw illegalArgumentException;
    }

    private void a(double d9, double[] dArray) {
        double d10 = dArray[0];
        int n8 = 1;
        double d11 = dArray[n8];
        d10 += d11;
        d11 = 2.0;
        double d12 = d9 - (d10 /= d11);
        double d13 = d12 == 0.0 ? (char)'\u0000' : (d12 > 0.0 ? (char)'\u0001' : '\uffffffff');
        if (d13 >= 0) {
            d13 = (byte)(this.d + n8);
            this.d = (byte)d13;
            long l8 = this.c << n8;
            long l9 = 1L;
            this.c = l8 |= l9;
            dArray[0] = d10;
        } else {
            long l10;
            d13 = (byte)(this.d + n8);
            this.d = (byte)d13;
            this.c = l10 = this.c << n8;
            dArray[n8] = d10;
        }
    }

    public String a() {
        int n8 = this.d;
        int n9 = 5;
        if ((n8 %= n9) == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            long l8 = this.c;
            double d9 = this.d;
            long l9 = 0x4014000000000000L;
            double d10 = 5.0;
            d9 = Math.ceil(d9 / d10);
            int n10 = (int)d9;
            for (int i8 = 0; i8 < n10; ++i8) {
                d10 = -1.0565890622713305E270;
                l9 = 0xF800000000000000L & l8;
                int n11 = 59;
                char c9 = (int)(l9 >>>= n11);
                char[] cArray = a;
                c9 = cArray[c9];
                stringBuilder.append(c9);
                l8 <<= n9;
            }
            return stringBuilder.toString();
        }
        IllegalStateException illegalStateException = new IllegalStateException("Cannot convert a geohash to base32 if the precision is not a multiple of 5.");
        throw illegalStateException;
    }
}

