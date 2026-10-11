package com.transsnet.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import az.a;
import com.google.gson.JsonObject;
import com.meituan.android.walle.ChannelReader;
import com.therouter.TheRouter;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.bean.LoginThirdUserInfo;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import sg.d;

/* compiled from: source */
public final class LoginViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b0 f72220a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f72221b = LazyKt.b(new u());

    /* renamed from: c  reason: collision with root package name */
    private final LiveData f72222c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f72223d;

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f72224a = new a();

        a() {
        }

        /* renamed from: a */
        public final RequestBody apply(JsonObject jsonObject) {
            Intrinsics.h(jsonObject, "it");
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginViewModel f72225a;

        b(LoginViewModel loginViewModel) {
            this.f72225a = loginViewModel;
        }

        /* renamed from: a */
        public final m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return a.C0737a.d(this.f72225a.h(), requestBody, (String) null, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LoginViewModel f72226d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72227e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f72228f;

        c(LoginViewModel loginViewModel, String str, String str2) {
            this.f72226d = loginViewModel;
            this.f72227e = str;
            this.f72228f = str2;
        }

        public void a(String str, String str2) {
            this.f72226d.f72220a.q((Object) null);
            if (str2 != null) {
                uh.b.f35468a.e(str2);
            }
        }

        /* renamed from: e */
        public void c(LoginThirdUserInfo loginThirdUserInfo) {
            String str;
            IPremiumApi e11;
            super.c(loginThirdUserInfo);
            String str2 = this.f72227e;
            if (!(str2 == null || str2.length() == 0 || (e11 = this.f72226d.i()) == null)) {
                e11.p(this.f72227e);
            }
            LoginViewModel loginViewModel = this.f72226d;
            loginViewModel.l(loginThirdUserInfo, loginViewModel.f72220a);
            if (loginThirdUserInfo != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("module_name", this.f72228f);
                if (loginThirdUserInfo.getReg()) {
                    str = "1";
                } else {
                    str = "0";
                }
                hashMap.put("sign_up", str);
                i.f61672a.s("sign_up_dialog", "login", hashMap);
                if (loginThirdUserInfo.getReg()) {
                    b.f72231a.b(R$string.login_sign_up_success);
                } else {
                    b.f72231a.b(R$string.login_success);
                }
            }
        }
    }

    public LoginViewModel() {
        b0 b0Var = new b0();
        this.f72220a = b0Var;
        this.f72222c = b0Var;
        this.f72223d = LazyKt.b(new v());
    }

    /* access modifiers changed from: private */
    public final az.a h() {
        return (az.a) this.f72221b.getValue();
    }

    /* access modifiers changed from: private */
    public final IPremiumApi i() {
        return (IPremiumApi) this.f72223d.getValue();
    }

    /* access modifiers changed from: private */
    public final void l(UserInfo userInfo, b0 b0Var) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new LoginViewModel$handleLoginSuccess$1(userInfo, b0Var, (Continuation<? super LoginViewModel$handleLoginSuccess$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final az.a m() {
        return (az.a) zg.c.f2522e.a().h(az.a.class);
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi n() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    private final void o(JsonObject jsonObject, String str, String str2) {
        j.t(jsonObject).u(a.f72224a).n(new b(this)).f(d.f27513a.c()).subscribe(new c(this, str2, str));
    }

    public final LiveData j() {
        return this.f72222c;
    }

    public final void k(String str, String str2) {
        Intrinsics.h(str, "idToken");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ChannelReader.CHANNEL_KEY, "GOOGLE");
        jsonObject.addProperty("idToken", str);
        o(jsonObject, "GOOGLE", str2);
    }
}
