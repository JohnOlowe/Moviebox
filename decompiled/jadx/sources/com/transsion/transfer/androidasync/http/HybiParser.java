package com.transsion.transfer.androidasync.http;

import android.util.Log;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: source */
abstract class HybiParser {

    /* renamed from: w  reason: collision with root package name */
    private static final List f67416w = Arrays.asList(new Integer[]{0, 1, 2, 8, 9, 10});

    /* renamed from: x  reason: collision with root package name */
    private static final List f67417x = Arrays.asList(new Integer[]{0, 1, 2});

    /* renamed from: a  reason: collision with root package name */
    private boolean f67418a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f67419b = false;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f67420c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67421d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f67422e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f67423f;

    /* renamed from: g  reason: collision with root package name */
    private int f67424g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f67425h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f67426i;

    /* renamed from: j  reason: collision with root package name */
    private int f67427j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public byte[] f67428k = new byte[0];
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public byte[] f67429l = new byte[0];

    /* renamed from: m  reason: collision with root package name */
    private boolean f67430m = false;

    /* renamed from: n  reason: collision with root package name */
    private ByteArrayOutputStream f67431n = new ByteArrayOutputStream();

    /* renamed from: o  reason: collision with root package name */
    private Inflater f67432o = new Inflater(true);

    /* renamed from: p  reason: collision with root package name */
    private byte[] f67433p = new byte[4096];

    /* renamed from: q  reason: collision with root package name */
    bv.d f67434q = new a();

    /* renamed from: r  reason: collision with root package name */
    bv.d f67435r = new b();

    /* renamed from: s  reason: collision with root package name */
    bv.d f67436s = new c();

    /* renamed from: t  reason: collision with root package name */
    bv.d f67437t = new d();

    /* renamed from: u  reason: collision with root package name */
    bv.d f67438u = new e();

    /* renamed from: v  reason: collision with root package name */
    private r f67439v;

    /* compiled from: source */
    public static class ProtocolError extends IOException {
        public ProtocolError(String str) {
            super(str);
        }
    }

    /* compiled from: source */
    class a implements bv.d {
        a() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            try {
                HybiParser.this.F(byteBufferList.e());
            } catch (ProtocolError e11) {
                HybiParser.this.H(e11);
                e11.printStackTrace();
            }
            HybiParser.this.C();
        }
    }

    /* compiled from: source */
    class b implements bv.d {
        b() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            HybiParser.this.E(byteBufferList.e());
            HybiParser.this.C();
        }
    }

    /* compiled from: source */
    class c implements bv.d {
        c() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            byte[] bArr = new byte[HybiParser.this.f67425h];
            byteBufferList.h(bArr);
            try {
                HybiParser.this.D(bArr);
            } catch (ProtocolError e11) {
                HybiParser.this.H(e11);
                e11.printStackTrace();
            }
            HybiParser.this.C();
        }
    }

    /* compiled from: source */
    class d implements bv.d {
        d() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            HybiParser.this.f67428k = new byte[4];
            byteBufferList.h(HybiParser.this.f67428k);
            HybiParser.this.f67420c = 4;
            HybiParser.this.C();
        }
    }

    /* compiled from: source */
    class e implements bv.d {
        e() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            HybiParser hybiParser = HybiParser.this;
            hybiParser.f67429l = new byte[hybiParser.f67426i];
            byteBufferList.h(HybiParser.this.f67429l);
            try {
                HybiParser.this.n();
            } catch (IOException e11) {
                HybiParser.this.H(e11);
                e11.printStackTrace();
            }
            HybiParser.this.f67420c = 0;
            HybiParser.this.C();
        }
    }

    public HybiParser(p pVar) {
        r rVar = new r();
        this.f67439v = rVar;
        pVar.t(rVar);
        C();
    }

    /* access modifiers changed from: private */
    public void D(byte[] bArr) {
        int i11;
        this.f67426i = u(bArr);
        if (this.f67422e) {
            i11 = 3;
        } else {
            i11 = 4;
        }
        this.f67420c = i11;
    }

    /* access modifiers changed from: private */
    public void E(byte b11) {
        boolean z10;
        int i11;
        int i12;
        if ((b11 & 128) == 128) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f67422e = z10;
        byte b12 = b11 & Byte.MAX_VALUE;
        this.f67426i = b12;
        if (b12 < 0 || b12 > 125) {
            if (b12 == 126) {
                i11 = 2;
            } else {
                i11 = 8;
            }
            this.f67425h = i11;
            this.f67420c = 2;
            return;
        }
        if (z10) {
            i12 = 3;
        } else {
            i12 = 4;
        }
        this.f67420c = i12;
    }

    /* access modifiers changed from: private */
    public void F(byte b11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if ((b11 & 64) == 64) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((b11 & 32) == 32) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((b11 & 16) == 16) {
            z12 = true;
        } else {
            z12 = false;
        }
        if ((this.f67419b || !z10) && !z11 && !z12) {
            if ((b11 & 128) == 128) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.f67421d = z13;
            byte b12 = b11 & 15;
            this.f67424g = b12;
            this.f67423f = z10;
            this.f67428k = new byte[0];
            this.f67429l = new byte[0];
            if (!f67416w.contains(Integer.valueOf(b12))) {
                throw new ProtocolError("Bad opcode");
            } else if (f67417x.contains(Integer.valueOf(this.f67424g)) || this.f67421d) {
                this.f67420c = 1;
            } else {
                throw new ProtocolError("Expected non-final packet");
            }
        } else {
            throw new ProtocolError("RSV not zero");
        }
    }

    private void I() {
        this.f67427j = 0;
        this.f67431n.reset();
    }

    private byte[] M(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[(bArr.length - i11)];
        System.arraycopy(bArr, i11, bArr2, 0, bArr.length - i11);
        return bArr2;
    }

    private static long l(byte[] bArr, int i11, int i12) {
        if (bArr.length >= i12) {
            long j11 = 0;
            for (int i13 = 0; i13 < i12; i13++) {
                j11 += (long) ((bArr[i13 + i11] & 255) << (((i12 - 1) - i13) * 8));
            }
            return j11;
        }
        throw new IllegalArgumentException("length must be less than or equal to b.length");
    }

    private byte[] m(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        String str;
        int i11 = 0;
        byte[] w11 = w(this.f67429l, this.f67428k, 0);
        if (this.f67423f) {
            try {
                w11 = v(w11);
            } catch (DataFormatException unused) {
                throw new IOException("Invalid deflated data");
            }
        }
        int i12 = this.f67424g;
        if (i12 == 0) {
            if (this.f67427j != 0) {
                this.f67431n.write(w11);
                if (this.f67421d) {
                    byte[] byteArray = this.f67431n.toByteArray();
                    if (this.f67427j == 1) {
                        y(o(byteArray));
                    } else {
                        z(byteArray);
                    }
                    I();
                    return;
                }
                return;
            }
            throw new ProtocolError("Mode was not set.");
        } else if (i12 == 1) {
            if (this.f67421d) {
                y(o(w11));
                return;
            }
            this.f67427j = 1;
            this.f67431n.write(w11);
        } else if (i12 == 2) {
            if (this.f67421d) {
                z(w11);
                return;
            }
            this.f67427j = 2;
            this.f67431n.write(w11);
        } else if (i12 == 8) {
            if (w11.length >= 2) {
                i11 = (w11[1] & 255) + ((w11[0] & 255) * 256);
            }
            if (w11.length > 2) {
                str = o(M(w11, 2));
            } else {
                str = null;
            }
            x(i11, str);
        } else if (i12 == 9) {
            if (w11.length <= 125) {
                String o11 = o(w11);
                J(q(10, w11, -1));
                A(o11);
                return;
            }
            throw new ProtocolError("Ping payload too large");
        } else if (i12 == 10) {
            B(o(w11));
        }
    }

    private String o(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException(e11);
        }
    }

    private byte[] p(int i11, String str, int i12) {
        return q(i11, m(str), i12);
    }

    private byte[] q(int i11, byte[] bArr, int i12) {
        return r(i11, bArr, i12, 0, bArr.length);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private byte[] r(int r21, byte[] r22, int r23, int r24, int r25) {
        /*
            r20 = this;
            r0 = r20
            r1 = r23
            r2 = r24
            r3 = 3
            r5 = 0
            r6 = 2
            r7 = 1
            boolean r8 = r0.f67430m
            if (r8 == 0) goto L_0x0010
            r1 = 0
            return r1
        L_0x0010:
            if (r1 <= 0) goto L_0x0014
            r8 = r6
            goto L_0x0015
        L_0x0014:
            r8 = r5
        L_0x0015:
            int r9 = r25 + r8
            int r9 = r9 - r2
            r10 = 65535(0xffff, float:9.1834E-41)
            r11 = 125(0x7d, float:1.75E-43)
            if (r9 > r11) goto L_0x0021
            r12 = r6
            goto L_0x0027
        L_0x0021:
            if (r9 > r10) goto L_0x0025
            r12 = 4
            goto L_0x0027
        L_0x0025:
            r12 = 10
        L_0x0027:
            boolean r13 = r0.f67418a
            if (r13 == 0) goto L_0x002d
            r14 = 4
            goto L_0x002e
        L_0x002d:
            r14 = r5
        L_0x002e:
            int r14 = r14 + r12
            if (r13 == 0) goto L_0x0034
            r13 = 128(0x80, float:1.8E-43)
            goto L_0x0035
        L_0x0034:
            r13 = r5
        L_0x0035:
            int r15 = r9 + r14
            byte[] r15 = new byte[r15]
            r4 = r21
            byte r4 = (byte) r4
            r4 = r4 | -128(0xffffffffffffff80, float:NaN)
            byte r4 = (byte) r4
            r15[r5] = r4
            if (r9 > r11) goto L_0x004a
            r4 = r13 | r9
            byte r4 = (byte) r4
            r15[r7] = r4
        L_0x0048:
            r13 = r8
            goto L_0x00bf
        L_0x004a:
            if (r9 > r10) goto L_0x005c
            r4 = r13 | 126(0x7e, float:1.77E-43)
            byte r4 = (byte) r4
            r15[r7] = r4
            int r4 = r9 / 256
            byte r4 = (byte) r4
            r15[r6] = r4
            r4 = r9 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r15[r3] = r4
            goto L_0x0048
        L_0x005c:
            r4 = r13 | 127(0x7f, float:1.78E-43)
            byte r4 = (byte) r4
            r15[r7] = r4
            long r10 = (long) r9
            r16 = 72057594037927936(0x100000000000000, double:7.291122019556398E-304)
            long r16 = r10 / r16
            r18 = 255(0xff, double:1.26E-321)
            r13 = r8
            long r7 = r16 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r15[r6] = r7
            r7 = 281474976710656(0x1000000000000, double:1.390671161567E-309)
            long r7 = r10 / r7
            long r7 = r7 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r15[r3] = r7
            r7 = 1099511627776(0x10000000000, double:5.43230922487E-312)
            long r7 = r10 / r7
            long r7 = r7 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 4
            r15[r8] = r7
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            long r7 = r10 / r7
            long r7 = r7 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 5
            r15[r8] = r7
            r7 = 16777216(0x1000000, double:8.289046E-317)
            long r7 = r10 / r7
            long r7 = r7 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 6
            r15[r8] = r7
            r7 = 65536(0x10000, double:3.2379E-319)
            long r7 = r10 / r7
            long r7 = r7 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 7
            r15[r8] = r7
            r7 = 256(0x100, double:1.265E-321)
            long r10 = r10 / r7
            long r7 = r10 & r18
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 8
            r15[r8] = r7
            r7 = r9 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r8 = 9
            r15[r8] = r7
        L_0x00bf:
            if (r1 <= 0) goto L_0x00d0
            int r7 = r1 / 256
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r15[r14] = r7
            r4 = 1
            int r7 = r14 + 1
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r15[r7] = r1
        L_0x00d0:
            int r8 = r14 + r13
            int r1 = r25 - r2
            r7 = r22
            java.lang.System.arraycopy(r7, r2, r15, r8, r1)
            boolean r1 = r0.f67418a
            if (r1 == 0) goto L_0x011d
            double r1 = java.lang.Math.random()
            r7 = 4643211215818981376(0x4070000000000000, double:256.0)
            double r1 = r1 * r7
            double r1 = java.lang.Math.floor(r1)
            int r1 = (int) r1
            byte r1 = (byte) r1
            double r9 = java.lang.Math.random()
            double r9 = r9 * r7
            double r9 = java.lang.Math.floor(r9)
            int r2 = (int) r9
            byte r2 = (byte) r2
            double r9 = java.lang.Math.random()
            double r9 = r9 * r7
            double r9 = java.lang.Math.floor(r9)
            int r9 = (int) r9
            byte r9 = (byte) r9
            double r10 = java.lang.Math.random()
            double r10 = r10 * r7
            double r7 = java.lang.Math.floor(r10)
            int r7 = (int) r7
            byte r7 = (byte) r7
            r8 = 4
            byte[] r10 = new byte[r8]
            r10[r5] = r1
            r1 = 1
            r10[r1] = r2
            r10[r6] = r9
            r10[r3] = r7
            java.lang.System.arraycopy(r10, r5, r15, r12, r8)
            w(r15, r10, r14)
        L_0x011d:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.HybiParser.r(int, byte[], int, int, int):byte[]");
    }

    private int u(byte[] bArr) {
        long l11 = l(bArr, 0, bArr.length);
        if (l11 >= 0 && l11 <= 2147483647L) {
            return (int) l11;
        }
        throw new ProtocolError("Bad integer: " + l11);
    }

    private byte[] v(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f67432o.setInput(bArr);
        while (!this.f67432o.needsInput()) {
            byteArrayOutputStream.write(this.f67433p, 0, this.f67432o.inflate(this.f67433p));
        }
        this.f67432o.setInput(new byte[]{0, 0, -1, -1});
        while (!this.f67432o.needsInput()) {
            byteArrayOutputStream.write(this.f67433p, 0, this.f67432o.inflate(this.f67433p));
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] w(byte[] bArr, byte[] bArr2, int i11) {
        if (bArr2.length == 0) {
            return bArr;
        }
        for (int i12 = 0; i12 < bArr.length - i11; i12++) {
            int i13 = i11 + i12;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i12 % 4]);
        }
        return bArr;
    }

    /* access modifiers changed from: protected */
    public abstract void A(String str);

    /* access modifiers changed from: protected */
    public abstract void B(String str);

    /* access modifiers changed from: package-private */
    public void C() {
        int i11 = this.f67420c;
        if (i11 == 0) {
            this.f67439v.b(1, this.f67434q);
        } else if (i11 == 1) {
            this.f67439v.b(1, this.f67435r);
        } else if (i11 == 2) {
            this.f67439v.b(this.f67425h, this.f67436s);
        } else if (i11 == 3) {
            this.f67439v.b(4, this.f67437t);
        } else if (i11 == 4) {
            this.f67439v.b(this.f67426i, this.f67438u);
        }
    }

    public byte[] G(String str) {
        return p(9, str, -1);
    }

    /* access modifiers changed from: protected */
    public abstract void H(Exception exc);

    /* access modifiers changed from: protected */
    public abstract void J(byte[] bArr);

    public void K(boolean z10) {
        this.f67419b = z10;
    }

    public void L(boolean z10) {
        this.f67418a = z10;
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        Inflater inflater = this.f67432o;
        if (inflater != null) {
            try {
                inflater.end();
            } catch (Exception e11) {
                Log.e("HybiParser", "inflater.end failed", e11);
            }
        }
        super.finalize();
    }

    public byte[] s(String str) {
        return p(1, str, -1);
    }

    public byte[] t(byte[] bArr) {
        return q(2, bArr, -1);
    }

    /* access modifiers changed from: protected */
    public abstract void x(int i11, String str);

    /* access modifiers changed from: protected */
    public abstract void y(String str);

    /* access modifiers changed from: protected */
    public abstract void z(byte[] bArr);
}
