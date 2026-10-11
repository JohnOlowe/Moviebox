package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.member.bean.request.MemberPromoCodeReq;
import com.transsion.member.bean.request.MemberPromoCodeRes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import sg.d;
import vm.a;
import zg.c;

/* compiled from: source */
public final class n0 extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55508b = LazyKt.b(new m0());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f55509c = new b0();

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ n0 f55510d;

        a(n0 n0Var) {
            this.f55510d = n0Var;
        }

        public void a(String str, String str2) {
            this.f55510d.f55509c.q(new y0(false, str, str2, (MemberPromoCodeRes) null));
        }

        /* renamed from: e */
        public void c(MemberPromoCodeRes memberPromoCodeRes) {
            super.c(memberPromoCodeRes);
            this.f55510d.f55509c.q(new y0(true, (String) null, (String) null, memberPromoCodeRes));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n0(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final vm.a f() {
        return (vm.a) this.f55508b.getValue();
    }

    /* access modifiers changed from: private */
    public static final vm.a g() {
        return (vm.a) c.f2522e.a().h(vm.a.class);
    }

    public final LiveData e() {
        return this.f55509c;
    }

    public final void h(String str) {
        Intrinsics.h(str, "code");
        a.C0729a.l(f(), (String) null, new MemberPromoCodeReq(str), 1, (Object) null).f(d.f27513a.c()).subscribe(new a(this));
    }
}
