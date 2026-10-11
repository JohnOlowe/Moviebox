package com.transsion.transfer.impl.server.service;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import cv.f;
import iv.c;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class NotifyFileFinishService implements q {

    /* renamed from: d  reason: collision with root package name */
    public static final a f67923d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private static final String f67924e;

    /* renamed from: a  reason: collision with root package name */
    private final g f67925a;

    /* renamed from: b  reason: collision with root package name */
    private i f67926b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f67927c = LazyKt.b(new f());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String name = NotifyFileFinishService.class.getName();
        f67924e = "Transfer-" + name;
    }

    public NotifyFileFinishService(g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67925a = gVar;
        this.f67926b = iVar;
    }

    private final Gson c() {
        return (Gson) this.f67927c.getValue();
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
                List<String> list = (List) c().fromJson(str, new NotifyFileFinishService$onRequest$array$1().getType());
                if (list != null) {
                    for (String file : list) {
                        File file2 = new File(file);
                        if (file2.exists()) {
                            i iVar = this.f67926b;
                            String absolutePath = file2.getAbsolutePath();
                            Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                            iVar.K(str3, absolutePath, TaskState.FINISH, file2.length(), file2.length());
                        }
                    }
                }
                String a11 = c.f74098d.a(0, "noitfy server success", "");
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
