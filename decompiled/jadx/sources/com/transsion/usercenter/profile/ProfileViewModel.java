package com.transsion.usercenter.profile;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.bean.ProfileEntranceInfo;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lz.f;
import lz.h;

/* compiled from: source */
public final class ProfileViewModel extends androidx.lifecycle.b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f2144b = LazyKt.b(new m0());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f2145c = LazyKt.b(new n0());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f2146d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f2147e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f2148f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f2149g;

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ProfileViewModel f69210d;

        a(ProfileViewModel profileViewModel) {
            this.f69210d = profileViewModel;
        }

        public void a(String str, String str2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fetchEntrance: error:");
            sb2.append(str2);
            this.f69210d.l().q((Object) null);
        }

        /* renamed from: e */
        public void c(ProfileEntranceInfo profileEntranceInfo) {
            super.c(profileEntranceInfo);
            this.f69210d.l().q(profileEntranceInfo);
        }
    }

    /* compiled from: source */
    static final class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f69211a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ProfileViewModel f69212b;

        b(String str, ProfileViewModel profileViewModel) {
            this.f69211a = str;
            this.f69212b = profileViewModel;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x002b, code lost:
            if (kotlin.jvm.internal.Intrinsics.c(r0, r2) != false) goto L_0x002d;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final io.reactivex.rxjava3.core.m apply(java.lang.Throwable r4) {
            /*
                r3 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.h(r4, r0)
                java.lang.String r0 = r3.f69211a
                r1 = 0
                if (r0 == 0) goto L_0x002d
                int r0 = r0.length()
                if (r0 != 0) goto L_0x0011
                goto L_0x002d
            L_0x0011:
                java.lang.String r0 = r3.f69211a
                com.transsion.usercenter.profile.ProfileViewModel r2 = r3.f69212b
                com.transsnet.loginapi.ILoginApi r2 = r2.n()
                if (r2 == 0) goto L_0x0026
                com.transsnet.loginapi.bean.UserInfo r2 = r2.i()
                if (r2 == 0) goto L_0x0026
                java.lang.String r2 = r2.getUserId()
                goto L_0x0027
            L_0x0026:
                r2 = r1
            L_0x0027:
                boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
                if (r0 == 0) goto L_0x0060
            L_0x002d:
                com.transsion.usercenter.profile.e0 r0 = com.transsion.usercenter.profile.e0.f69239a
                com.tencent.mmkv.MMKV r0 = r0.b()
                java.lang.String r2 = "PROFILE_JSON"
                java.lang.String r0 = r0.getString(r2, r1)
                if (r0 == 0) goto L_0x0060
                int r1 = r0.length()
                if (r1 != 0) goto L_0x0042
                goto L_0x0060
            L_0x0042:
                java.lang.Class<com.transsion.usercenter.profile.bean.ProfileInfo> r1 = com.transsion.usercenter.profile.bean.ProfileInfo.class
                java.lang.Object r0 = com.blankj.utilcode.util.o.d(r0, r1)     // Catch:{ Exception -> 0x005c }
                com.transsion.usercenter.profile.bean.ProfileInfo r0 = (com.transsion.usercenter.profile.bean.ProfileInfo) r0     // Catch:{ Exception -> 0x005c }
                com.tn.lib.net.bean.BaseDto r1 = new com.tn.lib.net.bean.BaseDto     // Catch:{ Exception -> 0x005c }
                r1.<init>()     // Catch:{ Exception -> 0x005c }
                java.lang.String r2 = "0"
                r1.setCode(r2)     // Catch:{ Exception -> 0x005c }
                r1.setData(r0)     // Catch:{ Exception -> 0x005c }
                io.reactivex.rxjava3.core.j r4 = io.reactivex.rxjava3.core.j.t(r1)     // Catch:{ Exception -> 0x005c }
                return r4
            L_0x005c:
                r0 = move-exception
                r0.printStackTrace()
            L_0x0060:
                io.reactivex.rxjava3.core.j r4 = io.reactivex.rxjava3.core.j.l(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.ProfileViewModel.b.apply(java.lang.Throwable):io.reactivex.rxjava3.core.m");
        }
    }

    /* compiled from: source */
    static final class c implements f {

        /* renamed from: a  reason: collision with root package name */
        public static final c f69213a = new c();

        c() {
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            Intrinsics.h(baseDto, "it");
            ProfileInfo profileInfo = (ProfileInfo) baseDto.getData();
            if (profileInfo != null) {
                e0.f69239a.b().putString("PROFILE_JSON", o.j(profileInfo));
            }
        }
    }

    /* compiled from: source */
    public static final class d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ProfileViewModel f69214d;

        d(ProfileViewModel profileViewModel) {
            this.f69214d = profileViewModel;
        }

        public void a(String str, String str2) {
            this.f69214d.f2146d.q((Object) null);
        }

        /* renamed from: e */
        public void c(ProfileInfo profileInfo) {
            super.c(profileInfo);
            this.f69214d.f2146d.q(profileInfo);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f69214d.f2149g = cVar;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfileViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final ILoginApi n() {
        return (ILoginApi) this.f2144b.getValue();
    }

    private final b o() {
        return (b) this.f2145c.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi q() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final b r() {
        return (b) zg.c.f2522e.a().h(b.class);
    }

    public final void i() {
        b.a.g(o(), (String) null, 1, (Object) null).v(qz.a.c()).f(sg.d.f27513a.c()).subscribe(new a(this));
    }

    public final void j() {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ProfileViewModel$fetchLatestDownloadList$1(this, (Continuation<? super ProfileViewModel$fetchLatestDownloadList$1>) null), 3, (Object) null);
    }

    public final void k(String str) {
        String str2;
        io.reactivex.rxjava3.disposables.c cVar;
        io.reactivex.rxjava3.disposables.c cVar2 = this.f2149g;
        if (!(cVar2 == null || cVar2.isDisposed() || (cVar = this.f2149g) == null)) {
            cVar.dispose();
        }
        b o11 = o();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        b.a.h(o11, str2, (String) null, 2, (Object) null).v(qz.a.c()).x(new b(str, this)).h(c.f69213a).f(sg.d.f27513a.c()).subscribe(new d(this));
    }

    public final b0 l() {
        return this.f2148f;
    }

    public final LiveData m() {
        return this.f2147e;
    }

    public final LiveData p() {
        return this.f2146d;
    }
}
