package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.v;
import java.io.IOException;

/* compiled from: source */
public class v extends a0 {

    /* compiled from: source */
    class a implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bv.a f67655a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f67656b;

        a(bv.a aVar, n nVar) {
            this.f67655a = aVar;
            this.f67656b = nVar;
        }

        public void g(Exception exc) {
            a0.b(this.f67655a, exc);
            n nVar = this.f67656b;
            if (nVar != null) {
                nVar.g(false);
                this.f67656b.q(0);
            }
        }
    }

    /* compiled from: source */
    class b implements v.a {

        /* renamed from: a  reason: collision with root package name */
        Headers f67658a = new Headers();

        /* renamed from: b  reason: collision with root package name */
        String f67659b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.c f67660c;

        b(g.c cVar) {
            this.f67660c = cVar;
        }

        public void a(String str) {
            String str2;
            p pVar;
            try {
                String trim = str.trim();
                if (this.f67659b == null) {
                    this.f67659b = trim;
                } else if (!TextUtils.isEmpty(trim)) {
                    this.f67658a.b(trim);
                } else {
                    String[] split = this.f67659b.split(" ", 3);
                    if (split.length >= 2) {
                        this.f67660c.f67492g.y(this.f67658a);
                        String str3 = split[0];
                        this.f67660c.f67492g.k(str3);
                        this.f67660c.f67492g.c(Integer.parseInt(split[1]));
                        g.i iVar = this.f67660c.f67492g;
                        if (split.length == 3) {
                            str2 = split[2];
                        } else {
                            str2 = "";
                        }
                        iVar.u(str2);
                        this.f67660c.f67494i.g((Exception) null);
                        j socket = this.f67660c.f67492g.socket();
                        if (socket != null) {
                            if (!this.f67660c.f67496b.q()) {
                                pVar = HttpUtil.EndEmitter.P(socket.a(), (Exception) null);
                            } else if (v.i(this.f67660c.f67492g.b())) {
                                pVar = HttpUtil.EndEmitter.P(socket.a(), (Exception) null);
                            } else {
                                pVar = HttpUtil.c(socket, Protocol.get(str3), this.f67658a, false);
                            }
                            this.f67660c.f67492g.m(pVar);
                            return;
                        }
                        return;
                    }
                    throw new Exception(new IOException("Not HTTP"));
                }
            } catch (Exception e11) {
                this.f67660c.f67494i.g(e11);
            }
        }
    }

    static boolean i(int i11) {
        if ((i11 >= 100 && i11 <= 199) || i11 == 204 || i11 == 304) {
            return true;
        }
        return false;
    }

    public void c(g.f fVar) {
        Protocol protocol = Protocol.get(fVar.f67489e);
        if ((protocol == null || protocol == Protocol.HTTP_1_0 || protocol == Protocol.HTTP_1_1) && (fVar.f67492g.H() instanceof ev.a)) {
            fVar.f67492g.H().d();
        }
    }

    public boolean f(g.c cVar) {
        n nVar;
        s sVar;
        Protocol protocol = Protocol.get(cVar.f67489e);
        if (protocol != null && protocol != Protocol.HTTP_1_0 && protocol != Protocol.HTTP_1_1) {
            return super.f(cVar);
        }
        j jVar = cVar.f67496b;
        cv.a e11 = jVar.e();
        if (e11 != null) {
            if (e11.length() >= 0) {
                jVar.h().f(HttpHeaders.CONTENT_LENGTH, String.valueOf(e11.length()));
                cVar.f67492g.f(cVar.f67491f);
            } else if ("close".equals(jVar.h().c("Connection"))) {
                cVar.f67492g.f(cVar.f67491f);
            } else {
                jVar.h().f("Transfer-Encoding", "Chunked");
                cVar.f67492g.f(new ev.a(cVar.f67491f));
            }
        }
        String g11 = jVar.h().g(jVar.n().toString());
        byte[] bytes = g11.getBytes();
        if (e11 == null || e11.length() < 0 || e11.length() + bytes.length >= 1024) {
            nVar = null;
            sVar = cVar.f67491f;
        } else {
            n nVar2 = new n(cVar.f67492g.H());
            nVar2.g(true);
            cVar.f67492g.f(nVar2);
            nVar = nVar2;
            sVar = nVar2;
        }
        jVar.u("\n" + g11);
        a0.h(sVar, bytes, new a(cVar.f67493h, nVar));
        b bVar = new b(cVar);
        com.transsion.transfer.androidasync.v vVar = new com.transsion.transfer.androidasync.v();
        cVar.f67491f.t(vVar);
        vVar.a(bVar);
        return true;
    }
}
