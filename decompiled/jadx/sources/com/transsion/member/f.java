package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import sg.d;
import vm.a;
import zg.c;

/* compiled from: source */
public final class f extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55470b = LazyKt.b(new e());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f55471c = new b0();

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f f55472d;

        a(f fVar) {
            this.f55472d = fVar;
        }

        public void a(String str, String str2) {
            this.f55472d.f55471c.q((Object) null);
        }

        /* renamed from: e */
        public void c(MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes) {
            super.c(memberTaskSubmitCheckInRes);
            this.f55472d.f55471c.q(memberTaskSubmitCheckInRes);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final vm.a g() {
        return (vm.a) this.f55470b.getValue();
    }

    /* access modifiers changed from: private */
    public static final vm.a h() {
        return (vm.a) c.f2522e.a().h(vm.a.class);
    }

    public final void e() {
        a.C0729a.m(g(), (String) null, (RequestBody) null, 3, (Object) null).f(d.f27513a.c()).subscribe(new a(this));
    }

    public final LiveData f() {
        return this.f55471c;
    }
}
