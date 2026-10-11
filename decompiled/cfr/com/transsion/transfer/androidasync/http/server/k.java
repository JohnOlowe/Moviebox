/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import android.text.TextUtils;
import bv.a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer;
import com.transsion.transfer.androidasync.http.server.MalformedRangeException;
import com.transsion.transfer.androidasync.http.server.StreamSkipException;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.c;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.e;
import com.transsion.transfer.androidasync.http.server.f;
import com.transsion.transfer.androidasync.http.server.g;
import com.transsion.transfer.androidasync.http.server.h;
import com.transsion.transfer.androidasync.http.server.i;
import com.transsion.transfer.androidasync.http.server.j;
import com.transsion.transfer.androidasync.http.server.n;
import com.transsion.transfer.androidasync.s;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

public abstract class k
implements d {
    private Headers a;
    private long b;
    private bv.e c;
    com.transsion.transfer.androidasync.j d;
    c e;
    boolean f;
    s g;
    bv.j h;
    boolean i;
    boolean j;
    int k;
    String l;
    a m;

    k(com.transsion.transfer.androidasync.j object, c object2) {
        int n8;
        long l8;
        Object object3 = new Headers();
        this.a = object3;
        this.b = l8 = (long)-1;
        this.f = false;
        this.k = n8 = 200;
        this.l = object3 = "HTTP/1.1";
        this.d = object;
        this.e = object2;
        object = Protocol.HTTP_1_1;
        object2 = ((c)object2).getHeaders();
        boolean bl = HttpUtil.d((Protocol)((Object)object), (Headers)object2);
        if (bl) {
            object = this.a;
            object2 = "Connection";
            object3 = "Keep-Alive";
            ((Headers)object).f((String)object2, (String)object3);
        }
    }

    private /* synthetic */ void B(InputStream inputStream) {
        long l8 = this.b;
        j j8 = new j(this, inputStream);
        bv.e e9 = this.c;
        a0.e(inputStream, l8, this, j8, e9);
    }

    public static /* synthetic */ void e(k k8, Exception exception) {
        k8.v(exception);
    }

    public static /* synthetic */ void f(k k8, InputStream inputStream) {
        k8.B(inputStream);
    }

    public static /* synthetic */ void h(k k8, InputStream inputStream, Exception exception) {
        k8.z(inputStream, exception);
    }

    public static /* synthetic */ void j(k k8, ByteBufferList byteBufferList, String string2) {
        k8.y(byteBufferList, string2);
    }

    public static /* synthetic */ void k(k k8) {
        k8.t();
    }

    public static /* synthetic */ void m(k k8, boolean bl, Exception exception) {
        k8.u(bl, exception);
    }

    private /* synthetic */ void t() {
        bv.j j8 = this.i();
        if (j8 != null) {
            j8.a();
        }
    }

    private /* synthetic */ void u(boolean bl, Exception object) {
        Object object2;
        if (object != null) {
            this.D((Exception)object);
            return;
        }
        if (bl) {
            object = this.d;
            object2 = new ev.a((s)object);
            object = null;
            ((com.transsion.transfer.androidasync.n)object2).q(0);
            this.g = object2;
        } else {
            object2 = this.d;
            this.g = object2;
        }
        object2 = this.g;
        object = this.m;
        object2.p((a)object);
        object2 = null;
        this.m = null;
        object = this.g;
        bv.j j8 = this.h;
        object.o(j8);
        this.h = null;
        bl = this.i;
        if (bl) {
            this.d();
            return;
        }
        object2 = this.a();
        object = new g(this);
        ((AsyncServer)object2).D((Runnable)object);
    }

    private /* synthetic */ void v(Exception exception) {
        this.C();
    }

    private /* synthetic */ void y(ByteBufferList byteBufferList, String object) {
        long l8;
        int n8 = byteBufferList.C();
        this.b = l8 = (long)n8;
        Headers headers = this.a;
        String string2 = "Content-Length";
        Object object2 = Long.toString(l8);
        headers.f(string2, (String)object2);
        if (object != null) {
            object2 = this.a;
            String string3 = "Content-Type";
            ((Headers)object2).f(string3, (String)object);
        }
        object = new h(this);
        a0.g(this, byteBufferList, (a)object);
    }

    private /* synthetic */ void z(InputStream inputStream, Exception closeableArray) {
        closeableArray = new Closeable[]{inputStream};
        com.transsion.transfer.androidasync.util.d.a(closeableArray);
        this.C();
    }

    protected void C() {
        this.j = true;
    }

    protected void D(Exception exception) {
    }

    public String E() {
        return this.l;
    }

    public void F(String string2, ByteBufferList byteBufferList) {
        AsyncServer asyncServer = this.a();
        f f9 = new f(this, byteBufferList, string2);
        asyncServer.D(f9);
    }

    public void H(String string2, String object) {
        String string3 = "UTF-8";
        try {
            object = ((String)object).getBytes(string3);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            object = new AssertionError((Object)unsupportedEncodingException);
            throw object;
        }
        this.I(string2, (byte[])object);
    }

    public void I(String string2, byte[] byArray) {
        ByteBufferList byteBufferList = new ByteBufferList(byArray);
        this.F(string2, byteBufferList);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void K(InputStream var1_1, long var2_2) {
        block47: {
            block46: {
                var4_3 = this;
                var5_4 = var1_1;
                var6_5 = 2;
                var7_6 = 1;
                var8_7 = 1L;
                var10_8 = var2_2 - var8_7;
                var12_9 = this.e.getHeaders().c("Range");
                var13_10 = "bytes";
                if (var12_9 != null) {
                    var14_11 = "=";
                    var12_9 = var12_9.split((String)var14_11);
                    var15_12 = ((String[])var12_9).length;
                    var16_13 = 416;
                    if (var15_12 == var6_5 && (var15_12 = (int)var13_10.equals(var14_11 = var12_9[0])) != 0) {
                        block43: {
                            block45: {
                                block44: {
                                    var12_9 = var12_9[var7_6];
                                    var14_11 = "-";
                                    var12_9 = var12_9.split((String)var14_11);
                                    var15_12 = ((Object)var12_9).length;
                                    if (var15_12 > var6_5) break block43;
                                    var14_11 = var12_9[0];
                                    var15_12 = (int)TextUtils.isEmpty((CharSequence)var14_11);
                                    if (var15_12 != 0) break block44;
                                    var14_11 = var12_9[0];
                                    var17_14 = Long.parseLong((String)var14_11);
                                }
                                var17_14 = 0L;
                                var15_12 = ((Object)var12_9).length;
                                if (var15_12 != var6_5) break block45;
                                var14_11 = var12_9[var7_6];
                                var15_12 = (int)TextUtils.isEmpty((CharSequence)var14_11);
                                if (var15_12 != 0) break block45;
                                var19_15 = var12_9[var7_6];
                                var10_8 = Long.parseLong((String)var19_15);
                            }
                            var20_16 = 206;
                            var4_3.c(var20_16);
                            var12_9 = this.getHeaders();
                            var14_11 = "Content-Range";
                            var21_17 = Locale.ENGLISH;
                            var22_18 = "bytes %d-%d/%d";
                            var23_19 = var17_14;
                            var24_20 = var10_8;
                            var25_21 = var2_2;
                            var26_22 = 3;
                            var27_23 = new Object[var26_22];
                            var27_23[0] = var23_19;
                            var27_23[var7_6] = var24_20;
                            var27_23[var6_5] = var25_21;
                            var28_24 /* !! */  = String.format(var21_17, var22_18, var27_23);
                            var12_9.f((String)var14_11, (String)var28_24 /* !! */ );
                            var8_7 = var17_14;
                        }
                        var5_4 = new MalformedRangeException();
                        throw var5_4;
lbl81:
                        // 1 sources

                        while (true) {
                            var4_3.c(var16_13);
                            this.d();
                            return;
                        }
                    }
                    var4_3.c(var16_13);
                    this.d();
                    return;
                }
                var8_7 = 0L;
                var29_25 = var5_4.skip(var8_7);
                var6_5 = var8_7 == var29_25 ? 0 : (var8_7 < var29_25 ? -1 : 1);
                if (var6_5 != 0) break block47;
                var10_8 -= var8_7;
                var8_7 = 1L;
                var10_8 += var8_7;
                var4_3.b = var10_8;
                var28_24 /* !! */  = var4_3.a;
                var27_23 = "Content-Length";
                var31_26 = String.valueOf(var10_8);
                var28_24 /* !! */ .f((String)var27_23, var31_26);
                var28_24 /* !! */  = var4_3.a;
                var27_23 = "Accept-Ranges";
                var28_24 /* !! */ .f((String)var27_23, var13_10);
                var28_24 /* !! */  = var4_3.e;
                var28_24 /* !! */  = var28_24 /* !! */ .B();
                var27_23 = "HEAD";
                var6_5 = (int)var28_24 /* !! */ .equals(var27_23);
                if (var6_5 == 0) break block46;
                this.x();
                this.C();
                return;
            }
            var8_7 = var4_3.b;
            var10_8 = 0L;
            cfr_temp_0 = var8_7 - var10_8;
            var6_5 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
            if (var6_5 != 0) ** GOTO lbl137
            this.x();
            var28_24 /* !! */  = new Closeable[var7_6];
            var28_24 /* !! */ [0] = var5_4;
            com.transsion.transfer.androidasync.util.d.a(var28_24 /* !! */ );
            this.C();
            return;
lbl137:
            // 1 sources

            var28_24 /* !! */  = this.a();
            var32_27 = new i(var4_3, (InputStream)var5_4);
            var28_24 /* !! */ .D(var32_27);
            ** GOTO lbl156
        }
        var28_24 /* !! */  = "skip failed to skip requested amount";
        try {
            var5_4 = new StreamSkipException((String)var28_24 /* !! */ );
            throw var5_4;
        }
        catch (Exception v0) {
            ** continue;
        }
lbl151:
        // 1 sources

        while (true) {
            var33_28 = 500;
            var4_3.c(var33_28);
            this.d();
lbl156:
            // 2 sources

            return;
        }
        catch (Exception v1) {
            ** continue;
        }
    }

    public AsyncServer a() {
        return this.d.a();
    }

    public int b() {
        return this.k;
    }

    public d c(int n8) {
        this.k = n8;
        return this;
    }

    public void d() {
        boolean bl;
        Object object;
        Object object2;
        boolean bl2 = this.i;
        if (bl2) {
            return;
        }
        this.i = true;
        bl2 = this.f;
        if (bl2 && (object2 = this.g) == null) {
            return;
        }
        if (!bl2) {
            object = this.a;
            object2 = "Transfer-Encoding";
            ((Headers)object).d((String)object2);
        }
        if (bl = (object = this.g) instanceof ev.a) {
            ((s)object).d();
        } else {
            bl2 = this.f;
            if (!bl2) {
                object = this.e.B();
                bl2 = ((String)object).equalsIgnoreCase((String)(object2 = "HEAD"));
                if (!bl2) {
                    object = "text/html";
                    object2 = "";
                    this.H((String)object, (String)object2);
                } else {
                    this.x();
                    this.C();
                }
            } else {
                this.C();
            }
        }
    }

    public void g(Exception exception) {
        this.d();
    }

    public Headers getHeaders() {
        return this.a;
    }

    public bv.j i() {
        s s8 = this.g;
        if (s8 != null) {
            return s8.i();
        }
        return this.h;
    }

    public void l(ByteBufferList byteBufferList) {
        int n8 = this.f;
        if (n8 == 0) {
            this.s();
        }
        if ((n8 = byteBufferList.C()) == 0) {
            return;
        }
        s s8 = this.g;
        if (s8 == null) {
            return;
        }
        s8.l(byteBufferList);
    }

    public void n(File file, bv.e object) {
        Object object2;
        block10: {
            object2 = "Content-Type";
            this.c = object;
            object = this.a;
            object = ((Headers)object).c((String)object2);
            if (object != null) break block10;
            object = this.a;
            String string2 = file.getAbsolutePath();
            string2 = n.g(string2);
            ((Headers)object).f((String)object2, string2);
        }
        object = new FileInputStream(file);
        int n8 = 64000;
        object2 = new BufferedInputStream((InputStream)object, n8);
        long l8 = file.length();
        try {
            this.K((InputStream)object2, l8);
        }
        catch (FileNotFoundException fileNotFoundException) {
            int n9 = 404;
            this.c(n9);
            this.d();
        }
    }

    public void o(bv.j j8) {
        s s8 = this.g;
        if (s8 != null) {
            s8.o(j8);
        } else {
            this.h = j8;
        }
    }

    public void p(a a9) {
        s s8 = this.g;
        if (s8 != null) {
            s8.p(a9);
        } else {
            this.m = a9;
        }
    }

    public b r() {
        return this.e;
    }

    /*
     * WARNING - void declaration
     */
    void s() {
        void var3_10;
        void var3_7;
        long l8;
        String string2;
        Object object;
        boolean bl;
        int n8;
        Object object2 = null;
        int n9 = 1;
        boolean bl2 = this.f;
        if (bl2) {
            return;
        }
        this.f = n9;
        Object object3 = this.a;
        Object object4 = "";
        Object object5 = "Transfer-Encoding";
        boolean bl3 = ((String)object4).equals(object3 = ((Headers)object3).c((String)object5));
        if (bl3) {
            object4 = this.a;
            ((Headers)object4).e((String)object5);
        }
        if (!((n8 = ((String)(object4 = "Chunked")).equalsIgnoreCase((String)object3)) == 0 && object3 != null || (bl = ((String)(object = "close")).equalsIgnoreCase((String)(object3 = this.a.c("Connection")))))) {
            int n10 = n9;
        } else {
            boolean bl4 = false;
            object3 = null;
        }
        long l9 = this.b;
        long l10 = 0L;
        n8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (n8 < 0) {
            object = this.a;
            string2 = "Content-Length";
            boolean bl5 = TextUtils.isEmpty((CharSequence)(object = ((Headers)object).c(string2)));
            if (!bl5) {
                object = Long.valueOf((String)object);
                this.b = l9 = ((Long)object).longValue();
            }
        }
        if ((n8 = (int)((l8 = (l9 = this.b) - l10) == 0L ? 0 : (l8 < 0L ? -1 : 1))) < 0 && var3_7 != false) {
            object3 = this.a;
            ((Headers)object3).f((String)object5, (String)object4);
            int n11 = n9;
        } else {
            boolean bl6 = false;
            object3 = null;
        }
        object5 = Locale.ENGLISH;
        object4 = this.l;
        object = this.k;
        string2 = AsyncHttpServer.l(this.k);
        Object[] objectArray = new Object[3];
        objectArray[0] = object4;
        objectArray[n9] = object;
        objectArray[2] = string2;
        object2 = String.format((Locale)object5, "%s %s %s", objectArray);
        object2 = this.a.g((String)object2);
        com.transsion.transfer.androidasync.j j8 = this.d;
        object2 = ((String)object2).getBytes();
        object5 = new e(this, (boolean)var3_10);
        a0.h(j8, (byte[])object2, (a)object5);
    }

    public void send(String string2) {
        Object object = this.a;
        String string3 = "Content-Type";
        if ((object = ((Headers)object).c(string3)) == null) {
            object = "text/html; charset=utf-8";
        }
        this.H((String)object, string2);
    }

    public String toString() {
        Object object = this.a;
        if (object == null) {
            return super.toString();
        }
        object = Locale.ENGLISH;
        String string2 = this.l;
        Integer n8 = this.k;
        String string3 = AsyncHttpServer.l(this.k);
        Object[] objectArray = new Object[]{string2, n8, string3};
        object = String.format((Locale)object, "%s %s %s", objectArray);
        return this.a.g((String)object);
    }

    public void x() {
        this.s();
    }
}

