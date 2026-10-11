/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.util.Log;
import bv.d;
import com.transsion.transfer.androidasync.http.HybiParser$ProtocolError;
import com.transsion.transfer.androidasync.http.HybiParser$a;
import com.transsion.transfer.androidasync.http.HybiParser$b;
import com.transsion.transfer.androidasync.http.HybiParser$c;
import com.transsion.transfer.androidasync.http.HybiParser$d;
import com.transsion.transfer.androidasync.http.HybiParser$e;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

abstract class HybiParser {
    private static final List w;
    private static final List x;
    private boolean a;
    private boolean b;
    private int c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private byte[] k;
    private byte[] l;
    private boolean m;
    private ByteArrayOutputStream n;
    private Inflater o;
    private byte[] p;
    d q;
    d r;
    d s;
    d t;
    d u;
    private r v;

    static {
        Integer n8 = 0;
        int n9 = 1;
        Integer n10 = n9;
        int n11 = 2;
        Integer n12 = n11;
        Integer[] integerArray = Integer.valueOf(8);
        Integer n13 = 9;
        Integer n14 = 10;
        Integer[] integerArray2 = new Integer[6];
        integerArray2[0] = n8;
        integerArray2[n9] = n10;
        integerArray2[n11] = n12;
        int n15 = 3;
        integerArray2[n15] = integerArray;
        integerArray2[4] = n13;
        integerArray2[5] = n14;
        w = Arrays.asList(integerArray2);
        integerArray = new Integer[n15];
        integerArray[0] = n8;
        integerArray[n9] = n10;
        integerArray[n11] = n12;
        x = Arrays.asList(integerArray);
    }

    public HybiParser(p p8) {
        boolean bl;
        this.a = bl = true;
        this.b = false;
        byte[] byArray = new byte[]{};
        this.k = byArray;
        byArray = new byte[]{};
        this.l = byArray;
        this.m = false;
        Object object = new ByteArrayOutputStream();
        this.n = object;
        this.o = object = new Inflater(bl);
        Object object2 = new byte[4096];
        this.p = object2;
        object2 = new HybiParser$a;
        super(this);
        this.q = object2;
        object2 = new HybiParser$b;
        super(this);
        this.r = object2;
        object2 = new HybiParser$c;
        super(this);
        this.s = object2;
        object2 = new HybiParser$d;
        super(this);
        this.t = object2;
        object2 = new HybiParser$e;
        super(this);
        this.u = object2;
        object2 = new r;
        super();
        this.v = object2;
        p8.t((d)object2);
        this.C();
    }

    private void D(byte[] byArray) {
        int n8;
        this.i = n8 = this.u(byArray);
        n8 = this.e ? 1 : 0;
        n8 = n8 != 0 ? 3 : 4;
        this.c = n8;
    }

    private void E(byte by) {
        int n8 = by & 0x80;
        int n9 = 128;
        n8 = n8 == n9 ? 1 : 0;
        this.e = n8;
        by = (byte)(by & 0x7F);
        this.i = by;
        if (by >= 0 && by <= (n9 = 125)) {
            by = n8 != 0 ? (byte)3 : (byte)4;
            this.c = by;
        } else {
            n8 = 126;
            n9 = 2;
            by = by == n8 ? (byte)n9 : (byte)8;
            this.h = by;
            this.c = n9;
        }
    }

    private void F(byte by) {
        Object object;
        int n8 = by & 0x40;
        int n9 = 1;
        int n10 = 64;
        if (n8 == n10) {
            n8 = n9;
        } else {
            n8 = 0;
            object = null;
        }
        n10 = by & 0x20;
        int n11 = 32;
        n10 = n10 == n11 ? n9 : 0;
        n11 = by & 0x10;
        int n12 = 16;
        n11 = n11 == n12 ? n9 : 0;
        n12 = this.b ? 1 : 0;
        if ((n12 != 0 || n8 == 0) && n10 == 0 && n11 == 0) {
            n10 = by & 0x80;
            n11 = 128;
            n10 = n10 == n11 ? n9 : 0;
            this.d = n10;
            by = (byte)(by & 0xF);
            this.g = by;
            this.f = n8;
            object = new byte[]{};
            this.k = object;
            object = new byte[]{};
            this.l = object;
            object = w;
            Object object2 = (int)by;
            if ((by = (byte)(object.contains(object2) ? 1 : 0)) != 0) {
                object2 = x;
                n8 = this.g;
                object = n8;
                by = (byte)(object2.contains(object) ? 1 : 0);
                if (by == 0 && (by = (byte)(this.d ? 1 : 0)) == 0) {
                    object2 = new HybiParser$ProtocolError("Expected non-final packet");
                    throw object2;
                }
                this.c = n9;
                return;
            }
            object2 = new HybiParser$ProtocolError("Bad opcode");
            throw object2;
        }
        HybiParser$ProtocolError hybiParser$ProtocolError = new HybiParser$ProtocolError("RSV not zero");
        throw hybiParser$ProtocolError;
    }

    private void I() {
        this.j = 0;
        this.n.reset();
    }

    private byte[] M(byte[] byArray, int n8) {
        byte[] byArray2 = new byte[byArray.length - n8];
        int n9 = byArray.length - n8;
        System.arraycopy(byArray, n8, byArray2, 0, n9);
        return byArray2;
    }

    static /* bridge */ /* synthetic */ int a(HybiParser hybiParser) {
        return hybiParser.i;
    }

    static /* bridge */ /* synthetic */ int b(HybiParser hybiParser) {
        return hybiParser.h;
    }

    static /* bridge */ /* synthetic */ byte[] c(HybiParser hybiParser) {
        return hybiParser.k;
    }

    static /* bridge */ /* synthetic */ byte[] d(HybiParser hybiParser) {
        return hybiParser.l;
    }

    static /* bridge */ /* synthetic */ void e(HybiParser hybiParser, byte[] byArray) {
        hybiParser.k = byArray;
    }

    static /* bridge */ /* synthetic */ void f(HybiParser hybiParser, byte[] byArray) {
        hybiParser.l = byArray;
    }

    static /* bridge */ /* synthetic */ void g(HybiParser hybiParser, int n8) {
        hybiParser.c = n8;
    }

    static /* bridge */ /* synthetic */ void h(HybiParser hybiParser) {
        hybiParser.n();
    }

    static /* bridge */ /* synthetic */ void i(HybiParser hybiParser, byte[] byArray) {
        hybiParser.D(byArray);
    }

    static /* bridge */ /* synthetic */ void j(HybiParser hybiParser, byte by) {
        hybiParser.E(by);
    }

    static /* bridge */ /* synthetic */ void k(HybiParser hybiParser, byte by) {
        hybiParser.F(by);
    }

    private static long l(byte[] object, int n8, int n9) {
        int n10 = ((byte[])object).length;
        if (n10 >= n9) {
            long l8 = 0L;
            for (int i8 = 0; i8 < n9; ++i8) {
                int n11 = (n9 + -1 - i8) * 8;
                int n12 = i8 + n8;
                n12 = object[n12] & 0xFF;
                n11 = n12 << n11;
                long l9 = n11;
                l8 += l9;
            }
            return l8;
        }
        object = new IllegalArgumentException;
        object("length must be less than or equal to b.length");
        throw object;
    }

    private byte[] m(String string2) {
        Object object = "UTF-8";
        try {
            return string2.getBytes((String)object);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            object = new RuntimeException(unsupportedEncodingException);
            throw object;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void n() {
        void var1_5;
        byte[] byArray = this.l;
        Object object = this.k;
        int n8 = 0;
        byte[] byArray2 = HybiParser.w(byArray, (byte[])object, 0);
        int n9 = this.f;
        if (n9 != 0) {
            try {
                byte[] byArray3 = this.v(byArray2);
            }
            catch (DataFormatException dataFormatException) {
                IOException iOException = new IOException("Invalid deflated data");
                throw iOException;
            }
        }
        n9 = this.g;
        int n10 = 1;
        if (n9 == 0) {
            n9 = this.j;
            if (n9 == 0) {
                HybiParser$ProtocolError hybiParser$ProtocolError = new HybiParser$ProtocolError("Mode was not set.");
                throw hybiParser$ProtocolError;
            }
            object = this.n;
            ((OutputStream)object).write((byte[])var1_5);
            boolean bl = this.d;
            if (!bl) return;
            byte[] byArray4 = this.n.toByteArray();
            n9 = this.j;
            if (n9 == n10) {
                String string2 = this.o(byArray4);
                this.y(string2);
            } else {
                this.z(byArray4);
            }
            this.I();
            return;
        }
        if (n9 == n10) {
            n9 = this.d ? 1 : 0;
            if (n9 != 0) {
                String string3 = this.o((byte[])var1_5);
                this.y(string3);
                return;
            }
            this.j = n10;
            object = this.n;
            ((OutputStream)object).write((byte[])var1_5);
            return;
        }
        int n11 = 2;
        if (n9 == n11) {
            n9 = this.d ? 1 : 0;
            if (n9 != 0) {
                this.z((byte[])var1_5);
                return;
            }
            this.j = n11;
            object = this.n;
            ((OutputStream)object).write((byte[])var1_5);
            return;
        }
        int n12 = 8;
        if (n9 == n12) {
            void var1_13;
            n9 = ((void)var1_5).length;
            if (n9 >= n11) {
                n9 = (var1_5[0] & 0xFF) * 256;
                n8 = (var1_5[n10] & 0xFF) + n9;
            }
            if ((n9 = ((void)var1_5).length) > n11) {
                byte[] byArray5 = this.M((byte[])var1_5, n11);
                String string4 = this.o(byArray5);
            } else {
                boolean bl = false;
                Object var1_12 = null;
            }
            this.x(n8, (String)var1_13);
            return;
        }
        n8 = 9;
        n10 = 10;
        if (n9 != n8) {
            if (n9 != n10) return;
            String string5 = this.o((byte[])var1_5);
            this.B(string5);
            return;
        }
        n9 = ((void)var1_5).length;
        n8 = 125;
        if (n9 <= n8) {
            object = this.o((byte[])var1_5);
            n8 = -1;
            byte[] byArray6 = this.q(n10, (byte[])var1_5, n8);
            this.J(byArray6);
            this.A((String)object);
            return;
        }
        HybiParser$ProtocolError hybiParser$ProtocolError = new HybiParser$ProtocolError("Ping payload too large");
        throw hybiParser$ProtocolError;
    }

    private String o(byte[] byArray) {
        Object object;
        String string2 = "UTF-8";
        try {
            object = new String(byArray, string2);
            return object;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            object = new RuntimeException(unsupportedEncodingException);
            throw object;
        }
    }

    private byte[] p(int n8, String object, int n9) {
        object = this.m((String)object);
        return this.q(n8, (byte[])object, n9);
    }

    private byte[] q(int n8, byte[] byArray, int n9) {
        int n10 = byArray.length;
        return this.r(n8, byArray, n9, 0, n10);
    }

    /*
     * Unable to fully structure code
     */
    private byte[] r(int var1_1, byte[] var2_2, int var3_3, int var4_4, int var5_5) {
        var6_6 = this;
        var7_7 = var3_3;
        var8_8 = var4_4;
        var9_9 = 3;
        var10_10 = 2;
        var11_11 = 2.8E-45f;
        var12_12 = 1;
        var13_13 = this.m;
        if (var13_13 != 0) {
            return null;
        }
        var13_13 = var3_3 > 0 ? var10_10 : 0;
        var14_14 = var5_5 + var13_13 - var8_8;
        var15_15 = (char)-1;
        var16_16 = 125;
        var17_17 = var14_14 <= var16_16 ? var10_10 : (var14_14 <= var15_15 ? 4 : 10);
        var18_18 = var6_6.a;
        var19_19 = var18_18 != 0 ? 4 : 0;
        var18_18 = var18_18 != 0 ? 128 : 0;
        var20_20 = var14_14 + (var19_19 += var17_17);
        var21_21 = new byte[var20_20];
        var22_22 = var1_1;
        var21_21[0] = var22_22 = (int)((byte)((byte)var1_1 | -128));
        if (var14_14 <= var16_16) {
            var21_21[var12_12] = var22_22 = (int)((byte)(var18_18 | var14_14));
lbl25:
            // 2 sources

            while (true) {
                var18_18 = var13_13;
                break;
            }
        } else {
            if (var14_14 <= var15_15) {
                var21_21[var12_12] = var22_22 = (int)((byte)(var18_18 | 126));
                var21_21[var10_10] = var22_22 = (int)((byte)(var14_14 / 256));
                var21_21[var9_9] = var22_22 = (int)((byte)(var14_14 & 255));
                ** continue;
            }
            var21_21[var12_12] = var22_22 = (int)((byte)(var18_18 | 127));
            var23_23 = var14_14;
            var25_24 = var23_23 / 0x100000000000000L;
            var27_25 = 255L;
            var18_18 = var13_13;
            var21_21[var10_10] = var12_12 = (int)((byte)(var25_24 & var27_25));
            var21_21[var9_9] = var12_12 = (int)((byte)(var23_23 / 0x1000000000000L & var27_25));
            var21_21[4] = var12_12 = (int)((byte)(var23_23 / 0x10000000000L & var27_25));
            var21_21[5] = var12_12 = (int)((byte)(var23_23 / 0x100000000L & var27_25));
            var21_21[6] = var12_12 = (int)((byte)(var23_23 / 0x1000000L & var27_25));
            var21_21[7] = var12_12 = (int)((byte)(var23_23 / 65536L & var27_25));
            var29_26 = 1.265E-321;
            var31_27 = (var23_23 /= 256L) & var27_25;
            var21_21[8] = var12_12 = (int)((byte)var31_27);
            var12_12 = (byte)(var14_14 & 255);
            var13_13 = 9;
            var21_21[var13_13] = var12_12;
        }
        if (var7_7 > 0) {
            var21_21[var19_19] = var12_12 = (int)((byte)(var7_7 / 256 & 255));
            var22_22 = 1;
            var12_12 = var19_19 + 1;
            var21_21[var12_12] = var7_7 = (int)((byte)(var7_7 & 255));
        }
        var13_13 = var19_19 + var18_18;
        var7_7 = var5_5 - var8_8;
        System.arraycopy(var2_2, var8_8, var21_21, var13_13, var7_7);
        var7_7 = (int)var6_6.a;
        if (var7_7 != 0) {
            var33_28 = Math.random();
            var31_27 = 0x4070000000000000L;
            var29_26 = 256.0;
            var33_28 = Math.floor(var33_28 * var29_26);
            var7_7 = (byte)var33_28;
            var8_8 = (byte)Math.floor(Math.random() * var29_26);
            var35_29 = Math.floor(Math.random() * var29_26);
            var14_14 = (byte)var35_29;
            var37_30 = Math.random() * var29_26;
            var29_26 = Math.floor(var37_30);
            var12_12 = (byte)var29_26;
            var13_13 = 4;
            var39_31 = new byte[var13_13];
            var39_31[0] = var7_7;
            var7_7 = 1;
            var39_31[var7_7] = var8_8;
            var39_31[var10_10] = var14_14;
            var39_31[var9_9] = var12_12;
            System.arraycopy(var39_31, 0, var21_21, var17_17, var13_13);
            HybiParser.w(var21_21, var39_31, var19_19);
        }
        return var21_21;
    }

    private int u(byte[] object) {
        long l8;
        long l9;
        int n8 = ((byte[])object).length;
        long l10 = HybiParser.l(object, 0, n8);
        long l11 = l10 - (l9 = 0L);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0 && (l12 = (l8 = l10 - (l9 = Integer.MAX_VALUE)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) <= 0) {
            return (int)l10;
        }
        object = new HybiParser$ProtocolError;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bad integer: ");
        stringBuilder.append(l10);
        String string2 = stringBuilder.toString();
        object(string2);
        throw object;
    }

    private byte[] v(byte[] object) {
        int n8;
        byte[] byArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Inflater inflater = this.o;
        inflater.setInput((byte[])object);
        while (true) {
            object = this.o;
            int n82 = ((Inflater)object).needsInput();
            inflater = null;
            if (n82 != 0) break;
            object = this.o;
            byArray = this.p;
            n82 = ((Inflater)object).inflate(byArray);
            byArray = this.p;
            byteArrayOutputStream.write(byArray, 0, n82);
        }
        object = this.o;
        int n9 = 4;
        byte[] byArray2 = byArray = new byte[n9];
        byte[] byArray3 = byArray;
        byArray2[0] = 0;
        byArray3[1] = 0;
        byArray2[2] = -1;
        byArray3[3] = -1;
        ((Inflater)object).setInput(byArray);
        while ((n8 = ((Inflater)(object = this.o)).needsInput()) == 0) {
            object = this.o;
            byArray = this.p;
            n8 = ((Inflater)object).inflate(byArray);
            byArray = this.p;
            byteArrayOutputStream.write(byArray, 0, n8);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] w(byte[] byArray, byte[] byArray2, int n8) {
        int n9;
        int n10 = byArray2.length;
        if (n10 == 0) {
            return byArray;
        }
        for (n10 = 0; n10 < (n9 = byArray.length - n8); ++n10) {
            n9 = n8 + n10;
            byte by = byArray[n9];
            int n11 = n10 % 4;
            n11 = byArray2[n11];
            byArray[n9] = by = (byte)(by ^ n11);
        }
        return byArray;
    }

    protected abstract void A(String var1);

    protected abstract void B(String var1);

    void C() {
        int n8 = this.c;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n9 = 3;
                    int n10 = 4;
                    if (n8 != n9) {
                        if (n8 == n10) {
                            r r8 = this.v;
                            n9 = this.i;
                            d d9 = this.u;
                            r8.b(n9, d9);
                        }
                    } else {
                        r r9 = this.v;
                        d d10 = this.t;
                        r9.b(n10, d10);
                    }
                } else {
                    r r10 = this.v;
                    n9 = this.h;
                    d d11 = this.s;
                    r10.b(n9, d11);
                }
            } else {
                r r11 = this.v;
                d d12 = this.r;
                r11.b(n9, d12);
            }
        } else {
            r r12 = this.v;
            d d13 = this.q;
            r12.b(n9, d13);
        }
    }

    public byte[] G(String string2) {
        return this.p(9, string2, -1);
    }

    protected abstract void H(Exception var1);

    protected abstract void J(byte[] var1);

    public void K(boolean bl) {
        this.b = bl;
    }

    public void L(boolean bl) {
        this.a = bl;
    }

    protected void finalize() {
        Inflater inflater = this.o;
        if (inflater != null) {
            try {
                inflater.end();
            }
            catch (Exception exception) {
                String string2 = "HybiParser";
                String string3 = "inflater.end failed";
                Log.e(string2, string3, exception);
            }
        }
        super.finalize();
    }

    public byte[] s(String string2) {
        return this.p(1, string2, -1);
    }

    public byte[] t(byte[] byArray) {
        return this.q(2, byArray, -1);
    }

    protected abstract void x(int var1, String var2);

    protected abstract void y(String var1);

    protected abstract void z(byte[] var1);
}

