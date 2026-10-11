package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import android.util.Base64;
import bv.d;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.transsion.api.gateway.utils.EncoderUtil;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.p;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.LinkedList;
import java.util.UUID;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: source */
public class f0 implements b0 {

    /* renamed from: a  reason: collision with root package name */
    private LinkedList f67472a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public j f67473b;

    /* renamed from: c  reason: collision with root package name */
    n f67474c;

    /* renamed from: d  reason: collision with root package name */
    String f67475d;

    /* renamed from: e  reason: collision with root package name */
    HybiParser f67476e;

    /* renamed from: f  reason: collision with root package name */
    bv.a f67477f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public b0.c f67478g;

    /* renamed from: h  reason: collision with root package name */
    private d f67479h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public b0.b f67480i;

    /* compiled from: source */
    class a extends HybiParser {
        a(p pVar) {
            super(pVar);
        }

        /* access modifiers changed from: protected */
        public void A(String str) {
            b0.a unused = f0.this.getClass();
        }

        /* access modifiers changed from: protected */
        public void B(String str) {
            if (f0.this.f67480i != null) {
                f0.this.f67480i.a(str);
            }
        }

        /* access modifiers changed from: protected */
        public void H(Exception exc) {
            bv.a aVar = f0.this.f67477f;
            if (aVar != null) {
                aVar.g(exc);
            }
        }

        /* access modifiers changed from: protected */
        public void J(byte[] bArr) {
            f0.this.f67474c.l(new ByteBufferList(bArr));
        }

        /* access modifiers changed from: protected */
        public void x(int i11, String str) {
            f0.this.f67473b.close();
        }

        /* access modifiers changed from: protected */
        public void y(String str) {
            if (f0.this.f67478g != null) {
                f0.this.f67478g.a(str);
            }
        }

        /* access modifiers changed from: protected */
        public void z(byte[] bArr) {
            f0.this.y(new ByteBufferList(bArr));
        }
    }

    public f0(b bVar, com.transsion.transfer.androidasync.http.server.d dVar) {
        this(bVar.getSocket());
        String c11 = bVar.getHeaders().c("Sec-WebSocket-Key");
        String w11 = w(c11 + WebSocketProtocol.ACCEPT_MAGIC);
        bVar.getHeaders().c("Origin");
        dVar.c(101);
        dVar.getHeaders().f("Upgrade", "WebSocket");
        dVar.getHeaders().f("Connection", "Upgrade");
        dVar.getHeaders().f("Sec-WebSocket-Accept", w11);
        String c12 = bVar.getHeaders().c("Sec-WebSocket-Protocol");
        if (!TextUtils.isEmpty(c12)) {
            dVar.getHeaders().f("Sec-WebSocket-Protocol", c12);
        }
        dVar.x();
        N(false, false);
    }

    public static void C(j jVar, String... strArr) {
        Headers h11 = jVar.h();
        String encodeToString = Base64.encodeToString(O(UUID.randomUUID()), 2);
        h11.f("Sec-WebSocket-Version", PrepareException.ERROR_WARMUP_DOWNLOAD_EXCEPTION);
        h11.f("Sec-WebSocket-Key", encodeToString);
        h11.f("Sec-WebSocket-Extensions", "x-webkit-deflate-frame");
        h11.f("Connection", "Upgrade");
        h11.f("Upgrade", "websocket");
        if (strArr != null) {
            for (String a11 : strArr) {
                h11.a("Sec-WebSocket-Protocol", a11);
            }
        }
        h11.f("Pragma", "no-cache");
        h11.f(HttpHeaders.CACHE_CONTROL, "no-cache");
        if (TextUtils.isEmpty(jVar.h().c("User-Agent"))) {
            jVar.h().f("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_8_2) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/27.0.1453.15 Safari/537.36");
        }
    }

    public static b0 F(Headers headers, k kVar) {
        String c11;
        String c12;
        boolean z10;
        if (kVar == null || kVar.b() != 101 || !"websocket".equalsIgnoreCase(kVar.e().c("Upgrade")) || (c11 = kVar.e().c("Sec-WebSocket-Accept")) == null || (c12 = headers.c("Sec-WebSocket-Key")) == null) {
            return null;
        }
        if (!c11.equalsIgnoreCase(w(c12 + WebSocketProtocol.ACCEPT_MAGIC).trim())) {
            return null;
        }
        String c13 = headers.c("Sec-WebSocket-Extensions");
        if (c13 == null || !c13.equals("x-webkit-deflate-frame")) {
            z10 = false;
        } else {
            z10 = true;
        }
        f0 f0Var = new f0(kVar.z());
        f0Var.f67475d = kVar.e().c("Sec-WebSocket-Protocol");
        f0Var.N(true, z10);
        return f0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(String str) {
        this.f67474c.l(new ByteBufferList(ByteBuffer.wrap(this.f67476e.G(str))));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(byte[] bArr) {
        this.f67474c.l(new ByteBufferList(this.f67476e.t(bArr)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(String str) {
        this.f67474c.l(new ByteBufferList(this.f67476e.s(str)));
    }

    private void N(boolean z10, boolean z11) {
        a aVar = new a(this.f67473b);
        this.f67476e = aVar;
        aVar.L(z10);
        this.f67476e.K(z11);
        if (this.f67473b.isPaused()) {
            this.f67473b.resume();
        }
    }

    private static byte[] O(UUID uuid) {
        byte[] bArr = new byte[16];
        ByteBuffer.wrap(bArr).asLongBuffer().put(new long[]{uuid.getMostSignificantBits(), uuid.getLeastSignificantBits()});
        return bArr;
    }

    private static String w(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(EncoderUtil.ALGORITHM_SHA_1);
            instance.update(str.getBytes("iso-8859-1"), 0, str.length());
            return Base64.encodeToString(instance.digest(), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void y(ByteBufferList byteBufferList) {
        if (this.f67472a == null) {
            a0.a(this, byteBufferList);
            if (byteBufferList.C() > 0) {
                LinkedList linkedList = new LinkedList();
                this.f67472a = linkedList;
                linkedList.add(byteBufferList);
                return;
            }
            return;
        }
        while (!isPaused()) {
            ByteBufferList byteBufferList2 = (ByteBufferList) this.f67472a.remove();
            a0.a(this, byteBufferList2);
            if (byteBufferList2.C() > 0) {
                this.f67472a.add(0, byteBufferList2);
            }
        }
        if (this.f67472a.size() == 0) {
            this.f67472a = null;
        }
    }

    public void A(String str) {
        a().D(new c0(this, str));
    }

    public void G(b0.b bVar) {
        this.f67480i = bVar;
    }

    public d I() {
        return this.f67479h;
    }

    public void J(b0.c cVar) {
        this.f67478g = cVar;
    }

    public void M(byte[] bArr) {
        a().D(new d0(this, bArr));
    }

    public AsyncServer a() {
        return this.f67473b.a();
    }

    public void close() {
        this.f67473b.close();
    }

    public void d() {
        this.f67473b.d();
    }

    public bv.j i() {
        return this.f67474c.i();
    }

    public boolean isOpen() {
        return this.f67473b.isOpen();
    }

    public boolean isPaused() {
        return this.f67473b.isPaused();
    }

    public void l(ByteBufferList byteBufferList) {
        M(byteBufferList.l());
    }

    public void o(bv.j jVar) {
        this.f67474c.o(jVar);
    }

    public void p(bv.a aVar) {
        this.f67473b.p(aVar);
    }

    public void pause() {
        this.f67473b.pause();
    }

    public void resume() {
        this.f67473b.resume();
    }

    public void s(bv.a aVar) {
        this.f67477f = aVar;
    }

    public void send(String str) {
        a().D(new e0(this, str));
    }

    public void t(d dVar) {
        this.f67479h = dVar;
    }

    public String v() {
        return null;
    }

    public f0(j jVar) {
        this.f67473b = jVar;
        this.f67474c = new n(jVar);
    }
}
