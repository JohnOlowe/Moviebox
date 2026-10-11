package com.transsnet.login;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import az.a;
import bh.a;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.R$layout;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.mvel2.ast.ASTNode;
import uh.b;

/* compiled from: source */
public final class r implements ILoginApi {

    /* renamed from: g  reason: collision with root package name */
    public static final a f2311g = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final Lazy f2312h = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new o());

    /* renamed from: a  reason: collision with root package name */
    private Context f2313a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f2314b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private volatile UserInfo f2315c = I("create");

    /* renamed from: d  reason: collision with root package name */
    private final List f2316d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f2317e = LazyKt.b(new m());

    /* renamed from: f  reason: collision with root package name */
    private final String f2318f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ILoginApi a() {
            return (ILoginApi) r.f2312h.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f72501a;

        b(r rVar) {
            this.f72501a = rVar;
        }

        /* renamed from: a */
        public final BaseDto apply(BaseDto baseDto) {
            String str;
            String userId;
            Intrinsics.h(baseDto, "response");
            UserInfo v11 = this.f72501a.D("fetchUserInfo");
            UserInfo userInfo = (UserInfo) baseDto.getData();
            if (userInfo != null) {
                if (v11 != null) {
                    str = v11.getToken();
                } else {
                    str = null;
                }
                userInfo.setToken(str);
                if (v11 != null && ((userId = userInfo.getUserId()) == null || userId.length() == 0 || Intrinsics.c(userInfo.getUserId(), v11.getUserId()))) {
                    String userId2 = userInfo.getUserId();
                    if (userId2 == null) {
                        userId2 = v11.getUserId();
                    }
                    userInfo.setUserId(userId2);
                    userInfo.setUserType(v11.getUserType());
                }
            }
            return baseDto;
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f72502d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ r f72503e;

        c(String str, r rVar) {
            this.f72502d = str;
            this.f72503e = rVar;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            String str3 = this.f72502d;
            int y10 = this.f72503e.G();
            aVar.i("LoginProvider", "fetchUserInfo failed code=" + str + ", message=" + str2 + ", requestUserId=" + str3 + ", instance=" + y10, true);
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            if (userInfo == null) {
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f72502d;
                int y10 = this.f72503e.G();
                aVar.x("LoginProvider", "fetchUserInfo returned null, keep current user, requestUserId=" + str + ", instance=" + y10, true);
                return;
            }
            this.f72503e.T(userInfo);
        }
    }

    /* compiled from: source */
    static final class d implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final d f72504a = new d();

        d() {
        }

        /* renamed from: a */
        public final RequestBody apply(String str) {
            Intrinsics.h(str, "it");
            JsonObject jsonObject = new JsonObject();
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class e implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f72505a;

        e(r rVar) {
            this.f72505a = rVar;
        }

        /* renamed from: a */
        public final m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return this.f72505a.E().h(vg.a.f27554a.a(), requestBody);
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ r f72506d;

        f(r rVar) {
            this.f72506d = rVar;
        }

        public void a(String str, String str2) {
            r rVar = this.f72506d;
            rVar.M("logout_request_failed code=" + str);
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            this.f72506d.M("logout_request_success");
            if (userInfo != null) {
                this.f72506d.O(userInfo);
            }
        }
    }

    public r() {
        S(this.f2315c);
        K(this, "created", (UserInfo) null, 2, (Object) null);
        this.f2318f = "X-User";
    }

    private final WeakReference C(dz.a aVar) {
        for (WeakReference weakReference : this.f2316d) {
            dz.a aVar2 = (dz.a) weakReference.get();
            if (aVar2 != null && aVar2 == aVar) {
                return weakReference;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final UserInfo D(String str) {
        UserInfo userInfo;
        UserInfo userInfo2 = this.f2315c;
        if (userInfo2 != null) {
            return userInfo2;
        }
        synchronized (this.f2314b) {
            userInfo = this.f2315c;
            if (userInfo == null) {
                userInfo = I(str);
                if (userInfo != null) {
                    this.f2315c = userInfo;
                    S(userInfo);
                    a.C0299a aVar = lg.a.f27369a;
                    int G = G();
                    String V = V(userInfo);
                    String name = Thread.currentThread().getName();
                    aVar.x("LoginProvider", "restore memory from MMKV source=" + str + ", instance=" + G + ", user=" + V + ", thread=" + name, true);
                } else {
                    userInfo = null;
                }
            }
        }
        return userInfo;
    }

    /* access modifiers changed from: private */
    public final az.a E() {
        return (az.a) this.f2317e.getValue();
    }

    /* access modifiers changed from: private */
    public static final az.a F() {
        return (az.a) zg.c.f2522e.a().h(az.a.class);
    }

    /* access modifiers changed from: private */
    public final int G() {
        return System.identityHashCode(this);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi H() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsnet.loginapi.bean.UserInfo I(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = ""
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x002d }
            vy.d r2 = vy.d.f2513a     // Catch:{ all -> 0x002d }
            com.tencent.mmkv.MMKV r2 = r2.b()     // Catch:{ all -> 0x002d }
            java.lang.String r3 = "login_user"
            java.lang.String r2 = r2.getString(r3, r0)     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r0 = r2
        L_0x0015:
            boolean r2 = kotlin.text.StringsKt.q0(r0)     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x002f
            java.lang.String r2 = "null"
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r0, r2)     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x0024
            goto L_0x002f
        L_0x0024:
            java.lang.Class<com.transsnet.loginapi.bean.UserInfo> r2 = com.transsnet.loginapi.bean.UserInfo.class
            java.lang.Object r0 = com.blankj.utilcode.util.o.d(r0, r2)     // Catch:{ all -> 0x002d }
            com.transsnet.loginapi.bean.UserInfo r0 = (com.transsnet.loginapi.bean.UserInfo) r0     // Catch:{ all -> 0x002d }
            goto L_0x0030
        L_0x002d:
            r0 = move-exception
            goto L_0x0035
        L_0x002f:
            r0 = r1
        L_0x0030:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x002d }
            goto L_0x003f
        L_0x0035:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x003f:
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r2 == 0) goto L_0x007a
            lg.a$a r3 = lg.a.f27369a
            int r4 = r8.G()
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "loadUserInfo failed source="
            r6.append(r7)
            r6.append(r9)
            java.lang.String r9 = ", instance="
            r6.append(r9)
            r6.append(r4)
            java.lang.String r9 = ", thread="
            r6.append(r9)
            r6.append(r5)
            java.lang.String r9 = r6.toString()
            r4 = 1
            java.lang.String r5 = "LoginProvider"
            r3.h(r5, r9, r2, r4)
        L_0x007a:
            boolean r9 = kotlin.Result.m7isFailureimpl(r0)
            if (r9 == 0) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            r1 = r0
        L_0x0082:
            com.transsnet.loginapi.bean.UserInfo r1 = (com.transsnet.loginapi.bean.UserInfo) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.login.r.I(java.lang.String):com.transsnet.loginapi.bean.UserInfo");
    }

    private final void J(String str, UserInfo userInfo) {
        a.C0299a aVar = lg.a.f27369a;
        int G = G();
        String V = V(userInfo);
        String name = Thread.currentThread().getName();
        aVar.c("LoginProvider", str + " instance=" + G + ", user=" + V + ", thread=" + name, true);
    }

    static /* synthetic */ void K(r rVar, String str, UserInfo userInfo, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            userInfo = rVar.f2315c;
        }
        rVar.J(str, userInfo);
    }

    /* access modifiers changed from: private */
    public final void M(String str) {
        UserInfo userInfo = this.f2315c;
        synchronized (this.f2314b) {
            vy.d.f2513a.b().putString("login_user", "");
            this.f2315c = null;
            S((UserInfo) null);
            Unit unit = Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        int G = G();
        String V = V(userInfo);
        String name = Thread.currentThread().getName();
        aVar.x("LoginProvider", "resetData reason=" + str + ", instance=" + G + ", previous=" + V + ", thread=" + name, true);
        ThreadUtils.k(new p(this));
    }

    /* access modifiers changed from: private */
    public static final void N(r rVar) {
        for (WeakReference weakReference : rVar.f2316d) {
            dz.a aVar = (dz.a) weakReference.get();
            if (aVar != null) {
                aVar.onLogout();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void O(UserInfo userInfo) {
        c(userInfo);
        ThreadUtils.k(new n(this, userInfo));
    }

    /* access modifiers changed from: private */
    public static final void P(r rVar, UserInfo userInfo) {
        for (WeakReference weakReference : rVar.f2316d) {
            dz.a aVar = (dz.a) weakReference.get();
            if (aVar != null) {
                aVar.onLogin(userInfo);
            }
        }
    }

    private final void Q() {
        b.a aVar = uh.b.f35468a;
        int i11 = R$layout.base_layout_new_warn_toast;
        String string = Utils.a().getString(R$string.login_signed_out_toast);
        Intrinsics.g(string, "getString(...)");
        b.a.h(aVar, i11, string, 17, 0, 0, 24, (Object) null);
        com.transsion.baselib.helper.a.f52514a.c("toast", "signed_out");
    }

    private final void S(UserInfo userInfo) {
        String str;
        a.C0195a aVar = bh.a.f21717a;
        if (userInfo != null) {
            str = userInfo.getUserId();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        aVar.h(str);
    }

    /* access modifiers changed from: private */
    public final void T(UserInfo userInfo) {
        c(userInfo);
        ThreadUtils.k(new q(this, userInfo));
    }

    /* access modifiers changed from: private */
    public static final void U(r rVar, UserInfo userInfo) {
        for (WeakReference weakReference : rVar.f2316d) {
            dz.a aVar = (dz.a) weakReference.get();
            if (aVar != null) {
                aVar.onUpdateUserInfo(userInfo);
            }
        }
    }

    private final String V(UserInfo userInfo) {
        boolean z10;
        if (userInfo == null) {
            return "null";
        }
        String userId = userInfo.getUserId();
        int userType = userInfo.getUserType();
        String token = userInfo.getToken();
        if (token == null || token.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(userId);
        sb2.append(", type=");
        sb2.append(userType);
        sb2.append(", hasToken=");
        sb2.append(!z10);
        return sb2.toString();
    }

    public final void L() {
        j.t("").u(d.f72504a).n(new e(this)).f(sg.d.f27513a.c()).subscribe(new f(this));
    }

    public void R() {
        M("token_expired");
    }

    public boolean a() {
        UserInfo D = D("isLogin");
        if (D == null || D.getUserType() != 1) {
            return false;
        }
        return true;
    }

    public String b() {
        String string = Utils.a().getString(R$string.login_success);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void c(UserInfo userInfo) {
        String str;
        synchronized (this.f2314b) {
            try {
                this.f2315c = userInfo;
                S(userInfo);
                MMKV b11 = vy.d.f2513a.b();
                if (userInfo != null) {
                    str = o.j(userInfo);
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                b11.putString("login_user", str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        J("saveUserInfo", userInfo);
    }

    public void d() {
        if (!nh.m.f34545a.e()) {
            M("logout_without_network");
        } else {
            L();
        }
    }

    public Country e() {
        return yy.a.f77576a.b();
    }

    public void f(String str) {
        if (str == null) {
            str = "";
        }
        K(this, "fetchUserInfo start requestUserId=" + str, (UserInfo) null, 2, (Object) null);
        a.C0737a.c(E(), str, (String) null, 2, (Object) null).v(qz.a.c()).u(new b(this)).f(sg.d.f27513a.c()).subscribe(new c(str, this));
    }

    public void g(dz.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (C(aVar) == null) {
            this.f2316d.add(new WeakReference(aVar));
        }
    }

    public void h(Response response) {
        String str;
        Intrinsics.h(response, "response");
        try {
            if (response.code() == 200) {
                String str2 = response.headers().get(this.f2318f);
                if (!TextUtils.isEmpty(str2)) {
                    UserInfo userInfo = (UserInfo) o.d(str2, UserInfo.class);
                    if (this.f2315c == null) {
                        Intrinsics.e(userInfo);
                        O(userInfo);
                        return;
                    }
                    UserInfo userInfo2 = this.f2315c;
                    if (userInfo2 != null) {
                        str = userInfo2.getToken();
                    } else {
                        str = null;
                    }
                    if (!TextUtils.equals(str, userInfo.getToken())) {
                        UserInfo userInfo3 = this.f2315c;
                        if (userInfo3 != null) {
                            userInfo3.setToken(userInfo.getToken());
                        }
                        c(this.f2315c);
                    }
                }
            } else if (response.code() == 401) {
                a.C0299a aVar = lg.a.f27369a;
                int G = G();
                String method = response.request().method();
                String host = response.request().url().host();
                String encodedPath = response.request().url().encodedPath();
                String V = V(this.f2315c);
                String name = Thread.currentThread().getName();
                aVar.x("LoginProvider", "HTTP 401 force logout, instance=" + G + ", request=" + method + " " + host + encodedPath + ", user=" + V + ", thread=" + name, true);
                R();
                Q();
            }
        } catch (Exception e11) {
            a.C0299a aVar2 = lg.a.f27369a;
            int code = response.code();
            int G2 = G();
            aVar2.h("LoginProvider", "checkTokenExpired failed code=" + code + ", instance=" + G2, e11, true);
        }
    }

    public UserInfo i() {
        return D("getUserInfo");
    }

    public void j(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, LoginLikeActivity.class);
        intent.setFlags(ASTNode.DEOP);
        context.startActivity(intent);
    }

    public void k(Context context) {
        Intrinsics.h(context, "context");
        this.f2313a = context.getApplicationContext();
        UserInfo D = D("initialize");
        S(D);
        J("initialized", D);
    }

    public Object l(UserInfo userInfo, Continuation continuation) {
        O(userInfo);
        f(userInfo.getUserId());
        return Unit.f74408a;
    }

    public void m(long j11) {
        vy.d.f2513a.b().putLong("login_launch_first_state", j11);
    }

    public long n() {
        return vy.d.f2513a.b().getLong("login_launch_first_state", 0);
    }

    public Intent o(Context context) {
        Intrinsics.h(context, "context");
        return new Intent(context, LoginLikeActivity.class);
    }

    public void p(dz.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        TypeIntrinsics.a(this.f2316d).remove(C(aVar));
    }
}
