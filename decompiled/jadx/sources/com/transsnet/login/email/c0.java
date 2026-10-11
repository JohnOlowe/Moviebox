package com.transsnet.login.email;

import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsnet.login.email.a;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* compiled from: source */
public final class c0 extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f72280a = LazyKt.b(new b0());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f72281b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f72282c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f72283d = new b0();

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f72284a;

        a(String str) {
            this.f72284a = str;
        }

        /* renamed from: a */
        public final RequestBody apply(String str) {
            Intrinsics.h(str, "it");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mail", this.f72284a);
            RequestBody.Companion companion = RequestBody.Companion;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.g(jSONObject2, "toString(...)");
            return companion.create(jSONObject2, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f72285a;

        b(c0 c0Var) {
            this.f72285a = c0Var;
        }

        /* renamed from: a */
        public final m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return a.C0773a.a(this.f72285a.k(), requestBody, (String) null, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c0 f72286d;

        c(c0 c0Var) {
            this.f72286d = c0Var;
        }

        public void a(String str, String str2) {
            if (str2 != null) {
                uh.b.f35468a.e(str2);
            }
            this.f72286d.f72281b.q((Object) null);
        }

        /* renamed from: e */
        public void c(LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
            super.c(loginCheckPhoneExistResult);
            this.f72286d.f72281b.q(loginCheckPhoneExistResult);
        }
    }

    /* compiled from: source */
    static final class d implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JSONObject f72287a;

        d(JSONObject jSONObject) {
            this.f72287a = jSONObject;
        }

        /* renamed from: a */
        public final RequestBody apply(JSONObject jSONObject) {
            Intrinsics.h(jSONObject, "it");
            RequestBody.Companion companion = RequestBody.Companion;
            String jSONObject2 = this.f72287a.toString();
            Intrinsics.g(jSONObject2, "toString(...)");
            return companion.create(jSONObject2, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class e implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f72288a;

        e(c0 c0Var) {
            this.f72288a = c0Var;
        }

        /* renamed from: a */
        public final m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return a.C0773a.b(this.f72288a.k(), requestBody, (String) null, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c0 f72289d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f72290e;

        f(c0 c0Var, String str) {
            this.f72289d = c0Var;
            this.f72290e = str;
        }

        public void a(String str, String str2) {
            if (str2 != null) {
                uh.b.f35468a.e(str2);
            }
            this.f72289d.f72282c.q((Object) null);
        }

        /* renamed from: e */
        public void c(String str) {
            super.c(str);
            vy.f.f77430a.b().putLong(this.f72290e, SystemClock.elapsedRealtime());
            this.f72289d.f72282c.q(this.f72290e);
        }
    }

    public static /* synthetic */ void i(c0 c0Var, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        c0Var.h(str, i11);
    }

    /* access modifiers changed from: private */
    public final a k() {
        return (a) this.f72280a.getValue();
    }

    /* access modifiers changed from: private */
    public static final a l() {
        return (a) zg.c.f2522e.a().h(a.class);
    }

    public final void f(String str) {
        Intrinsics.h(str, "email");
        j.t(str).u(new a(str)).n(new b(this)).f(sg.d.f27513a.c()).subscribe(new c(this));
    }

    public final LiveData g() {
        return this.f72281b;
    }

    public final void h(String str, int i11) {
        Intrinsics.h(str, "email");
        long elapsedRealtime = SystemClock.elapsedRealtime() - vy.f.f77430a.b().getLong(str, 0);
        if (0 > elapsedRealtime || elapsedRealtime >= 60000) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mail", str);
            jSONObject.put(NativeComponentConstants.KEY_COMPONENT_TYPE, i11);
            jSONObject.put("authType", 1);
            j.t(jSONObject).u(new d(jSONObject)).n(new e(this)).f(sg.d.f27513a.c()).subscribe(new f(this, str));
            return;
        }
        this.f72282c.q(str);
    }

    public final LiveData j() {
        return this.f72282c;
    }
}
