/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import az.a;
import az.a$a;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.phone.LoginPhoneViewModel$a;
import com.transsnet.login.phone.LoginPhoneViewModel$b;
import com.transsnet.login.phone.LoginPhoneViewModel$c;
import com.transsnet.login.phone.LoginPhoneViewModel$checkPhoneNum$1;
import com.transsnet.login.phone.LoginPhoneViewModel$d;
import com.transsnet.login.phone.LoginPhoneViewModel$e;
import com.transsnet.login.phone.LoginPhoneViewModel$f;
import com.transsnet.login.phone.LoginPhoneViewModel$g;
import com.transsnet.login.phone.LoginPhoneViewModel$getCountry$1;
import com.transsnet.login.phone.LoginPhoneViewModel$h;
import com.transsnet.login.phone.LoginPhoneViewModel$handleLoginSuccess$1;
import com.transsnet.login.phone.LoginPhoneViewModel$i;
import com.transsnet.login.phone.LoginPhoneViewModel$j;
import com.transsnet.login.phone.LoginPhoneViewModel$k;
import com.transsnet.login.phone.LoginPhoneViewModel$l;
import com.transsnet.login.phone.LoginPhoneViewModel$m;
import com.transsnet.login.phone.LoginPhoneViewModel$n;
import com.transsnet.login.phone.LoginPhoneViewModel$o;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lz.h;
import sg.d;
import vy.f;
import yy.b;
import zg.c;

public final class LoginPhoneViewModel
extends androidx.lifecycle.b {
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final Lazy j;
    private final b0 k;
    private final HashMap l;

    public LoginPhoneViewModel(Application hashMap) {
        Intrinsics.h(hashMap, "application");
        super((Application)((Object)hashMap));
        hashMap = new HashMap();
        this.b = hashMap;
        hashMap = new HashMap();
        this.c = hashMap;
        hashMap = new HashMap();
        this.d = hashMap;
        hashMap = new HashMap();
        this.e = hashMap;
        hashMap = new HashMap();
        this.f = hashMap;
        hashMap = new HashMap();
        this.g = hashMap;
        hashMap = new HashMap();
        this.h = hashMap;
        hashMap = new HashMap();
        this.i = hashMap;
        hashMap = new HashMap();
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.j = hashMap;
        hashMap = new HashMap();
        this.k = hashMap;
        this.l = hashMap = new HashMap();
    }

    public static /* synthetic */ void F(LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 1;
        }
        loginPhoneViewModel.E(loginSmsCodeRequest, n8);
    }

    private final void H(UserInfo userInfo, b0 b02) {
        n0 n02 = u0.a(this);
        LoginPhoneViewModel$handleLoginSuccess$1 loginPhoneViewModel$handleLoginSuccess$1 = new LoginPhoneViewModel$handleLoginSuccess$1(userInfo, b02, null);
        kotlinx.coroutines.i.d(n02, null, null, loginPhoneViewModel$handleLoginSuccess$1, 3, null);
    }

    private static final a I() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static /* synthetic */ a c() {
        return LoginPhoneViewModel.I();
    }

    public static final /* synthetic */ b0 d(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.k;
    }

    public static final /* synthetic */ b0 e(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.e;
    }

    public static final /* synthetic */ b0 f(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.h;
    }

    public static final /* synthetic */ Country g(LoginPhoneViewModel loginPhoneViewModel, String string2) {
        return loginPhoneViewModel.x(string2);
    }

    public static final /* synthetic */ b0 h(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.b;
    }

    public static final /* synthetic */ HashMap i(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.l;
    }

    public static final /* synthetic */ a j(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.z();
    }

    public static final /* synthetic */ b0 k(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.g;
    }

    public static final /* synthetic */ b0 l(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.f;
    }

    public static final /* synthetic */ b0 m(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.c;
    }

    public static final /* synthetic */ b0 n(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.i;
    }

    public static final /* synthetic */ b0 o(LoginPhoneViewModel loginPhoneViewModel) {
        return loginPhoneViewModel.d;
    }

    public static final /* synthetic */ void p(LoginPhoneViewModel loginPhoneViewModel, UserInfo userInfo, b0 b02) {
        loginPhoneViewModel.H(userInfo, b02);
    }

    private final Country x(String string2) {
        int n8;
        int n9;
        Object object = null;
        if (string2 != null && (n9 = string2.length()) >= (n8 = 3)) {
            n9 = 0;
            string2 = string2.substring(0, n8);
            Intrinsics.g(string2, "substring(...)");
            ListIterator listIterator = yy.b.b();
            Application application = this.b();
            listIterator = ((b)((Object)listIterator)).a(application);
            if (listIterator != null && (n8 = (int)(((ArrayList)((Object)listIterator)).isEmpty() ? 1 : 0)) == 0) {
                n8 = listIterator.size();
                listIterator = listIterator.listIterator(n8);
                while ((n8 = (int)(listIterator.hasPrevious() ? 1 : 0)) != 0) {
                    application = listIterator.previous();
                    Object object2 = application;
                    object2 = ((Country)((Object)application)).getMcc();
                    boolean bl = Intrinsics.c(string2, object2);
                    if (!bl) continue;
                    object = application;
                    break;
                }
                object = (Country)object;
            }
        }
        return object;
    }

    private final a z() {
        return (a)this.j.getValue();
    }

    public final LiveData A() {
        return this.g;
    }

    public final LiveData B() {
        return this.f;
    }

    public final LiveData C() {
        return this.c;
    }

    public final LiveData D() {
        return this.i;
    }

    public final void E(LoginSmsCodeRequest loginSmsCodeRequest, int n8) {
        long l8;
        long l9;
        if (loginSmsCodeRequest == null) {
            this.d.q(null);
            return;
        }
        loginSmsCodeRequest.setType(n8);
        String string2 = ((Context)this.b()).getPackageName();
        loginSmsCodeRequest.setPackage_name(string2);
        string2 = loginSmsCodeRequest.account();
        Object object = vy.f.a.b();
        long l10 = 0L;
        long l11 = ((MMKV)object).getLong(string2, l10);
        long l12 = SystemClock.elapsedRealtime() - l11;
        long l13 = l10 == l12 ? 0 : (l10 < l12 ? -1 : 1);
        if (l13 <= 0 && (l13 = (l9 = l12 - (l8 = 60000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            this.d.q(loginSmsCodeRequest);
            return;
        }
        object = this.z();
        Object object2 = vg.a.a.a();
        object = object.d((String)object2, loginSmsCodeRequest);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$g(this, string2, loginSmsCodeRequest);
        ((j)object).subscribe((o)object2);
    }

    public final LiveData G() {
        return this.d;
    }

    public final void J(LoginSmsCodeRequest loginSmsCodeRequest) {
        Object object = null;
        if (loginSmsCodeRequest == null) {
            this.f.q(null);
            return;
        }
        String string2 = loginSmsCodeRequest.dataKey();
        Object object2 = (String)this.l.get(string2);
        if (object2 != null) {
            this.g.q(object2);
            this.f.q(null);
            return;
        }
        object = this.z();
        object2 = vg.a.a.a();
        object = object.i((String)object2, loginSmsCodeRequest);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$h(this, string2, loginSmsCodeRequest);
        ((j)object).subscribe((o)object2);
    }

    public final void K(LoginSmsCodeRequest object) {
        Object object2 = null;
        if (object == null) {
            this.f.q(null);
            return;
        }
        String string2 = ((LoginSmsCodeRequest)object).dataKey();
        String string3 = (String)this.l.get(string2);
        if (string3 != null) {
            this.g.q(string3);
            this.f.q(null);
            return;
        }
        object = io.reactivex.rxjava3.core.j.t(object);
        object2 = LoginPhoneViewModel$i.a;
        object = ((j)object).u((h)object2);
        object2 = new LoginPhoneViewModel$j(this);
        object = ((j)object).n((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$k(this, string2);
        ((j)object).subscribe((o)object2);
    }

    public final void L(LoginSmsCodeRequest loginSmsCodeRequest, boolean bl) {
        if (loginSmsCodeRequest == null) {
            this.f.q(null);
            return;
        }
        j j8 = io.reactivex.rxjava3.core.j.t(loginSmsCodeRequest);
        Object object = new LoginPhoneViewModel$l(loginSmsCodeRequest);
        j8 = j8.u((h)object);
        object = new LoginPhoneViewModel$m(this);
        j8 = j8.n((h)object);
        object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new LoginPhoneViewModel$n(this, loginSmsCodeRequest);
        j8.subscribe((o)object);
    }

    public final void M(LoginSmsCodeRequest object) {
        Object object2 = null;
        if (object == null) {
            this.f.q(null);
            return;
        }
        String string2 = ((LoginSmsCodeRequest)object).dataKey();
        Object object3 = (String)this.l.get(string2);
        if (object3 != null) {
            this.g.q(object3);
            object = this.h;
            object2 = Boolean.FALSE;
            ((b0)object).q(object2);
            return;
        }
        int n8 = ((LoginSmsCodeRequest)object).getAuthType();
        if (n8 == 0) {
            object2 = this.z();
            object3 = vg.a.a.a();
            object = object2.g((String)object3, (LoginSmsCodeRequest)object);
        } else {
            object3 = this.z();
            int n9 = 2;
            object = a$a.b((a)object3, (LoginSmsCodeRequest)object, null, n9, null);
        }
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$o(this, string2);
        ((j)object).subscribe((o)object2);
    }

    public final void q(LoginSmsCodeRequest object) {
        Object object2 = null;
        if (object == null) {
            this.d.q(null);
            return;
        }
        String string2 = ((LoginSmsCodeRequest)object).dataKey();
        Object object3 = (String)this.l.get(string2);
        if (object3 != null) {
            this.k.q(object3);
            this.e.q(null);
            return;
        }
        object2 = io.reactivex.rxjava3.core.j.t(object);
        object3 = new LoginPhoneViewModel$a((LoginSmsCodeRequest)object);
        object2 = ((j)object2).u((h)object3);
        object3 = new LoginPhoneViewModel$b((LoginSmsCodeRequest)object, this);
        object = ((j)object2).n((h)object3);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$c(this, string2);
        ((j)object).subscribe((o)object2);
    }

    public final void r(String string2) {
        Intrinsics.h(string2, "phoneNum");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        LoginPhoneViewModel$checkPhoneNum$1 loginPhoneViewModel$checkPhoneNum$1 = new LoginPhoneViewModel$checkPhoneNum$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, i02, null, loginPhoneViewModel$checkPhoneNum$1, 2, null);
    }

    public final void s(LoginSmsCodeRequest object) {
        Object object2 = null;
        if (object == null) {
            this.f.q(null);
            return;
        }
        String string2 = ((LoginSmsCodeRequest)object).dataKey();
        String string3 = (String)this.l.get(string2);
        if (string3 != null) {
            this.g.q(string3);
            this.f.q(null);
            return;
        }
        object = io.reactivex.rxjava3.core.j.t(object);
        object2 = LoginPhoneViewModel$d.a;
        object = ((j)object).u((h)object2);
        object2 = new LoginPhoneViewModel$e(this);
        object = ((j)object).n((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginPhoneViewModel$f(this, string2);
        ((j)object).subscribe((o)object2);
    }

    public final LiveData t() {
        return this.k;
    }

    public final LiveData u() {
        return this.e;
    }

    public final LiveData v() {
        return this.h;
    }

    public final void w() {
        Object object = this.b();
        String string2 = "phone";
        boolean bl = (object = ((Context)object).getSystemService(string2)) instanceof TelephonyManager;
        if (bl) {
            object = ((TelephonyManager)object).getSimOperator();
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            LoginPhoneViewModel$getCountry$1 loginPhoneViewModel$getCountry$1 = new LoginPhoneViewModel$getCountry$1(this, (String)object, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, loginPhoneViewModel$getCountry$1, n8, null);
        } else {
            object = this.b;
            ((b0)object).q(null);
        }
    }

    public final LiveData y() {
        return this.b;
    }
}

