package com.transsion.transfer.impl.server.service;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.i;
import iv.c;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g implements q {

    /* renamed from: c  reason: collision with root package name */
    public static final a f67950c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private static final String f67951d;

    /* renamed from: a  reason: collision with root package name */
    private final com.transsion.transfer.impl.g f67952a;

    /* renamed from: b  reason: collision with root package name */
    private i f67953b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String name = g.class.getName();
        f67951d = "Transfer-" + name;
    }

    public g(com.transsion.transfer.impl.g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67952a = gVar;
        this.f67953b = iVar;
    }

    public void b(b bVar, d dVar) {
        Headers headers;
        try {
            c.a aVar = c.f74098d;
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
                this.f67953b.m(str2);
                String a11 = aVar.a(0, "noitfy server task finish success", "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("createResponseJsonObj: ");
                sb2.append(a11);
                if (dVar != null) {
                    dVar.send(a11);
                }
            } else if (dVar != null) {
                dVar.send(aVar.a(-1, "protocol version compatible error", ""));
            }
        } catch (Exception e11) {
            if (dVar != null) {
                c.a aVar2 = c.f74098d;
                String message = e11.getMessage();
                dVar.send(aVar2.a(500, "server error:" + message, ""));
            }
        }
    }
}
