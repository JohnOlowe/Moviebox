package com.transsion.transfer.impl.server.service;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import cv.f;
import iv.c;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class NotifyFileErrorService implements q {

    /* renamed from: d  reason: collision with root package name */
    public static final a f67918d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private static final String f67919e;

    /* renamed from: a  reason: collision with root package name */
    private final g f67920a;

    /* renamed from: b  reason: collision with root package name */
    private i f67921b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f67922c = LazyKt.b(new e());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String name = NotifyFileErrorService.class.getName();
        f67919e = "Transfer-" + name;
    }

    public NotifyFileErrorService(g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67920a = gVar;
        this.f67921b = iVar;
    }

    private final Gson c() {
        return (Gson) this.f67922c.getValue();
    }

    /* access modifiers changed from: private */
    public static final Gson d() {
        return new Gson();
    }

    public void b(b bVar, d dVar) {
        Headers headers;
        f fVar;
        try {
            c.a aVar = c.f74098d;
            String str = null;
            if (bVar != null) {
                headers = bVar.getHeaders();
            } else {
                headers = null;
            }
            Triple c11 = aVar.c(headers);
            String str2 = (String) c11.getFirst();
            int intValue = ((Number) c11.getSecond()).intValue();
            String str3 = (String) c11.getThird();
            if (intValue >= 1) {
                if (bVar != null) {
                    fVar = (f) bVar.D();
                } else {
                    fVar = null;
                }
                if (!(fVar instanceof f)) {
                    fVar = null;
                }
                if (fVar != null) {
                    str = fVar.a();
                }
                List<Pair> list = (List) c().fromJson(str, new NotifyFileErrorService$onRequest$data$1().getType());
                Intrinsics.e(list);
                for (Pair pair : list) {
                    this.f67921b.K(str3, (String) pair.getFirst(), FileData.Companion.b(((Number) pair.getSecond()).intValue()), 0, 0);
                }
                String a11 = c.f74098d.a(0, "notify File Task change", "");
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
                dVar.send(c.f74098d.a(500, "server error:" + e11.getMessage(), ""));
            }
        }
    }
}
