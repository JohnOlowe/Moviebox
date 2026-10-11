/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baseui.R$layout;
import com.transsnet.login.LoginLikeActivity;
import com.transsnet.login.R$string;
import com.transsnet.login.m;
import com.transsnet.login.n;
import com.transsnet.login.o;
import com.transsnet.login.p;
import com.transsnet.login.q;
import com.transsnet.login.r$a;
import com.transsnet.login.r$b;
import com.transsnet.login.r$c;
import com.transsnet.login.r$d;
import com.transsnet.login.r$e;
import com.transsnet.login.r$f;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import lz.h;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import uh.b;
import uh.b$a;
import vy.d;
import zg.c;

public final class r
implements ILoginApi {
    public static final r$a g;
    private static final Lazy h;
    private Context a;
    private final Object b;
    private volatile UserInfo c;
    private final List d;
    private final Lazy e;
    private final String f;

    static {
        Object object;
        g = object = new r$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        o o8 = new o();
        h = LazyKt.a((LazyThreadSafetyMode)((Object)object), o8);
    }

    public r() {
        Object object;
        this.b = object = new Object();
        this.c = object = this.I("create");
        object = new CopyOnWriteArrayList();
        this.d = object;
        object = new m();
        this.e = object = LazyKt.b((Function0)object);
        object = this.c;
        this.S((UserInfo)object);
        r.K(this, "created", null, 2, null);
        this.f = "X-User";
    }

    public static final /* synthetic */ void A(r r8, UserInfo userInfo) {
        r8.O(userInfo);
    }

    public static final /* synthetic */ void B(r r8, UserInfo userInfo) {
        r8.T(userInfo);
    }

    private final WeakReference C(a a9) {
        boolean bl;
        Iterator iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            WeakReference weakReference = (WeakReference)iterator.next();
            a a10 = (a)weakReference.get();
            if (a10 == null || a10 != a9) continue;
            return weakReference;
        }
        return null;
    }

    private final UserInfo D(String string2) {
        Object object = this.c;
        if (object != null) {
            return object;
        }
        object = this.b;
        synchronized (object) {
            Throwable throwable22;
            block24: {
                UserInfo userInfo;
                block22: {
                    block23: {
                        try {
                            userInfo = this.c;
                            if (userInfo != null) break block22;
                        }
                        catch (Throwable throwable22) {}
                        userInfo = this.I(string2);
                        if (userInfo == null) break block23;
                        this.c = userInfo;
                        this.S(userInfo);
                        a$a a$a = lg.a.a;
                        String string3 = "LoginProvider";
                        int bl = this.G();
                        String string4 = this.V(userInfo);
                        Object object2 = Thread.currentThread();
                        object2 = ((Thread)object2).getName();
                        StringBuilder stringBuilder = new StringBuilder();
                        String string5 = "restore memory from MMKV source=";
                        stringBuilder.append(string5);
                        stringBuilder.append(string2);
                        string2 = ", instance=";
                        stringBuilder.append(string2);
                        stringBuilder.append(bl);
                        string2 = ", user=";
                        stringBuilder.append(string2);
                        stringBuilder.append(string4);
                        string2 = ", thread=";
                        stringBuilder.append(string2);
                        stringBuilder.append((String)object2);
                        string2 = stringBuilder.toString();
                        boolean bl2 = true;
                        a$a.x(string3, string2, bl2);
                        break block22;
                        break block24;
                    }
                    userInfo = null;
                }
                return userInfo;
            }
            throw throwable22;
        }
    }

    private final az.a E() {
        return (az.a)this.e.getValue();
    }

    private static final az.a F() {
        return (az.a)zg.c.e.a().h(az.a.class);
    }

    private final int G() {
        return System.identityHashCode(this);
    }

    private static final ILoginApi H() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final UserInfo I(String string2) {
        boolean bl;
        Object object;
        Class<UserInfo> clazz;
        Object object2;
        Object object3;
        block8: {
            Throwable throwable2;
            block7: {
                block6: {
                    block5: {
                        object3 = "";
                        object2 = null;
                        try {
                            clazz = Result.Companion;
                            clazz = vy.d.a;
                            clazz = ((d)((Object)clazz)).b();
                            object = "login_user";
                            clazz = ((MMKV)((Object)clazz)).getString((String)object, (String)object3);
                            if (clazz != null) {
                                object3 = clazz;
                            }
                            boolean bl2 = StringsKt.q0((CharSequence)object3);
                            if (bl2 || (bl2 = Intrinsics.c(object3, clazz = "null"))) break block5;
                            clazz = UserInfo.class;
                            object3 = com.blankj.utilcode.util.o.d((String)object3, clazz);
                            object3 = (UserInfo)object3;
                            break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    object3 = null;
                }
                object3 = Result.constructor-impl(object3);
                break block8;
            }
            clazz = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        clazz = Result.exceptionOrNull-impl(object3);
        if (clazz != null) {
            object = lg.a.a;
            boolean bl3 = this.G();
            String string3 = Thread.currentThread().getName();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "loadUserInfo failed source=";
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            stringBuilder.append(", instance=");
            stringBuilder.append(bl3 ? 1 : 0);
            stringBuilder.append(", thread=");
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
            bl3 = true;
            string3 = "LoginProvider";
            ((a$a)object).h(string3, string2, (Throwable)((Object)clazz), bl3);
        }
        if (bl = Result.isFailure-impl(object3)) {
            return (UserInfo)object2;
        }
        object2 = object3;
        return (UserInfo)object2;
    }

    private final void J(String string2, UserInfo object) {
        a$a a$a = lg.a.a;
        int n8 = this.G();
        object = this.V((UserInfo)object);
        String string3 = Thread.currentThread().getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" instance=");
        stringBuilder.append(n8);
        stringBuilder.append(", user=");
        stringBuilder.append((String)object);
        stringBuilder.append(", thread=");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a$a.c("LoginProvider", string2, true);
    }

    static /* synthetic */ void K(r r8, String string2, UserInfo userInfo, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            userInfo = r8.c;
        }
        r8.J(string2, userInfo);
    }

    private final void M(String object) {
        Object object2 = this.c;
        Object object3 = this.b;
        synchronized (object3) {
            Object object4 = vy.d.a;
            object4 = ((d)object4).b();
            String string2 = "login_user";
            String string3 = "";
            ((MMKV)object4).putString(string2, string3);
            object4 = null;
            this.c = null;
            this.S(null);
            object4 = Unit.a;
            object3 = lg.a.a;
            int n8 = this.G();
            object2 = this.V((UserInfo)object2);
            string3 = Thread.currentThread().getName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("resetData reason=");
            stringBuilder.append((String)object);
            stringBuilder.append(", instance=");
            stringBuilder.append(n8);
            stringBuilder.append(", previous=");
            stringBuilder.append((String)object2);
            stringBuilder.append(", thread=");
            stringBuilder.append(string3);
            object = stringBuilder.toString();
            ((a$a)object3).x("LoginProvider", (String)object, true);
            object = new p(this);
            ThreadUtils.k((Runnable)object);
            return;
            finally {
            }
        }
    }

    private static final void N(r object) {
        boolean bl;
        object = ((Iterable)((r)object).d).iterator();
        while (bl = object.hasNext()) {
            a a9 = (a)((WeakReference)object.next()).get();
            if (a9 == null) continue;
            a9.onLogout();
        }
    }

    private final void O(UserInfo userInfo) {
        this.c(userInfo);
        n n8 = new n(this, userInfo);
        ThreadUtils.k(n8);
    }

    private static final void P(r object, UserInfo userInfo) {
        boolean bl;
        object = ((Iterable)((r)object).d).iterator();
        while (bl = object.hasNext()) {
            a a9 = (a)((WeakReference)object.next()).get();
            if (a9 == null) continue;
            a9.onLogin(userInfo);
        }
    }

    private final void Q() {
        b$a b$a = uh.b.a;
        int n8 = R$layout.base_layout_new_warn_toast;
        Object object = Utils.a();
        int n9 = R$string.login_signed_out_toast;
        object = ((Context)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        b$a.h(b$a, n8, (CharSequence)object, 17, 0, 0, 24, null);
        com.transsion.baselib.helper.a.a.c("toast", "signed_out");
    }

    private final void S(UserInfo object) {
        bh.a$a a$a = bh.a.a;
        if ((object = object != null ? ((UserInfo)object).getUserId() : null) == null) {
            object = "";
        }
        a$a.h((String)object);
    }

    private final void T(UserInfo userInfo) {
        this.c(userInfo);
        q q8 = new q(this, userInfo);
        ThreadUtils.k(q8);
    }

    private static final void U(r object, UserInfo userInfo) {
        boolean bl;
        object = ((Iterable)((r)object).d).iterator();
        while (bl = object.hasNext()) {
            a a9 = (a)((WeakReference)object.next()).get();
            if (a9 == null) continue;
            a9.onUpdateUserInfo(userInfo);
        }
    }

    private final String V(UserInfo object) {
        if (object == null) {
            object = "null";
        } else {
            boolean bl;
            String string2 = ((UserInfo)object).getUserId();
            int n8 = ((UserInfo)object).getUserType();
            object = ((UserInfo)object).getToken();
            boolean bl2 = true;
            if (object != null && (bl = object.length())) {
                bl = false;
                object = null;
            } else {
                bl = bl2;
            }
            bl ^= bl2;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "id=";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            stringBuilder.append(", type=");
            stringBuilder.append(n8);
            string2 = ", hasToken=";
            stringBuilder.append(string2);
            stringBuilder.append(bl);
            object = stringBuilder.toString();
        }
        return object;
    }

    public static /* synthetic */ void q(r r8) {
        r.N(r8);
    }

    public static /* synthetic */ ILoginApi r() {
        return r.H();
    }

    public static /* synthetic */ az.a s() {
        return r.F();
    }

    public static /* synthetic */ void t(r r8, UserInfo userInfo) {
        r.P(r8, userInfo);
    }

    public static /* synthetic */ void u(r r8, UserInfo userInfo) {
        r.U(r8, userInfo);
    }

    public static final /* synthetic */ UserInfo v(r r8, String string2) {
        return r8.D(string2);
    }

    public static final /* synthetic */ az.a w(r r8) {
        return r8.E();
    }

    public static final /* synthetic */ Lazy x() {
        return h;
    }

    public static final /* synthetic */ int y(r r8) {
        return r8.G();
    }

    public static final /* synthetic */ void z(r r8, String string2) {
        r8.M(string2);
    }

    public final void L() {
        j j8 = j.t("");
        Object object = r$d.a;
        j8 = j8.u((h)object);
        object = new r$e(this);
        j8 = j8.n((h)object);
        object = sg.d.a.c();
        j8 = j8.f((io.reactivex.rxjava3.core.n)object);
        object = new r$f(this);
        j8.subscribe((io.reactivex.rxjava3.core.o)object);
    }

    public void R() {
        this.M("token_expired");
    }

    public boolean a() {
        int n8;
        int n9;
        UserInfo userInfo = this.D("isLogin");
        int n10 = 0;
        if (userInfo != null && (n9 = userInfo.getUserType()) == (n8 = 1)) {
            n10 = n8;
        }
        return n10 != 0;
    }

    public String b() {
        Object object = Utils.a();
        int n8 = R$string.login_success;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(UserInfo userInfo) {
        Object object = this.b;
        synchronized (object) {
            try {
                this.c = userInfo;
                this.S(userInfo);
                Object object2 = vy.d.a;
                object2 = ((d)object2).b();
                String string2 = "login_user";
                String string3 = userInfo != null ? com.blankj.utilcode.util.o.j(userInfo) : null;
                if (string3 == null) {
                    string3 = "";
                }
                ((MMKV)object2).putString(string2, string3);
                // MONITOREXIT @DISABLED, blocks:[0, 1] lbl14 : MonitorExitStatement: MONITOREXIT : var2_3
                this.J("saveUserInfo", userInfo);
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void d() {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (!bl) {
            this.M("logout_without_network");
            return;
        }
        this.L();
    }

    public Country e() {
        return yy.a.a.b();
    }

    public void f(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        Object object = new StringBuilder();
        ((StringBuilder)object).append("fetchUserInfo start requestUserId=");
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        int n8 = 2;
        r.K(this, (String)object, null, n8, null);
        object = az.a$a.c(this.E(), string2, null, n8, null);
        Object object2 = qz.a.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = new r$b(this);
        object = ((j)object).u((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((io.reactivex.rxjava3.core.n)object2);
        object2 = new r$c(string2, this);
        ((j)object).subscribe((io.reactivex.rxjava3.core.o)object2);
    }

    public void g(a a9) {
        Intrinsics.h(a9, "listener");
        Object object = this.C(a9);
        if (object == null) {
            object = this.d;
            WeakReference<a> weakReference = new WeakReference<a>(a9);
            object.add(weakReference);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Response object) {
        Exception exception2;
        boolean bl;
        String string2;
        block8: {
            Object object2;
            Object object3;
            int n8;
            string2 = "LoginProvider";
            String string3 = "response";
            Intrinsics.h(object, string3);
            bl = true;
            try {
                int n9 = ((Response)object).code();
                n8 = 200;
                if (n9 != n8) {
                    n9 = ((Response)object).code();
                    if (n9 != (n8 = 401)) return;
                    a$a a$a = lg.a.a;
                    n8 = this.G();
                    Object object4 = ((Response)object).request();
                    object4 = ((Request)object4).method();
                    Object object5 = ((Response)object).request();
                    object5 = ((Request)object5).url();
                    object5 = ((HttpUrl)object5).host();
                    Object object6 = ((Response)object).request();
                    object6 = ((Request)object6).url();
                    object6 = ((HttpUrl)object6).encodedPath();
                    Object object7 = this.c;
                    object7 = this.V((UserInfo)object7);
                    Object object8 = Thread.currentThread();
                    object8 = ((Thread)object8).getName();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string4 = "HTTP 401 force logout, instance=";
                    stringBuilder.append(string4);
                    stringBuilder.append(n8);
                    String string5 = ", request=";
                    stringBuilder.append(string5);
                    stringBuilder.append((String)object4);
                    string5 = " ";
                    stringBuilder.append(string5);
                    stringBuilder.append((String)object5);
                    stringBuilder.append((String)object6);
                    string5 = ", user=";
                    stringBuilder.append(string5);
                    stringBuilder.append((String)object7);
                    string5 = ", thread=";
                    stringBuilder.append(string5);
                    stringBuilder.append((String)object8);
                    string5 = stringBuilder.toString();
                    a$a.x(string2, string5, bl);
                    this.R();
                    this.Q();
                    return;
                }
                object3 = ((Response)object).headers();
                object2 = this.f;
                n8 = TextUtils.isEmpty((CharSequence)(object3 = ((Headers)object3).get((String)object2))) ? 1 : 0;
                if (n8 != 0) {
                    return;
                }
                object2 = UserInfo.class;
                object3 = com.blankj.utilcode.util.o.d((String)object3, (Class)object2);
                object3 = (UserInfo)object3;
                object2 = this.c;
                if (object2 == null) {
                    Intrinsics.e(object3);
                    this.O((UserInfo)object3);
                    return;
                }
            }
            catch (Exception exception2) {
                break block8;
            }
            object2 = this.c;
            if (object2 != null) {
                object2 = ((UserInfo)object2).getToken();
            } else {
                n8 = 0;
                object2 = null;
            }
            String string6 = ((UserInfo)object3).getToken();
            n8 = TextUtils.equals((CharSequence)object2, string6) ? 1 : 0;
            if (n8 != 0) return;
            object2 = this.c;
            if (object2 != null) {
                object3 = ((UserInfo)object3).getToken();
                ((UserInfo)object2).setToken((String)object3);
            }
            object3 = this.c;
            this.c((UserInfo)object3);
            return;
        }
        a$a a$a = lg.a.a;
        int n10 = ((Response)object).code();
        int n11 = this.G();
        StringBuilder stringBuilder = new StringBuilder();
        String string7 = "checkTokenExpired failed code=";
        stringBuilder.append(string7);
        stringBuilder.append(n10);
        stringBuilder.append(", instance=");
        stringBuilder.append(n11);
        object = stringBuilder.toString();
        a$a.h(string2, (String)object, exception2, bl);
    }

    public UserInfo i() {
        return this.D("getUserInfo");
    }

    public void j(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, LoginLikeActivity.class);
        intent.setFlags(0x10000000);
        context.startActivity(intent);
    }

    public void k(Context object) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getApplicationContext();
        this.a = object;
        object = this.D("initialize");
        this.S((UserInfo)object);
        this.J("initialized", (UserInfo)object);
    }

    public Object l(UserInfo object, Continuation continuation) {
        this.O((UserInfo)object);
        object = ((UserInfo)object).getUserId();
        this.f((String)object);
        return Unit.a;
    }

    public void m(long l8) {
        vy.d.a.b().putLong("login_launch_first_state", l8);
    }

    public long n() {
        return vy.d.a.b().getLong("login_launch_first_state", 0L);
    }

    public Intent o(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, LoginLikeActivity.class);
        return intent;
    }

    public void p(a object) {
        Intrinsics.h(object, "listener");
        Collection collection = this.d;
        object = this.C((a)object);
        TypeIntrinsics.a(collection).remove(object);
    }
}

