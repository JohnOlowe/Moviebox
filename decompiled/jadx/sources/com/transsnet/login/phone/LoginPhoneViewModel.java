package com.transsnet.login.phone;

import android.app.Application;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import az.a;
import com.cloud.tmc.miniutils.constant.PermissionConstants;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: source */
public final class LoginPhoneViewModel extends androidx.lifecycle.b {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f72366b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f72367c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f72368d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f72369e = new b0();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f72370f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b0 f72371g = new b0();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f72372h = new b0();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final b0 f72373i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f72374j = LazyKt.b(new a0());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final b0 f72375k = new b0();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f72376l = new HashMap();

    /* compiled from: source */
    static final class a implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72377a;

        a(LoginSmsCodeRequest loginSmsCodeRequest) {
            this.f72377a = loginSmsCodeRequest;
        }

        /* renamed from: a */
        public final RequestBody apply(LoginSmsCodeRequest loginSmsCodeRequest) {
            Intrinsics.h(loginSmsCodeRequest, "it");
            JsonObject jsonObject = new JsonObject();
            if (this.f72377a.getAuthType() == 0) {
                jsonObject.addProperty("phone", loginSmsCodeRequest.getPhone());
                jsonObject.addProperty("cc", loginSmsCodeRequest.getCc());
            } else {
                jsonObject.addProperty("mail", loginSmsCodeRequest.getMail());
            }
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class b implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72378a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72379b;

        b(LoginSmsCodeRequest loginSmsCodeRequest, LoginPhoneViewModel loginPhoneViewModel) {
            this.f72378a = loginSmsCodeRequest;
            this.f72379b = loginPhoneViewModel;
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            if (this.f72378a.getAuthType() == 0) {
                return this.f72379b.z().k(vg.a.f27554a.a(), requestBody);
            }
            return a.C0737a.a(this.f72379b.z(), requestBody, (String) null, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72380d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72381e;

        c(LoginPhoneViewModel loginPhoneViewModel, String str) {
            this.f72380d = loginPhoneViewModel;
            this.f72381e = str;
        }

        public void a(String str, String str2) {
            if (!(str2 == null || str == null || Integer.parseInt(str) < 200000)) {
                this.f72380d.f72376l.put(this.f72381e, str2);
            }
            if (str2 != null) {
                this.f72380d.f72375k.q(str2);
            }
            this.f72380d.f72369e.q((Object) null);
        }

        /* renamed from: e */
        public void c(LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
            this.f72380d.f72369e.q(loginCheckPhoneExistResult);
        }
    }

    /* compiled from: source */
    static final class d implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        public static final d f72382a = new d();

        d() {
        }

        /* renamed from: a */
        public final RequestBody apply(LoginSmsCodeRequest loginSmsCodeRequest) {
            Intrinsics.h(loginSmsCodeRequest, "it");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("mail", loginSmsCodeRequest.getMail());
            jsonObject.addProperty("verificationCode", loginSmsCodeRequest.getVerificationCode());
            jsonObject.addProperty("password", loginSmsCodeRequest.getPassword());
            jsonObject.addProperty("inviteCode", loginSmsCodeRequest.getInviteCode());
            jsonObject.addProperty("authType", (Number) 1);
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class e implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72383a;

        e(LoginPhoneViewModel loginPhoneViewModel) {
            this.f72383a = loginPhoneViewModel;
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return this.f72383a.z().b(vg.a.f27554a.a(), requestBody);
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72384d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72385e;

        f(LoginPhoneViewModel loginPhoneViewModel, String str) {
            this.f72384d = loginPhoneViewModel;
            this.f72385e = str;
        }

        public void a(String str, String str2) {
            this.f72384d.f72371g.q(str2);
            this.f72384d.f72370f.q((Object) null);
            if (str2 != null && str != null && Integer.parseInt(str) >= 200000) {
                this.f72384d.f72376l.put(this.f72385e, str2);
            }
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            vy.d.f2513a.b().putString("login_last_login_type", "EMAIL");
            LoginPhoneViewModel loginPhoneViewModel = this.f72384d;
            loginPhoneViewModel.H(userInfo, loginPhoneViewModel.f72370f);
        }
    }

    /* compiled from: source */
    public static final class g extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72386d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72387e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72388f;

        g(LoginPhoneViewModel loginPhoneViewModel, String str, LoginSmsCodeRequest loginSmsCodeRequest) {
            this.f72386d = loginPhoneViewModel;
            this.f72387e = str;
            this.f72388f = loginSmsCodeRequest;
        }

        public void a(String str, String str2) {
            if (str2 != null) {
                uh.b.f35468a.e(str2);
            }
            this.f72386d.f72368d.q((Object) null);
        }

        /* renamed from: e */
        public void c(String str) {
            vy.f.f77430a.b().putLong(this.f72387e, SystemClock.elapsedRealtime());
            this.f72386d.f72368d.q(this.f72388f);
        }
    }

    /* compiled from: source */
    public static final class h extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72389d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72390e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72391f;

        h(LoginPhoneViewModel loginPhoneViewModel, String str, LoginSmsCodeRequest loginSmsCodeRequest) {
            this.f72389d = loginPhoneViewModel;
            this.f72390e = str;
            this.f72391f = loginSmsCodeRequest;
        }

        public void a(String str, String str2) {
            this.f72389d.f72371g.q(str2);
            this.f72389d.f72370f.q((Object) null);
            if (str2 != null && str != null && Integer.parseInt(str) >= 200000) {
                this.f72389d.f72376l.put(this.f72390e, str2);
            }
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            String str;
            MMKV b11 = vy.d.f2513a.b();
            if (this.f72391f.getAuthType() == 1) {
                str = "EMAIL";
            } else {
                str = PermissionConstants.PHONE;
            }
            b11.putString("login_last_login_type", str);
            LoginPhoneViewModel loginPhoneViewModel = this.f72389d;
            loginPhoneViewModel.H(userInfo, loginPhoneViewModel.f72370f);
        }
    }

    /* compiled from: source */
    static final class i implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        public static final i f72392a = new i();

        i() {
        }

        /* renamed from: a */
        public final RequestBody apply(LoginSmsCodeRequest loginSmsCodeRequest) {
            Intrinsics.h(loginSmsCodeRequest, "it");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("phone", loginSmsCodeRequest.getPhone());
            jsonObject.addProperty("cc", loginSmsCodeRequest.getCc());
            jsonObject.addProperty("verificationCode", loginSmsCodeRequest.getVerificationCode());
            jsonObject.addProperty("password", loginSmsCodeRequest.getPassword());
            jsonObject.addProperty("inviteCode", loginSmsCodeRequest.getInviteCode());
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class j implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72393a;

        j(LoginPhoneViewModel loginPhoneViewModel) {
            this.f72393a = loginPhoneViewModel;
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return this.f72393a.z().b(vg.a.f27554a.a(), requestBody);
        }
    }

    /* compiled from: source */
    public static final class k extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72394d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72395e;

        k(LoginPhoneViewModel loginPhoneViewModel, String str) {
            this.f72394d = loginPhoneViewModel;
            this.f72395e = str;
        }

        public void a(String str, String str2) {
            int i11;
            this.f72394d.f72371g.q(str2);
            this.f72394d.f72370f.q((Object) null);
            if (str2 != null && str != null && str.length() != 0) {
                Integer v11 = StringsKt.v(str);
                if (v11 != null) {
                    i11 = v11.intValue();
                } else {
                    i11 = 0;
                }
                if (i11 >= 200000) {
                    this.f72394d.f72376l.put(this.f72395e, str2);
                }
            }
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            vy.d.f2513a.b().putString("login_last_login_type", PermissionConstants.PHONE);
            LoginPhoneViewModel loginPhoneViewModel = this.f72394d;
            loginPhoneViewModel.H(userInfo, loginPhoneViewModel.f72370f);
        }
    }

    /* compiled from: source */
    static final class l implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72396a;

        l(LoginSmsCodeRequest loginSmsCodeRequest) {
            this.f72396a = loginSmsCodeRequest;
        }

        /* renamed from: a */
        public final RequestBody apply(LoginSmsCodeRequest loginSmsCodeRequest) {
            Intrinsics.h(loginSmsCodeRequest, "it");
            JsonObject jsonObject = new JsonObject();
            if (this.f72396a.getAuthType() == 1) {
                jsonObject.addProperty("mail", loginSmsCodeRequest.getMail());
                jsonObject.addProperty("verificationCode", loginSmsCodeRequest.getVerificationCode());
                jsonObject.addProperty("inviteCode", loginSmsCodeRequest.getInviteCode());
                jsonObject.addProperty("authType", (Number) 1);
            } else {
                jsonObject.addProperty("phone", loginSmsCodeRequest.getPhone());
                jsonObject.addProperty("cc", loginSmsCodeRequest.getCc());
                jsonObject.addProperty("verification_code", loginSmsCodeRequest.getVerificationCode());
            }
            jsonObject.addProperty("password", loginSmsCodeRequest.getPassword());
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class m implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72397a;

        m(LoginPhoneViewModel loginPhoneViewModel) {
            this.f72397a = loginPhoneViewModel;
        }

        /* renamed from: a */
        public final io.reactivex.rxjava3.core.m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return this.f72397a.z().j(vg.a.f27554a.a(), requestBody);
        }
    }

    /* compiled from: source */
    public static final class n extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72398d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ LoginSmsCodeRequest f72399e;

        n(LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest) {
            this.f72398d = loginPhoneViewModel;
            this.f72399e = loginSmsCodeRequest;
        }

        public void a(String str, String str2) {
            this.f72398d.f72371g.q(str2);
            this.f72398d.f72373i.q((Object) null);
        }

        /* renamed from: e */
        public void c(UserInfo userInfo) {
            String str;
            MMKV b11 = vy.d.f2513a.b();
            if (this.f72399e.getAuthType() == 1) {
                str = "EMAIL";
            } else {
                str = PermissionConstants.PHONE;
            }
            b11.putString("login_last_login_type", str);
            LoginPhoneViewModel loginPhoneViewModel = this.f72398d;
            loginPhoneViewModel.H(userInfo, loginPhoneViewModel.f72373i);
        }
    }

    /* compiled from: source */
    public static final class o extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginPhoneViewModel f72400d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72401e;

        o(LoginPhoneViewModel loginPhoneViewModel, String str) {
            this.f72400d = loginPhoneViewModel;
            this.f72401e = str;
        }

        public void a(String str, String str2) {
            this.f72400d.f72371g.q(str2);
            this.f72400d.f72372h.q(Boolean.FALSE);
            if (str2 != null && str != null && Integer.parseInt(str) >= 200000) {
                this.f72400d.f72376l.put(this.f72401e, str2);
            }
        }

        /* renamed from: e */
        public void c(String str) {
            this.f72400d.f72372h.q(Boolean.TRUE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LoginPhoneViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public static /* synthetic */ void F(LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        loginPhoneViewModel.E(loginSmsCodeRequest, i11);
    }

    /* access modifiers changed from: private */
    public final void H(UserInfo userInfo, b0 b0Var) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new LoginPhoneViewModel$handleLoginSuccess$1(userInfo, b0Var, (Continuation<? super LoginPhoneViewModel$handleLoginSuccess$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final az.a I() {
        return (az.a) zg.c.f2522e.a().h(az.a.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.transsnet.loginapi.bean.Country} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.transsnet.loginapi.bean.Country} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsnet.loginapi.bean.Country} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.transsnet.loginapi.bean.Country} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsnet.loginapi.bean.Country x(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x004d
            int r1 = r5.length()
            r2 = 3
            if (r1 >= r2) goto L_0x000b
            goto L_0x004d
        L_0x000b:
            r1 = 0
            java.lang.String r5 = r5.substring(r1, r2)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r1)
            yy.b r1 = yy.b.b()
            android.app.Application r2 = r4.b()
            java.util.ArrayList r1 = r1.a(r2)
            if (r1 == 0) goto L_0x004d
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x002a
            goto L_0x004d
        L_0x002a:
            int r2 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r2)
        L_0x0032:
            boolean r2 = r1.hasPrevious()
            if (r2 == 0) goto L_0x004a
            java.lang.Object r2 = r1.previous()
            r3 = r2
            com.transsnet.loginapi.bean.Country r3 = (com.transsnet.loginapi.bean.Country) r3
            java.lang.String r3 = r3.getMcc()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r5, r3)
            if (r3 == 0) goto L_0x0032
            r0 = r2
        L_0x004a:
            com.transsnet.loginapi.bean.Country r0 = (com.transsnet.loginapi.bean.Country) r0
        L_0x004d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.login.phone.LoginPhoneViewModel.x(java.lang.String):com.transsnet.loginapi.bean.Country");
    }

    /* access modifiers changed from: private */
    public final az.a z() {
        return (az.a) this.f72374j.getValue();
    }

    public final LiveData A() {
        return this.f72371g;
    }

    public final LiveData B() {
        return this.f72370f;
    }

    public final LiveData C() {
        return this.f72367c;
    }

    public final LiveData D() {
        return this.f72373i;
    }

    public final void E(LoginSmsCodeRequest loginSmsCodeRequest, int i11) {
        if (loginSmsCodeRequest == null) {
            this.f72368d.q((Object) null);
            return;
        }
        loginSmsCodeRequest.setType(i11);
        loginSmsCodeRequest.setPackage_name(b().getPackageName());
        String account = loginSmsCodeRequest.account();
        long elapsedRealtime = SystemClock.elapsedRealtime() - vy.f.f77430a.b().getLong(account, 0);
        if (0 > elapsedRealtime || elapsedRealtime >= 60000) {
            z().d(vg.a.f27554a.a(), loginSmsCodeRequest).f(sg.d.f27513a.c()).subscribe(new g(this, account, loginSmsCodeRequest));
        } else {
            this.f72368d.q(loginSmsCodeRequest);
        }
    }

    public final LiveData G() {
        return this.f72368d;
    }

    public final void J(LoginSmsCodeRequest loginSmsCodeRequest) {
        if (loginSmsCodeRequest == null) {
            this.f72370f.q((Object) null);
            return;
        }
        String dataKey = loginSmsCodeRequest.dataKey();
        String str = (String) this.f72376l.get(dataKey);
        if (str != null) {
            this.f72371g.q(str);
            this.f72370f.q((Object) null);
            return;
        }
        z().i(vg.a.f27554a.a(), loginSmsCodeRequest).f(sg.d.f27513a.c()).subscribe(new h(this, dataKey, loginSmsCodeRequest));
    }

    public final void K(LoginSmsCodeRequest loginSmsCodeRequest) {
        if (loginSmsCodeRequest == null) {
            this.f72370f.q((Object) null);
            return;
        }
        String dataKey = loginSmsCodeRequest.dataKey();
        String str = (String) this.f72376l.get(dataKey);
        if (str != null) {
            this.f72371g.q(str);
            this.f72370f.q((Object) null);
            return;
        }
        io.reactivex.rxjava3.core.j.t(loginSmsCodeRequest).u(i.f72392a).n(new j(this)).f(sg.d.f27513a.c()).subscribe(new k(this, dataKey));
    }

    public final void L(LoginSmsCodeRequest loginSmsCodeRequest, boolean z10) {
        if (loginSmsCodeRequest == null) {
            this.f72370f.q((Object) null);
        } else {
            io.reactivex.rxjava3.core.j.t(loginSmsCodeRequest).u(new l(loginSmsCodeRequest)).n(new m(this)).f(sg.d.f27513a.c()).subscribe(new n(this, loginSmsCodeRequest));
        }
    }

    public final void M(LoginSmsCodeRequest loginSmsCodeRequest) {
        io.reactivex.rxjava3.core.j<BaseDto<String>> jVar;
        if (loginSmsCodeRequest == null) {
            this.f72370f.q((Object) null);
            return;
        }
        String dataKey = loginSmsCodeRequest.dataKey();
        String str = (String) this.f72376l.get(dataKey);
        if (str != null) {
            this.f72371g.q(str);
            this.f72372h.q(Boolean.FALSE);
            return;
        }
        if (loginSmsCodeRequest.getAuthType() == 0) {
            jVar = z().g(vg.a.f27554a.a(), loginSmsCodeRequest);
        } else {
            jVar = a.C0737a.b(z(), loginSmsCodeRequest, (String) null, 2, (Object) null);
        }
        jVar.f(sg.d.f27513a.c()).subscribe(new o(this, dataKey));
    }

    public final void q(LoginSmsCodeRequest loginSmsCodeRequest) {
        if (loginSmsCodeRequest == null) {
            this.f72368d.q((Object) null);
            return;
        }
        String dataKey = loginSmsCodeRequest.dataKey();
        String str = (String) this.f72376l.get(dataKey);
        if (str != null) {
            this.f72375k.q(str);
            this.f72369e.q((Object) null);
            return;
        }
        io.reactivex.rxjava3.core.j.t(loginSmsCodeRequest).u(new a(loginSmsCodeRequest)).n(new b(loginSmsCodeRequest, this)).f(sg.d.f27513a.c()).subscribe(new c(this, dataKey));
    }

    public final void r(String str) {
        Intrinsics.h(str, "phoneNum");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LoginPhoneViewModel$checkPhoneNum$1(this, str, (Continuation<? super LoginPhoneViewModel$checkPhoneNum$1>) null), 2, (Object) null);
    }

    public final void s(LoginSmsCodeRequest loginSmsCodeRequest) {
        if (loginSmsCodeRequest == null) {
            this.f72370f.q((Object) null);
            return;
        }
        String dataKey = loginSmsCodeRequest.dataKey();
        String str = (String) this.f72376l.get(dataKey);
        if (str != null) {
            this.f72371g.q(str);
            this.f72370f.q((Object) null);
            return;
        }
        io.reactivex.rxjava3.core.j.t(loginSmsCodeRequest).u(d.f72382a).n(new e(this)).f(sg.d.f27513a.c()).subscribe(new f(this, dataKey));
    }

    public final LiveData t() {
        return this.f72375k;
    }

    public final LiveData u() {
        return this.f72369e;
    }

    public final LiveData v() {
        return this.f72372h;
    }

    public final void w() {
        Object systemService = b().getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LoginPhoneViewModel$getCountry$1(this, ((TelephonyManager) systemService).getSimOperator(), (Continuation<? super LoginPhoneViewModel$getCountry$1>) null), 2, (Object) null);
            return;
        }
        this.f72366b.q((Object) null);
    }

    public final LiveData y() {
        return this.f72366b;
    }
}
