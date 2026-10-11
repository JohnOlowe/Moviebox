package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.therouter.TheRouter;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.c;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class UserProfileViewModel extends t0 {

    /* renamed from: l  reason: collision with root package name */
    public static final a f69419l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69420a = LazyKt.b(new c());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69421b = LazyKt.b(new d());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69422c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private final b0 f69423d;

    /* renamed from: e  reason: collision with root package name */
    private final LiveData f69424e;

    /* renamed from: f  reason: collision with root package name */
    private final b0 f69425f;

    /* renamed from: g  reason: collision with root package name */
    private final LiveData f69426g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f69427h;

    /* renamed from: i  reason: collision with root package name */
    private final LiveData f69428i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final b0 f69429j;

    /* renamed from: k  reason: collision with root package name */
    private final LiveData f69430k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public UserProfileViewModel() {
        b0 b0Var = new b0();
        this.f69423d = b0Var;
        this.f69424e = b0Var;
        b0 b0Var2 = new b0(Boolean.FALSE);
        this.f69425f = b0Var2;
        this.f69426g = b0Var2;
        b0 b0Var3 = new b0();
        this.f69427h = b0Var3;
        this.f69428i = b0Var3;
        b0 b0Var4 = new b0();
        this.f69429j = b0Var4;
        this.f69430k = b0Var4;
    }

    private final ILoginApi k() {
        return (ILoginApi) this.f69420a.getValue();
    }

    /* access modifiers changed from: private */
    public final b l() {
        return (b) this.f69422c.getValue();
    }

    /* access modifiers changed from: private */
    public final c m() {
        return (c) this.f69421b.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi r() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final b s() {
        return (b) zg.c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final c t() {
        return (c) zg.c.f2522e.a().h(c.class);
    }

    public final void i(String str) {
        Intrinsics.h(str, "targetUID");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UserProfileViewModel$fetchSubscriptionStatus$1(this, str, (Continuation<? super UserProfileViewModel$fetchSubscriptionStatus$1>) null), 3, (Object) null);
    }

    public final void j(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UserProfileViewModel$fetchUserProfileV3$1(this, str, (Continuation<? super UserProfileViewModel$fetchUserProfileV3$1>) null), 3, (Object) null);
    }

    public final LiveData n() {
        return this.f69428i;
    }

    public final LiveData o() {
        return this.f69430k;
    }

    public final void p(String str) {
        String str2;
        boolean z10;
        UserInfo i11;
        String userId;
        this.f69423d.q(str);
        ILoginApi k11 = k();
        if (k11 == null || (i11 = k11.i()) == null || (userId = i11.getUserId()) == null) {
            str2 = null;
        } else {
            str2 = userId.toString();
        }
        if (str == null || StringsKt.q0(str) || Intrinsics.c(str, str2)) {
            z10 = true;
        } else {
            z10 = false;
        }
        lg.a.f27369a.c("UserProfileVM", "initProfile target=" + str + ", current=" + str2 + ", isSelf=" + z10, false);
        this.f69425f.q(Boolean.valueOf(z10));
        j(str);
        if (z10 || str == null || StringsKt.q0(str)) {
            this.f69427h.q((Object) null);
        } else {
            i(str);
        }
    }

    public final LiveData q() {
        return this.f69426g;
    }

    public final void u(String str, boolean z10) {
        Intrinsics.h(str, "targetUID");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UserProfileViewModel$toggleSubscription$1(str, z10, this, (Continuation<? super UserProfileViewModel$toggleSubscription$1>) null), 3, (Object) null);
    }
}
