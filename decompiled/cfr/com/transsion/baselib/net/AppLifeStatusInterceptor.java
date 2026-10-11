/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import ak.k;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.transsion.baselib.net.AppLifeStatusInterceptor$a;
import com.transsion.baselib.net.AppLifeStatusInterceptor$b;
import com.transsion.baselib.net.AppLifeStatusInterceptor$requestForBackToForeground$1;
import com.transsion.baselib.net.a;
import com.transsion.baselib.net.b;
import com.transsion.baselib.net.c;
import com.transsion.baselib.net.f;
import com.transsion.baselib.net.g;
import com.transsion.baselib.report.l;
import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import okhttp3.Interceptor;
import okhttp3.Interceptor$Chain;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

public final class AppLifeStatusInterceptor
implements Interceptor {
    public static final AppLifeStatusInterceptor$a e;
    private final AtomicBoolean a;
    private final AtomicBoolean b;
    private final Lazy c;
    private final HashSet d;

    static {
        AppLifeStatusInterceptor$a appLifeStatusInterceptor$a;
        e = appLifeStatusInterceptor$a = new AppLifeStatusInterceptor$a(null);
    }

    public AppLifeStatusInterceptor() {
        HashSet<String> hashSet = new HashSet<String>(false);
        this.a = hashSet;
        hashSet = new HashSet<String>(false);
        this.b = hashSet;
        hashSet = new HashSet<String>();
        hashSet = LazyKt.b((Function0)((Object)hashSet));
        this.c = hashSet;
        this.d = hashSet = new HashSet<String>();
        hashSet.add("/wefeed-mobile-bff/message/push/local/list");
        hashSet.add("/wefeed-mobile-bff/subject-api/get-ext-captions");
        hashSet.add("/wefeed-mobile-bff/app/config");
        hashSet.add("/wefeed-mobile-bff/live/sub-upcomming-match");
        hashSet.add("/wefeed-mobile-bff/subject-api/widget");
        hashSet.add("/wefeed-mobile-bff/app/check-update");
        this.f();
    }

    public static /* synthetic */ void a(String string2, String string3) {
        AppLifeStatusInterceptor.j(string2, string3);
    }

    public static /* synthetic */ void b(String string2) {
        AppLifeStatusInterceptor.k(string2);
    }

    public static /* synthetic */ Handler c() {
        return AppLifeStatusInterceptor.h();
    }

    public static /* synthetic */ void d(String string2, String string3) {
        AppLifeStatusInterceptor.i(string2, string3);
    }

    public static final /* synthetic */ void e(AppLifeStatusInterceptor appLifeStatusInterceptor) {
        appLifeStatusInterceptor.m();
    }

    private final void f() {
        l l8 = l.a;
        AppLifeStatusInterceptor$b appLifeStatusInterceptor$b = new AppLifeStatusInterceptor$b(this);
        l8.g(appLifeStatusInterceptor$b);
    }

    private static final Handler h() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void i(String string2, String string3) {
        Activity activity = l.a.o();
        boolean bl = activity instanceof FragmentActivity;
        if (bl && !(bl = (activity = (FragmentActivity)activity).isDestroyed()) && !(bl = activity.isFinishing())) {
            bl = false;
            Object object = new Object[]{};
            Class<g> clazz = g.class;
            if ((object = (g)TheRouter.d(clazz, (Object[])object)) != null) {
                object.a((FragmentActivity)activity, string2, string3);
            }
        }
    }

    private static final void j(String string2, String string3) {
        k.p(TheRouter.c("/main/page_not_available").K("message", string2).K("reason", string3));
    }

    private static final void k(String string2) {
        k.p(TheRouter.c("/main/page_not_available").K("reason", string2));
    }

    private final Triple l(String object) {
        Object object2;
        String string2;
        int n8;
        Object object3;
        String string3;
        block10: {
            string3 = "";
            object3 = new JSONObject((String)object);
            object = "code";
            n8 = ((JSONObject)object3).optInt((String)object, 0);
            string2 = "message";
            string2 = ((JSONObject)object3).optString(string2, string3);
            if (string2 == null) {
                string2 = string3;
            }
            object2 = "reason";
            object3 = ((JSONObject)object3).optString((String)object2, string3);
            if (object3 != null) break block10;
            object3 = string3;
        }
        object = n8;
        try {
            object2 = new Triple(object, string2, object3);
        }
        catch (Exception exception) {
            object = 0;
            object2 = new Triple(object, string3, string3);
        }
        return object2;
    }

    private final void m() {
        AtomicBoolean atomicBoolean = this.a;
        boolean bl = atomicBoolean.get();
        if (bl) {
            this.a.set(false);
            n0 n02 = o0.a(y0.b());
            bl = false;
            atomicBoolean = null;
            AppLifeStatusInterceptor$requestForBackToForeground$1 appLifeStatusInterceptor$requestForBackToForeground$1 = new AppLifeStatusInterceptor$requestForBackToForeground$1(null);
            int n8 = 3;
            i.d(n02, null, null, appLifeStatusInterceptor$requestForBackToForeground$1, n8, null);
        }
    }

    private final boolean n(Interceptor$Chain object) {
        AtomicBoolean atomicBoolean;
        Object object2 = l.a;
        boolean bl = ((l)object2).q();
        if (bl && ((bl = ((l)object2).w()) || !(bl = (atomicBoolean = f.a.b()).get())) && !(bl = ((l)object2).s())) {
            boolean bl2;
            object = Uri.parse(object.request().url().toString()).getPath();
            boolean bl3 = ((l)object2).w();
            if (!bl3 && (bl2 = CollectionsKt.b0((Iterable)(object2 = this.d), object))) {
                return false;
            }
            object = this.a;
            bl3 = true;
            ((AtomicBoolean)object).set(bl3);
            return bl3;
        }
        return false;
    }

    public final Handler g() {
        return (Handler)this.c.getValue();
    }

    public Response intercept(Interceptor$Chain object) {
        Intrinsics.h(object, "chain");
        String[] stringArray = object.request();
        int n8 = this.n((Interceptor$Chain)object);
        int n9 = 1;
        if (n8 == 0) {
            int n10;
            object = object.proceed((Request)stringArray);
            long l8 = Long.MAX_VALUE;
            stringArray = ((Response)object).peekBody(l8).string();
            stringArray = this.l((String)stringArray);
            Object object2 = (Number)stringArray.component1();
            n8 = ((Number)object2).intValue();
            String string2 = (String)stringArray.component2();
            stringArray = (String)stringArray.component3();
            int n11 = ((Response)object).code();
            if (n11 != (n10 = 471) && n8 != n10) {
                n9 = ((Response)object).code();
                if (n9 != (n11 = 472) && n8 != n11) {
                    int n12;
                    n9 = ((Response)object).code();
                    if ((n9 == (n12 = 403) || n8 == n12) && (n8 = (int)(((l)(object2 = l.a)).q() ? 1 : 0)) == 0) {
                        object2 = this.g();
                        c c9 = new c((String)stringArray);
                        ((Handler)object2).post(c9);
                    }
                } else {
                    object2 = l.a;
                    n8 = ((l)object2).q() ? 1 : 0;
                    if (n8 == 0) {
                        object2 = this.g();
                        b b9 = new b(string2, (String)stringArray);
                        ((Handler)object2).post(b9);
                    }
                }
            } else {
                object2 = l.a;
                n8 = ((l)object2).q() ? 1 : 0;
                if (n8 == 0) {
                    object2 = this.b;
                    n11 = 0;
                    n8 = ((AtomicBoolean)object2).compareAndSet(false, n9 != 0) ? 1 : 0;
                    if (n8 != 0) {
                        object2 = this.g();
                        a a9 = new a(string2, (String)stringArray);
                        ((Handler)object2).post(a9);
                    }
                }
            }
            return object;
        }
        object = lg.a.a;
        stringArray = stringArray.url();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLifeStatusInterceptor response ");
        stringBuilder.append((Object)null);
        stringBuilder.append(" : ");
        stringBuilder.append(stringArray);
        stringBuilder.append(" is Background request cancel ");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        ((a$a)object).p("HttpTag", stringArray, n9 != 0);
        object = new IOException("is Background request cancel");
        throw object;
    }
}

