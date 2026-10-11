package com.transsion.baselib.report;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.c;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.therouter.TheRouter;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jb.a;
import jb.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nb.i;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f1667a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f1668b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private static final Regex f1669c = new Regex("VmSize:\\s*(\\d+)\\s*kB");

    /* renamed from: d  reason: collision with root package name */
    private static final Regex f1670d = new Regex("VmRSS:\\s*(\\d+)\\s*kB");

    private e() {
    }

    private final String d(long j11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf((((float) j11) / 1024.0f) / 1024.0f)}, 1));
        Intrinsics.g(format, "format(...)");
        return format + AppInstalledBean.APP_INSTALLED_BEAN_SOURCE_MB;
    }

    private final void e(File file, Charset charset, Function1 function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            TextStreamsKt.c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), function1);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r42 = Result.m4exceptionOrNullimpl(obj);
        if (r42 != null) {
            r42.printStackTrace();
        }
    }

    static /* synthetic */ void f(e eVar, File file, Charset charset, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = Charsets.f74831b;
        }
        eVar.e(file, charset, function1);
    }

    private final Debug.MemoryInfo h(Context context) {
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("activity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
        Intrinsics.g(processMemoryInfo, "getProcessMemoryInfo(...)");
        return processMemoryInfo[0];
    }

    private final String i(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((float) i11) / 1024.0f)}, 1));
        Intrinsics.g(format, "format(...)");
        return format + AppInstalledBean.APP_INSTALLED_BEAN_SOURCE_MB;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi j() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final int k(Regex regex, String str) {
        List a11;
        String str2;
        MatchResult matchEntire = regex.matchEntire(StringsKt.n1(str).toString());
        if (matchEntire == null || (a11 = matchEntire.a()) == null || (str2 = (String) CollectionsKt.l0(a11, 1)) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    /* access modifiers changed from: private */
    public static final Unit m(Bundle bundle, String str) {
        Intrinsics.h(str, "line");
        if (StringsKt.W(str, "VmSize", false, 2, (Object) null)) {
            if (bundle != null) {
                e eVar = f1667a;
                bundle.putString("vss", eVar.i(eVar.k(f1669c, str)));
            }
        } else if (StringsKt.W(str, "VmRSS", false, 2, (Object) null) && bundle != null) {
            e eVar2 = f1667a;
            bundle.putString("rss", eVar2.i(eVar2.k(f1670d, str)));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o(b bVar, String str) {
        Intrinsics.h(str, "line");
        if (StringsKt.W(str, "VmSize", false, 2, (Object) null)) {
            e eVar = f1667a;
            bVar.c("vss", eVar.i(eVar.k(f1669c, str)));
        } else if (StringsKt.W(str, "VmRSS", false, 2, (Object) null)) {
            e eVar2 = f1667a;
            bVar.c("rss", eVar2.i(eVar2.k(f1670d, str)));
        }
        return Unit.f74408a;
    }

    public final ILoginApi g() {
        return (ILoginApi) f1668b.getValue();
    }

    public final void l(String str, Bundle bundle, Context context) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        FirebaseAnalytics a11 = a.a(c.f39111a);
        Debug.MemoryInfo h11 = h(context);
        if (h11 != null) {
            if (bundle != null) {
                bundle.putString("max_heap", f1667a.d(Runtime.getRuntime().maxMemory()));
            }
            if (bundle != null) {
                bundle.putString("total_heap", f1667a.d(Runtime.getRuntime().totalMemory()));
            }
            if (bundle != null) {
                bundle.putString("free_heap", f1667a.d(Runtime.getRuntime().freeMemory()));
            }
            if (bundle != null) {
                bundle.putString("native_pss", f1667a.i(h11.nativePss));
            }
            if (bundle != null) {
                bundle.putString("other_pss", f1667a.i(h11.otherPss));
            }
            f(f1667a, new File("/proc/self/status"), (Charset) null, new c(bundle), 1, (Object) null);
        }
        a11.logEvent(str, bundle);
    }

    public final void n(String str, Long l11, Context context) {
        Intrinsics.h(str, "screenName");
        FirebaseAnalytics a11 = a.a(c.f39111a);
        b bVar = new b();
        bVar.c("screen_name", str);
        bVar.c("screen_class", str);
        if (l11 != null) {
            bVar.b("engagement_time_msec", l11.longValue());
            e eVar = f1667a;
            Debug.MemoryInfo h11 = eVar.h(context);
            if (h11 != null) {
                bVar.c("max_heap", eVar.d(Runtime.getRuntime().maxMemory()));
                bVar.c("total_heap", eVar.d(Runtime.getRuntime().totalMemory()));
                bVar.c("free_heap", eVar.d(Runtime.getRuntime().freeMemory()));
                bVar.c("native_pss", eVar.i(h11.nativePss));
                bVar.c("other_pss", eVar.i(h11.otherPss));
                f(eVar, new File("/proc/self/status"), (Charset) null, new d(bVar), 1, (Object) null);
            }
        }
        a11.logEvent("screen_view", bVar.a());
    }

    public final void p(boolean z10) {
        FirebaseAnalytics instance = FirebaseAnalytics.getInstance(Utils.a());
        Intrinsics.g(instance, "getInstance(...)");
        instance.setAnalyticsCollectionEnabled(z10);
        FirebaseCrashlytics a11 = i.a(c.f39111a);
        a11.setCrashlyticsCollectionEnabled(z10);
        a11.setCustomKey("original_vs", "4.0.20.0813.05");
    }

    public final void q() {
        String str;
        UserInfo i11;
        ILoginApi g11 = g();
        if (g11 == null || (i11 = g11.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String string = bVar.b().getString("firebase_id", "");
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str)) {
                    str = ih.b.f2362a.h();
                } else {
                    str = string;
                }
            }
            bVar.b().putString("firebase_id", str);
            string = str;
        }
        FirebaseAnalytics instance = FirebaseAnalytics.getInstance(Utils.a());
        Intrinsics.g(instance, "getInstance(...)");
        instance.setUserId(string);
        FirebaseCrashlytics a11 = i.a(c.f39111a);
        if (string != null) {
            a11.setUserId(string);
        }
    }
}
