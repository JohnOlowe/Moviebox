package com.transsion.transfer.impl.server.service;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import iv.c;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b implements q {

    /* renamed from: c  reason: collision with root package name */
    public static final a f67938c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final String f67939d;

    /* renamed from: a  reason: collision with root package name */
    private final g f67940a;

    /* renamed from: b  reason: collision with root package name */
    private i f67941b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return b.f67939d;
        }

        private a() {
        }
    }

    static {
        String name = b.class.getName();
        f67939d = "Transfer-" + name;
    }

    public b(g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67940a = gVar;
        this.f67941b = iVar;
    }

    public void b(com.transsion.transfer.androidasync.http.server.b bVar, d dVar) {
        Headers headers;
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
            List<FileData> d11 = mv.b.f76017a.d();
            String a11 = aVar.a(0, "", d11);
            for (FileData fileRemotePath : d11) {
                String fileRemotePath2 = fileRemotePath.getFileRemotePath();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onRequest: ");
                sb2.append(fileRemotePath2);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("createResponseJsonObj: ");
            sb3.append(a11);
            if (dVar != null) {
                dVar.send(a11);
            }
            this.f67941b.n(str2, d11);
        } else if (dVar != null) {
            dVar.send(aVar.a(-1, "protocol version compatible error", ""));
        }
    }
}
