package com.transsion.baselib.net;

import ak.k;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

/* compiled from: source */
public final class AppLifeStatusInterceptor implements Interceptor {

    /* renamed from: e  reason: collision with root package name */
    public static final a f1652e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f1653a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f1654b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f1655c = LazyKt.b(new d());

    /* renamed from: d  reason: collision with root package name */
    private final HashSet f1656d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AppLifeStatusInterceptor f52557a;

        b(AppLifeStatusInterceptor appLifeStatusInterceptor) {
            this.f52557a = appLifeStatusInterceptor;
        }

        public void onBackgroundStatusChange(boolean z10) {
            if (!z10) {
                com.transsion.baselib.report.launch.b.f1681a.b().putLong("record_latest_foreground_time", System.currentTimeMillis());
                f.f52564a.b().set(true);
                this.f52557a.m();
            }
        }
    }

    public AppLifeStatusInterceptor() {
        HashSet hashSet = new HashSet();
        this.f1656d = hashSet;
        hashSet.add("/wefeed-mobile-bff/message/push/local/list");
        hashSet.add("/wefeed-mobile-bff/subject-api/get-ext-captions");
        hashSet.add("/wefeed-mobile-bff/app/config");
        hashSet.add("/wefeed-mobile-bff/live/sub-upcomming-match");
        hashSet.add("/wefeed-mobile-bff/subject-api/widget");
        hashSet.add("/wefeed-mobile-bff/app/check-update");
        f();
    }

    private final void f() {
        l.f1671a.g(new b(this));
    }

    /* access modifiers changed from: private */
    public static final Handler h() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final void i(String str, String str2) {
        Activity o11 = l.f1671a.o();
        if (o11 instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) o11;
            if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                g gVar = (g) TheRouter.d(g.class, new Object[0]);
                if (gVar != null) {
                    gVar.a(fragmentActivity, str, str2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j(String str, String str2) {
        k.p(TheRouter.c("/main/page_not_available").K("message", str).K("reason", str2));
    }

    /* access modifiers changed from: private */
    public static final void k(String str) {
        k.p(TheRouter.c("/main/page_not_available").K("reason", str));
    }

    private final Triple l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("code", 0);
            String optString = jSONObject.optString("message", "");
            if (optString == null) {
                optString = "";
            }
            String optString2 = jSONObject.optString("reason", "");
            if (optString2 == null) {
                optString2 = "";
            }
            return new Triple(Integer.valueOf(optInt), optString, optString2);
        } catch (Exception unused) {
            return new Triple(0, "", "");
        }
    }

    /* access modifiers changed from: private */
    public final void m() {
        if (this.f1653a.get()) {
            this.f1653a.set(false);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AppLifeStatusInterceptor$requestForBackToForeground$1((Continuation<? super AppLifeStatusInterceptor$requestForBackToForeground$1>) null), 3, (Object) null);
        }
    }

    private final boolean n(Interceptor.Chain chain) {
        l lVar = l.f1671a;
        if (!lVar.q() || ((!lVar.w() && f.f52564a.b().get()) || lVar.s())) {
            return false;
        }
        String path = Uri.parse(chain.request().url().toString()).getPath();
        if (!lVar.w() && CollectionsKt.b0(this.f1656d, path)) {
            return false;
        }
        this.f1653a.set(true);
        return true;
    }

    public final Handler g() {
        return (Handler) this.f1655c.getValue();
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.h(chain, "chain");
        Request request = chain.request();
        if (!n(chain)) {
            Response proceed = chain.proceed(request);
            Triple l11 = l(proceed.peekBody(Long.MAX_VALUE).string());
            int intValue = ((Number) l11.component1()).intValue();
            String str = (String) l11.component2();
            String str2 = (String) l11.component3();
            if (proceed.code() == 471 || intValue == 471) {
                if (!l.f1671a.q() && this.f1654b.compareAndSet(false, true)) {
                    g().post(new a(str, str2));
                }
            } else if (proceed.code() == 472 || intValue == 472) {
                if (!l.f1671a.q()) {
                    g().post(new b(str, str2));
                }
            } else if ((proceed.code() == 403 || intValue == 403) && !l.f1671a.q()) {
                g().post(new c(str2));
            }
            return proceed;
        }
        a.C0299a aVar = lg.a.f27369a;
        HttpUrl url = request.url();
        aVar.p("HttpTag", new String[]{"AppLifeStatusInterceptor response " + null + " : " + url + " is Background request cancel "}, true);
        throw new IOException("is Background request cancel");
    }
}
