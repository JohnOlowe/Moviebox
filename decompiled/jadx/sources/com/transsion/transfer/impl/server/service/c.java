package com.transsion.transfer.impl.server.service;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import iv.c;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c implements q {

    /* renamed from: c  reason: collision with root package name */
    public static final a f67942c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private static final String f67943d;

    /* renamed from: a  reason: collision with root package name */
    private final g f67944a;

    /* renamed from: b  reason: collision with root package name */
    private i f67945b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String name = c.class.getName();
        f67943d = "Transfer-" + name;
    }

    public c(g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67944a = gVar;
        this.f67945b = iVar;
    }

    public void b(b bVar, d dVar) {
        Headers headers;
        try {
            c.a aVar = iv.c.f74098d;
            if (bVar != null) {
                headers = bVar.getHeaders();
            } else {
                headers = null;
            }
            Triple c11 = aVar.c(headers);
            String str = (String) c11.getFirst();
            int intValue = ((Number) c11.getSecond()).intValue();
            String str2 = (String) c11.getThird();
            if (intValue >= 1) {
                String a11 = aVar.a(0, "noitfy client close success", "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("createResponseJsonObj: ");
                sb2.append(a11);
                if (dVar != null) {
                    dVar.send(a11);
                }
                this.f67945b.p(str2);
            } else if (dVar != null) {
                dVar.send(aVar.a(-1, "protocol version compatible error", ""));
            }
        } catch (Exception e11) {
            if (dVar != null) {
                c.a aVar2 = iv.c.f74098d;
                String message = e11.getMessage();
                dVar.send(aVar2.a(500, "server error:" + message, ""));
            }
        }
    }
}
