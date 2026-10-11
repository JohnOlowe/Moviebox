package com.transsion.member;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zm.e;
import zm.j;

/* compiled from: source */
public final class ObserveLoginAction implements dz.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1963c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f1964d = 8;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final ObserveLoginAction f1965e = new ObserveLoginAction();

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f1966a = LazyKt.b(new w0());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f1967b = new CopyOnWriteArrayList();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ObserveLoginAction a() {
            return ObserveLoginAction.f1965e;
        }

        private a() {
        }
    }

    private ObserveLoginAction() {
    }

    private final void f() {
        a aVar = a.f55325a;
        String g11 = g();
        aVar.c(g11 + " --> addLoginListener() --> 设置用户登录状态监听");
        ILoginApi h11 = h();
        if (h11 != null) {
            h11.g(this);
        }
    }

    private final String g() {
        String simpleName = ObserveLoginAction.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final ILoginApi h() {
        return (ILoginApi) this.f1966a.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi k() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit l(ObserveLoginAction observeLoginAction) {
        observeLoginAction.m();
        return Unit.f74408a;
    }

    private final void m() {
        a aVar = a.f55325a;
        String g11 = g();
        aVar.a(g11 + " --> onLogin() --> 监听到用户登录行为 --> 获取会员权益 --> refresh() --> 刷新UI");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ObserveLoginAction$refresh$1(this, (Continuation<? super ObserveLoginAction$refresh$1>) null), 3, (Object) null);
    }

    public final void e(e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f1967b.add(eVar);
    }

    public final void i() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ObserveLoginAction$getMemberSuccess$1(this, (Continuation<? super ObserveLoginAction$getMemberSuccess$1>) null), 3, (Object) null);
    }

    public final void j() {
        f1965e.f();
    }

    public final void n(e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f1967b.remove(eVar);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        a aVar = a.f55325a;
        String g11 = g();
        aVar.a(g11 + " --> onLogin() --> 监听到用户登录行为 --> 获取会员权益");
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.C(new x0(this));
        }
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            iPremiumApi.g((j) null);
        }
    }

    public void onLogout() {
        a.C0800a.b(this);
        a aVar = a.f55325a;
        String g11 = g();
        aVar.a(g11 + " --> onLogout() --> 监听到用户登出行为 --> 获取会员权益");
        c0.f1968a.b().putBoolean("kv_is_skip_ad", false);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }
}
