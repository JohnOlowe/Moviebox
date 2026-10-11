package com.transsion.transfer.androidasync.http.server;

import android.text.TextUtils;
import bv.a;
import bv.e;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cloud.tmc.integration.audio.recording.RecorderConstants;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.util.d;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* compiled from: source */
public abstract class k implements d {

    /* renamed from: a  reason: collision with root package name */
    private Headers f67596a = new Headers();

    /* renamed from: b  reason: collision with root package name */
    private long f67597b = -1;

    /* renamed from: c  reason: collision with root package name */
    private e f67598c;

    /* renamed from: d  reason: collision with root package name */
    j f67599d;

    /* renamed from: e  reason: collision with root package name */
    c f67600e;

    /* renamed from: f  reason: collision with root package name */
    boolean f67601f = false;

    /* renamed from: g  reason: collision with root package name */
    s f67602g;

    /* renamed from: h  reason: collision with root package name */
    bv.j f67603h;

    /* renamed from: i  reason: collision with root package name */
    boolean f67604i;

    /* renamed from: j  reason: collision with root package name */
    boolean f67605j;

    /* renamed from: k  reason: collision with root package name */
    int f67606k = 200;

    /* renamed from: l  reason: collision with root package name */
    String f67607l = "HTTP/1.1";

    /* renamed from: m  reason: collision with root package name */
    a f67608m;

    k(j jVar, c cVar) {
        this.f67599d = jVar;
        this.f67600e = cVar;
        if (HttpUtil.d(Protocol.HTTP_1_1, cVar.getHeaders())) {
            this.f67596a.f("Connection", "Keep-Alive");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(InputStream inputStream) {
        a0.e(inputStream, this.f67597b, this, new j(this, inputStream), this.f67598c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        bv.j i11 = i();
        if (i11 != null) {
            i11.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(boolean z10, Exception exc) {
        if (exc != null) {
            D(exc);
            return;
        }
        if (z10) {
            ev.a aVar = new ev.a(this.f67599d);
            aVar.q(0);
            this.f67602g = aVar;
        } else {
            this.f67602g = this.f67599d;
        }
        this.f67602g.p(this.f67608m);
        this.f67608m = null;
        this.f67602g.o(this.f67603h);
        this.f67603h = null;
        if (this.f67604i) {
            d();
        } else {
            a().D(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Exception exc) {
        C();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(ByteBufferList byteBufferList, String str) {
        long C = (long) byteBufferList.C();
        this.f67597b = C;
        this.f67596a.f(HttpHeaders.CONTENT_LENGTH, Long.toString(C));
        if (str != null) {
            this.f67596a.f(HttpHeaders.CONTENT_TYPE, str);
        }
        a0.g(this, byteBufferList, new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(InputStream inputStream, Exception exc) {
        d.a(inputStream);
        C();
    }

    /* access modifiers changed from: protected */
    public void C() {
        this.f67605j = true;
    }

    public String E() {
        return this.f67607l;
    }

    public void F(String str, ByteBufferList byteBufferList) {
        a().D(new f(this, byteBufferList, str));
    }

    public void H(String str, String str2) {
        try {
            I(str, str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    public void I(String str, byte[] bArr) {
        F(str, new ByteBufferList(bArr));
    }

    public void K(InputStream inputStream, long j11) {
        long j12;
        long j13;
        InputStream inputStream2 = inputStream;
        long j14 = j11 - 1;
        String c11 = this.f67600e.getHeaders().c("Range");
        if (c11 != null) {
            String[] split = c11.split(UrlUtils.EQUAL_MARK);
            if (split.length != 2 || !"bytes".equals(split[0])) {
                c(TTAdConstant.PACKAGE_NAME_CODE);
                d();
                return;
            }
            String[] split2 = split[1].split("-");
            try {
                if (split2.length <= 2) {
                    if (!TextUtils.isEmpty(split2[0])) {
                        j13 = Long.parseLong(split2[0]);
                    } else {
                        j13 = 0;
                    }
                    if (split2.length == 2 && !TextUtils.isEmpty(split2[1])) {
                        j14 = Long.parseLong(split2[1]);
                    }
                    c(Sdk$SDKError.Reason.AD_ALREADY_FAILED_VALUE);
                    getHeaders().f("Content-Range", String.format(Locale.ENGLISH, "bytes %d-%d/%d", new Object[]{Long.valueOf(j13), Long.valueOf(j14), Long.valueOf(j11)}));
                    j12 = j13;
                } else {
                    throw new MalformedRangeException();
                }
            } catch (Exception unused) {
                c(TTAdConstant.PACKAGE_NAME_CODE);
                d();
                return;
            }
        } else {
            j12 = 0;
        }
        try {
            if (j12 == inputStream2.skip(j12)) {
                long j15 = (j14 - j12) + 1;
                this.f67597b = j15;
                this.f67596a.f(HttpHeaders.CONTENT_LENGTH, String.valueOf(j15));
                this.f67596a.f("Accept-Ranges", "bytes");
                if (this.f67600e.B().equals("HEAD")) {
                    x();
                    C();
                } else if (this.f67597b == 0) {
                    x();
                    d.a(inputStream2);
                    C();
                } else {
                    a().D(new i(this, inputStream2));
                }
            } else {
                throw new StreamSkipException("skip failed to skip requested amount");
            }
        } catch (Exception unused2) {
            c(500);
            d();
        }
    }

    public AsyncServer a() {
        return this.f67599d.a();
    }

    public int b() {
        return this.f67606k;
    }

    public d c(int i11) {
        this.f67606k = i11;
        return this;
    }

    public void d() {
        if (!this.f67604i) {
            this.f67604i = true;
            boolean z10 = this.f67601f;
            if (!z10 || this.f67602g != null) {
                if (!z10) {
                    this.f67596a.d("Transfer-Encoding");
                }
                s sVar = this.f67602g;
                if (sVar instanceof ev.a) {
                    sVar.d();
                } else if (this.f67601f) {
                    C();
                } else if (!this.f67600e.B().equalsIgnoreCase("HEAD")) {
                    H("text/html", "");
                } else {
                    x();
                    C();
                }
            }
        }
    }

    public void g(Exception exc) {
        d();
    }

    public Headers getHeaders() {
        return this.f67596a;
    }

    public bv.j i() {
        s sVar = this.f67602g;
        if (sVar != null) {
            return sVar.i();
        }
        return this.f67603h;
    }

    public void l(ByteBufferList byteBufferList) {
        s sVar;
        if (!this.f67601f) {
            s();
        }
        if (byteBufferList.C() != 0 && (sVar = this.f67602g) != null) {
            sVar.l(byteBufferList);
        }
    }

    public void n(File file, e eVar) {
        try {
            this.f67598c = eVar;
            if (this.f67596a.c(HttpHeaders.CONTENT_TYPE) == null) {
                this.f67596a.f(HttpHeaders.CONTENT_TYPE, n.g(file.getAbsolutePath()));
            }
            K(new BufferedInputStream(new FileInputStream(file), RecorderConstants.RECORD_ENCODING_BITRATE_64000), file.length());
        } catch (FileNotFoundException unused) {
            c(TTAdConstant.DEEPLINK_FALLBACK_CODE);
            d();
        }
    }

    public void o(bv.j jVar) {
        s sVar = this.f67602g;
        if (sVar != null) {
            sVar.o(jVar);
        } else {
            this.f67603h = jVar;
        }
    }

    public void p(a aVar) {
        s sVar = this.f67602g;
        if (sVar != null) {
            sVar.p(aVar);
        } else {
            this.f67608m = aVar;
        }
    }

    public b r() {
        return this.f67600e;
    }

    /* access modifiers changed from: package-private */
    public void s() {
        boolean z10;
        boolean z11;
        if (!this.f67601f) {
            this.f67601f = true;
            String c11 = this.f67596a.c("Transfer-Encoding");
            if ("".equals(c11)) {
                this.f67596a.e("Transfer-Encoding");
            }
            if (("Chunked".equalsIgnoreCase(c11) || c11 == null) && !"close".equalsIgnoreCase(this.f67596a.c("Connection"))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.f67597b < 0) {
                String c12 = this.f67596a.c(HttpHeaders.CONTENT_LENGTH);
                if (!TextUtils.isEmpty(c12)) {
                    this.f67597b = Long.valueOf(c12).longValue();
                }
            }
            if (this.f67597b >= 0 || !z10) {
                z11 = false;
            } else {
                this.f67596a.f("Transfer-Encoding", "Chunked");
                z11 = true;
            }
            a0.h(this.f67599d, this.f67596a.g(String.format(Locale.ENGLISH, "%s %s %s", new Object[]{this.f67607l, Integer.valueOf(this.f67606k), AsyncHttpServer.l(this.f67606k)})).getBytes(), new e(this, z11));
        }
    }

    public void send(String str) {
        String c11 = this.f67596a.c(HttpHeaders.CONTENT_TYPE);
        if (c11 == null) {
            c11 = "text/html; charset=utf-8";
        }
        H(c11, str);
    }

    public String toString() {
        if (this.f67596a == null) {
            return super.toString();
        }
        return this.f67596a.g(String.format(Locale.ENGLISH, "%s %s %s", new Object[]{this.f67607l, Integer.valueOf(this.f67606k), AsyncHttpServer.l(this.f67606k)}));
    }

    public void x() {
        s();
    }

    /* access modifiers changed from: protected */
    public void D(Exception exc) {
    }
}
