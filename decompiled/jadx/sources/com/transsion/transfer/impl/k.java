package com.transsion.transfer.impl;

import android.app.Application;
import android.os.Build;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import iv.h;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends androidx.lifecycle.b {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f67891b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f67892c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final jv.b f67893d = new jv.b();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final jv.b f67894e = new jv.b();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f67895f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public g f67896g;

    /* renamed from: h  reason: collision with root package name */
    private final g f67897h = new b(this);

    /* renamed from: i  reason: collision with root package name */
    private final Function4 f67898i = new a(this);

    /* renamed from: j  reason: collision with root package name */
    private final c f67899j = new c(this);

    /* compiled from: source */
    public static final class a implements Function4 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f67900a;

        a(k kVar) {
            this.f67900a = kVar;
        }

        public void a(String str, String str2, boolean z10, String str3) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(str2, "transferId");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("invoke: clientIp:");
            sb2.append(str);
            sb2.append(", transferId:");
            sb2.append(str2);
            sb2.append(", isConnect:");
            sb2.append(z10);
            this.f67900a.f67891b.n(new Pair(str, Boolean.valueOf(z10)));
            if (!z10) {
                kv.b.f75613a.s(str3, this.f67900a.t());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (String) obj4);
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class b implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f67901a;

        b(k kVar) {
            this.f67901a = kVar;
        }

        public void a(String str, String str2) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(str2, "clientDeviceName");
            this.f67901a.f67892c.n(str2);
            g g11 = this.f67901a.f67896g;
            if (g11 != null) {
                g11.a(str, str2);
            }
        }

        public String b() {
            return this.f67901a.q();
        }
    }

    /* compiled from: source */
    public static final class c implements i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f67902a;

        c(k kVar) {
            this.f67902a = kVar;
        }

        public void K(String str, String str2, TaskState taskState, long j11, long j12) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(str2, "remoteFilePath");
            Intrinsics.h(taskState, "state");
            this.f67902a.f67893d.n(new Triple(str, str2, new Triple(taskState, Long.valueOf(j11), Long.valueOf(j12))));
        }

        public void d(String str) {
            Intrinsics.h(str, "clientIp");
            this.f67902a.f67895f.n(str);
        }

        public void h(String str, String str2, long j11, long j12) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(str2, "remoteFilePath");
            this.f67902a.f67893d.n(new Triple(str, str2, new Triple(TaskState.TRANSFERRING, Long.valueOf(j11), Long.valueOf(j12))));
        }

        public void m(String str) {
            Intrinsics.h(str, "clientIp");
        }

        public void n(String str, List list) {
            Intrinsics.h(str, "clientIp");
            Intrinsics.h(list, "files");
            this.f67902a.f67894e.n(new Pair(str, list));
        }

        public void p(String str) {
            Intrinsics.h(str, "clientIp");
            this.f67902a.f67891b.n(new Pair(str, Boolean.FALSE));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final String q() {
        String str = Build.MODEL;
        Intrinsics.g(str, "MODEL");
        return str;
    }

    public final void A() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        b11.open();
        kv.b.f75613a.r();
    }

    public final void B(g gVar) {
        this.f67896g = gVar;
    }

    public final void C() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        b11.d();
    }

    public final boolean j() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        return !b11.c().isEmpty();
    }

    public final LiveData k() {
        return this.f67892c;
    }

    public final List l() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        return b11.c();
    }

    public final List m() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        return b11.i();
    }

    public final LiveData n() {
        return this.f67895f;
    }

    public final LiveData o() {
        return this.f67891b;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        h.a aVar = h.f74115s;
        aVar.b(b()).g(this.f67899j);
        aVar.b(b()).h(this.f67898i);
        aVar.b(b()).e((g) null);
    }

    public final String p() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
        List i11 = b11.i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getCurClientName: getCurClientName:");
        sb2.append(i11);
        if (!i11.isEmpty()) {
            return (String) i11.get(0);
        }
        return null;
    }

    public final Function4 r() {
        return this.f67898i;
    }

    public final int s() {
        return mv.b.f76017a.f().size();
    }

    public final String t() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.b(this.f67898i);
        return b11.j();
    }

    public final LiveData u() {
        return this.f67894e;
    }

    public final LiveData v() {
        return this.f67893d;
    }

    public final int w() {
        mv.b bVar = mv.b.f76017a;
        return bVar.g().size() + bVar.h().size();
    }

    public final void x() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.a(this.f67899j);
        b11.b(this.f67898i);
    }

    public final boolean y() {
        h b11 = h.f74115s.b(b());
        b11.e(this.f67897h);
        b11.b(this.f67898i);
        return b11.isRunning();
    }

    public final void z(int i11) {
        h.a aVar = h.f74115s;
        List c11 = aVar.b(b()).c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("notifyClientCMD: clientIps:");
        sb2.append(c11);
        if (!c11.isEmpty()) {
            h b11 = aVar.b(b());
            b11.e(this.f67897h);
            b11.a(this.f67899j);
            b11.b(this.f67898i);
            b11.f((String) c11.get(0), i11);
        }
    }
}
