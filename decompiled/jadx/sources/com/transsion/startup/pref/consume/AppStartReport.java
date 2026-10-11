package com.transsion.startup.pref.consume;

import android.app.ActivityManager;
import android.app.Application;
import android.os.SystemClock;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.miniapp.bridge.BluetoothBridge;
import com.transsion.baselib.report.h;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import ih.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import my.f;

/* compiled from: source */
public final class AppStartReport {

    /* renamed from: a  reason: collision with root package name */
    public static final AppStartReport f2065a = new AppStartReport();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static boolean f2066b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f2067c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Map f2068d = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final List f2069e = new ArrayList();

    private AppStartReport() {
    }

    /* access modifiers changed from: private */
    public final Map g() {
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        try {
            Result.Companion companion = Result.Companion;
            HashMap hashMap = new HashMap();
            Map map = f2068d;
            AppStartDotState appStartDotState = (AppStartDotState) map.get(AppStartDotState.APP_START);
            AppStartDotState appStartDotState2 = (AppStartDotState) map.get(AppStartDotState.APP_END);
            AppStartDotState appStartDotState3 = (AppStartDotState) map.get(AppStartDotState.MAIN_CREATE);
            AppStartDotState appStartDotState4 = (AppStartDotState) map.get(AppStartDotState.TRENDING_END);
            long j18 = 0;
            if (appStartDotState3 != null) {
                long timestamp = appStartDotState3.getTimestamp();
                if (appStartDotState2 != null) {
                    j17 = appStartDotState2.getTimestamp();
                } else {
                    j17 = appStartDotState3.getTimestamp();
                }
                j11 = timestamp - j17;
            } else {
                j11 = 0;
            }
            if (appStartDotState2 != null) {
                j12 = appStartDotState2.getTimestamp();
            } else {
                j12 = 0;
            }
            if (j12 <= 0 || j11 > 10000 || j11 <= 0) {
                obj = "warm";
            } else {
                obj = "cold";
            }
            boolean c11 = Intrinsics.c(obj, "warm");
            Object obj2 = AppStartDotState.TRENDING_END;
            Object obj3 = AppStartDotState.TRENDING_RENDER;
            if (c11) {
                if (appStartDotState4 != null) {
                    long timestamp2 = appStartDotState4.getTimestamp();
                    if (appStartDotState3 != null) {
                        j16 = appStartDotState3.getTimestamp();
                    } else {
                        j16 = appStartDotState4.getTimestamp();
                    }
                    j13 = timestamp2 - j16;
                } else {
                    j13 = 0;
                }
                hashMap.put("act_app_gap", "0");
            } else {
                if (appStartDotState4 != null) {
                    long timestamp3 = appStartDotState4.getTimestamp();
                    if (appStartDotState != null) {
                        j15 = appStartDotState.getTimestamp();
                    } else {
                        j15 = appStartDotState4.getTimestamp();
                    }
                    j14 = timestamp3 - j15;
                } else {
                    j14 = 0;
                }
                hashMap.put("act_app_gap", String.valueOf(j11));
                j13 = j14;
            }
            if (j13 <= 0) {
                return null;
            }
            hashMap.put("total_time", String.valueOf(j13));
            hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, h.f52571a.e());
            hashMap.put("model", obj);
            b bVar = b.f2362a;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            ActivityManager.MemoryInfo k11 = bVar.k(a11);
            Object obj4 = AppStartDotState.TRENDING_CREATE;
            Object obj5 = AppStartDotState.AD_RENDERING;
            hashMap.put("mem_size", String.valueOf(k11.totalMem));
            hashMap.put("low_memory", String.valueOf(k11.lowMemory));
            long j19 = 0;
            for (f a12 : DownloadSDCardUtil.f2278a.b()) {
                j19 += a12.a();
            }
            hashMap.put(BluetoothBridge.EXTEA_AVALIABLE, String.valueOf(j19));
            hashMap.put("cpu_size", String.valueOf(Runtime.getRuntime().availableProcessors()));
            boolean z10 = f2067c;
            if (z10) {
                hashMap.put("first_open", String.valueOf(z10));
            }
            if (appStartDotState != null) {
                j18 = appStartDotState.getTimestamp();
            }
            long j20 = j18;
            a aVar = new a(j20);
            hashMap.put(AppStartDotState.APP_START, "0");
            hashMap.put(AppStartDotState.APP_END, String.valueOf(((Number) aVar.invoke(AppStartDotState.APP_END)).longValue() - j20));
            hashMap.put(AppStartDotState.SPLASH_START, String.valueOf(((Number) aVar.invoke(AppStartDotState.SPLASH_START)).longValue() - j20));
            hashMap.put(AppStartDotState.SPLASH_RESUME, String.valueOf(((Number) aVar.invoke(AppStartDotState.SPLASH_RESUME)).longValue() - j20));
            hashMap.put(AppStartDotState.AD_LOADING, String.valueOf(((Number) aVar.invoke(AppStartDotState.AD_LOADING)).longValue() - j20));
            hashMap.put(AppStartDotState.AD_END, String.valueOf(((Number) aVar.invoke(AppStartDotState.AD_END)).longValue() - j20));
            Object obj6 = obj5;
            hashMap.put(obj6, String.valueOf(((Number) aVar.invoke(obj6)).longValue() - j20));
            hashMap.put(AppStartDotState.MAIN_CREATE, String.valueOf(((Number) aVar.invoke(AppStartDotState.MAIN_CREATE)).longValue() - j20));
            hashMap.put(obj4, String.valueOf(((Number) aVar.invoke(obj4)).longValue() - j20));
            Object obj7 = obj3;
            hashMap.put(obj7, String.valueOf(((Number) aVar.invoke(obj7)).longValue() - j20));
            Object obj8 = obj2;
            hashMap.put(obj8, String.valueOf(((Number) aVar.invoke(obj8)).longValue() - j20));
            for (Pair pair : f2069e) {
                hashMap.put("trace_" + ((String) pair.component1()), String.valueOf(((Number) pair.component2()).longValue() - j20));
            }
            return hashMap;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            if (Result.m4exceptionOrNullimpl(Result.m1constructorimpl(ResultKt.a(th2))) != null) {
                f2065a.i("error error error --- failed to obtain device information");
                return null;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* access modifiers changed from: private */
    public static final long h(long j11, String str) {
        Intrinsics.h(str, "dot");
        AppStartDotState appStartDotState = (AppStartDotState) f2068d.get(str);
        if (appStartDotState != null) {
            return appStartDotState.getTimestamp();
        }
        return j11;
    }

    private final void i(String str) {
        Log.w("zxb_log_dot", str);
    }

    public final void f(AppStartDotState appStartDotState) {
        Intrinsics.h(appStartDotState, "dot");
        if (!f2066b) {
            Map map = f2068d;
            if (!map.containsKey(appStartDotState.getState())) {
                map.put(appStartDotState.getState(), appStartDotState);
                if (Intrinsics.c(appStartDotState.getState(), AppStartDotState.MAIN_CREATE)) {
                    com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                    f2067c = bVar.b().getBoolean("first_open", true);
                    bVar.b().putBoolean("first_open", false);
                } else if (Intrinsics.c(appStartDotState.getState(), AppStartDotState.TRENDING_END)) {
                    j();
                }
            }
        }
    }

    public final void j() {
        if (!f2066b) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AppStartReport$report$1((Continuation<? super AppStartReport$report$1>) null), 3, (Object) null);
        }
    }

    public final void k() {
        f2066b = false;
    }

    public final void l(String str) {
        Intrinsics.h(str, "name");
        if (!f2066b) {
            f2069e.add(TuplesKt.a(str, Long.valueOf(SystemClock.elapsedRealtime())));
        }
    }
}
