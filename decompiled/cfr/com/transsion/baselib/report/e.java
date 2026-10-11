/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.report.b;
import com.transsion.baselib.report.c;
import com.transsion.baselib.report.d;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jb.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nb.i;

public final class e {
    public static final e a;
    private static final Lazy b;
    private static final Regex c;
    private static final Regex d;

    static {
        Object object = new e();
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
        c = object = new Regex("VmSize:\\s*(\\d+)\\s*kB");
        d = object = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
    }

    private e() {
    }

    public static /* synthetic */ Unit a(Bundle bundle, String string2) {
        return e.m(bundle, string2);
    }

    public static /* synthetic */ Unit b(jb.b b9, String string2) {
        return e.o(b9, string2);
    }

    public static /* synthetic */ ILoginApi c() {
        return e.j();
    }

    private final String d(long l8) {
        Object object = StringCompanionObject.a;
        object = Locale.ENGLISH;
        float f9 = l8;
        float f10 = 1024.0f;
        Object object2 = Float.valueOf(f9 / f10 / f10);
        int n8 = 1;
        Object[] objectArray = new Object[n8];
        objectArray[0] = object2;
        object2 = Arrays.copyOf(objectArray, n8);
        object2 = String.format((Locale)object, "%.1f", object2);
        Intrinsics.g(object2, "format(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append("MB");
        return stringBuilder.toString();
    }

    private final void e(File object, Charset object2, Function1 function1) {
        Object object3 = Result.Companion;
        FileInputStream fileInputStream = new FileInputStream((File)object);
        InputStreamReader inputStreamReader = new InputStreamReader((InputStream)fileInputStream, (Charset)object2);
        object3 = new BufferedReader(inputStreamReader);
        TextStreamsKt.c((Reader)object3, function1);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            ((Throwable)object).printStackTrace();
        }
    }

    static /* synthetic */ void f(e e9, File file, Charset charset, Function1 function1, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            charset = Charsets.b;
        }
        e9.e(file, charset, function1);
    }

    private final Debug.MemoryInfo h(Context memoryInfoArray) {
        if (memoryInfoArray != null) {
            memoryInfoArray = memoryInfoArray.getSystemService("activity");
            Intrinsics.f(memoryInfoArray, "null cannot be cast to non-null type android.app.ActivityManager");
            memoryInfoArray = (ActivityManager)memoryInfoArray;
            Object object = new ActivityManager.MemoryInfo();
            memoryInfoArray.getMemoryInfo((ActivityManager.MemoryInfo)object);
            int n8 = Process.myPid();
            object = new int[]{n8};
            memoryInfoArray = memoryInfoArray.getProcessMemoryInfo((int[])object);
            Intrinsics.g(memoryInfoArray, "getProcessMemoryInfo(...)");
            return memoryInfoArray[0];
        }
        return null;
    }

    private final String i(int n8) {
        Object object = StringCompanionObject.a;
        object = Locale.ENGLISH;
        Object object2 = Float.valueOf((float)n8 / 1024.0f);
        int n9 = 1;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object2;
        object2 = Arrays.copyOf(objectArray, n9);
        object2 = String.format((Locale)object, "%.1f", object2);
        Intrinsics.g(object2, "format(...)");
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append("MB");
        return ((StringBuilder)object).toString();
    }

    private static final ILoginApi j() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final int k(Regex object, String string2) {
        int n8;
        int n9;
        if ((object = ((Regex)object).matchEntire(string2 = ((Object)StringsKt.n1(string2)).toString())) != null && (object = object.a()) != null && (object = (String)CollectionsKt.l0((List)object, n9 = 1)) != null) {
            n8 = Integer.parseInt((String)object);
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    private static final Unit m(Bundle bundle, String string2) {
        Intrinsics.h(string2, "line");
        Object object = "VmSize";
        Regex regex = null;
        int n8 = 2;
        boolean bl = StringsKt.W(string2, (String)object, false, n8, null);
        if (bl) {
            if (bundle != null) {
                object = a;
                regex = c;
                int n9 = super.k(regex, string2);
                string2 = super.i(n9);
                object = "vss";
                bundle.putString((String)object, string2);
            }
        } else {
            object = "VmRSS";
            bl = StringsKt.W(string2, (String)object, false, n8, null);
            if (bl && bundle != null) {
                object = a;
                regex = d;
                int n10 = super.k(regex, string2);
                string2 = super.i(n10);
                object = "rss";
                bundle.putString((String)object, string2);
            }
        }
        return Unit.a;
    }

    private static final Unit o(jb.b b9, String string2) {
        Intrinsics.h(string2, "line");
        Object object = "VmSize";
        Regex regex = null;
        int n8 = 2;
        boolean bl = StringsKt.W(string2, (String)object, false, n8, null);
        if (bl) {
            object = a;
            regex = c;
            int n9 = super.k(regex, string2);
            string2 = super.i(n9);
            object = "vss";
            b9.c((String)object, string2);
        } else {
            object = "VmRSS";
            bl = StringsKt.W(string2, (String)object, false, n8, null);
            if (bl) {
                object = a;
                regex = d;
                int n10 = super.k(regex, string2);
                string2 = super.i(n10);
                object = "rss";
                b9.c((String)object, string2);
            }
        }
        return Unit.a;
    }

    public final ILoginApi g() {
        return (ILoginApi)b.getValue();
    }

    public final void l(String string2, Bundle bundle, Context object) {
        Intrinsics.h(string2, "event");
        FirebaseAnalytics firebaseAnalytics = jb.a.a(com.google.firebase.c.a);
        object = this.h((Context)object);
        if (object != null) {
            Object object2;
            long l8;
            Object object3;
            if (bundle != null) {
                object3 = a;
                l8 = Runtime.getRuntime().maxMemory();
                object3 = ((e)object3).d(l8);
                object2 = "max_heap";
                bundle.putString((String)object2, (String)object3);
            }
            if (bundle != null) {
                object3 = a;
                l8 = Runtime.getRuntime().totalMemory();
                object3 = ((e)object3).d(l8);
                object2 = "total_heap";
                bundle.putString((String)object2, (String)object3);
            }
            if (bundle != null) {
                object3 = a;
                l8 = Runtime.getRuntime().freeMemory();
                object3 = super.d(l8);
                object2 = "free_heap";
                bundle.putString((String)object2, (String)object3);
            }
            if (bundle != null) {
                object3 = a;
                int n8 = ((Debug.MemoryInfo)object).nativePss;
                object3 = super.i(n8);
                object2 = "native_pss";
                bundle.putString((String)object2, (String)object3);
            }
            if (bundle != null) {
                object3 = a;
                int n9 = ((Debug.MemoryInfo)object).otherPss;
                object = super.i(n9);
                object3 = "other_pss";
                bundle.putString((String)object3, (String)object);
            }
            object2 = a;
            object = "/proc/self/status";
            File file = new File((String)object);
            c c9 = new c(bundle);
            int n10 = 1;
            e.f((e)object2, file, null, c9, n10, null);
        }
        firebaseAnalytics.logEvent(string2, bundle);
    }

    public final void n(String object, Long object2, Context object3) {
        Intrinsics.h(object, "screenName");
        FirebaseAnalytics firebaseAnalytics = jb.a.a(com.google.firebase.c.a);
        jb.b b9 = new jb.b();
        b9.c("screen_name", (String)object);
        String string2 = "screen_class";
        b9.c(string2, (String)object);
        if (object2 != null) {
            long l8 = ((Number)object2).longValue();
            string2 = "engagement_time_msec";
            b9.b(string2, l8);
            e e9 = a;
            object = e9.h((Context)object3);
            if (object != null) {
                long l9 = Runtime.getRuntime().maxMemory();
                object2 = e9.d(l9);
                b9.c("max_heap", (String)object2);
                l9 = Runtime.getRuntime().totalMemory();
                object2 = e9.d(l9);
                b9.c("total_heap", (String)object2);
                l9 = Runtime.getRuntime().freeMemory();
                object2 = e9.d(l9);
                b9.c("free_heap", (String)object2);
                int n8 = ((Debug.MemoryInfo)object).nativePss;
                object2 = e9.i(n8);
                object3 = "native_pss";
                b9.c((String)object3, (String)object2);
                int n9 = ((Debug.MemoryInfo)object).otherPss;
                object = e9.i(n9);
                object2 = "other_pss";
                b9.c((String)object2, (String)object);
                object = "/proc/self/status";
                File file = new File((String)object);
                d d9 = new d(b9);
                int n10 = 1;
                e.f(e9, file, null, d9, n10, null);
            }
        }
        object = b9.a();
        firebaseAnalytics.logEvent("screen_view", (Bundle)object);
    }

    public final void p(boolean bl) {
        Object object = FirebaseAnalytics.getInstance(Utils.a());
        Intrinsics.g(object, "getInstance(...)");
        ((FirebaseAnalytics)object).setAnalyticsCollectionEnabled(bl);
        object = i.a(com.google.firebase.c.a);
        ((FirebaseCrashlytics)object).setCrashlyticsCollectionEnabled(bl);
        ((FirebaseCrashlytics)object).setCustomKey("original_vs", "4.0.20.0813.05");
    }

    public final void q() {
        boolean bl;
        Object object = this.g();
        if (object != null && (object = object.i()) != null) {
            object = ((UserInfo)object).getUserId();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = com.transsion.baselib.report.launch.b.a;
        Object object3 = ((com.transsion.baselib.report.launch.b)object2).b();
        String string2 = "";
        String string3 = "firebase_id";
        object3 = ((MMKV)object3).getString(string3, string2);
        boolean bl2 = TextUtils.isEmpty((CharSequence)object3);
        if (bl2) {
            bl2 = TextUtils.isEmpty((CharSequence)object);
            if (bl2) {
                bl = TextUtils.isEmpty((CharSequence)object);
                object = bl ? ih.b.a.h() : object3;
            }
            object2 = ((com.transsion.baselib.report.launch.b)object2).b();
            ((MMKV)object2).putString(string3, (String)object);
            object3 = object;
        }
        object = FirebaseAnalytics.getInstance(Utils.a());
        object2 = "getInstance(...)";
        Intrinsics.g(object, (String)object2);
        ((FirebaseAnalytics)object).setUserId((String)object3);
        object = i.a(com.google.firebase.c.a);
        if (object3 != null) {
            ((FirebaseCrashlytics)object).setUserId((String)object3);
        }
    }
}

