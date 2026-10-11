package com.transsion.base.report.athena.sampler;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f52311a = new c();

    private c() {
    }

    public final Bundle a(Bundle bundle) {
        Intrinsics.h(bundle, "<this>");
        Bundle bundle2 = new Bundle();
        for (String next : bundle.keySet()) {
            bundle2.putString(next, bundle.getString(next));
        }
        return bundle2;
    }

    public final boolean b(String str, Bundle bundle, String str2) {
        double d11;
        Double d12;
        String str3 = str;
        Bundle bundle2 = bundle;
        Intrinsics.h(str3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(bundle2, "bundle");
        Intrinsics.h(str2, "deviceId");
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "sampler", "ReportInterception --> intercept() --> 开始处理埋点拦截逻辑 --> event = " + str3, false, 4, (Object) null);
        Triple a11 = a.f52309a.a(str3, a(bundle2));
        boolean z10 = false;
        if (Intrinsics.c(a11.getFirst(), Boolean.TRUE)) {
            a.C0299a.f(aVar, "sampler", "ReportInterception --> intercept() --> 事件表达式 命中 --> 下一步采样率判断", false, 4, (Object) null);
            b bVar = b.f52310a;
            Integer num = (Integer) a11.getSecond();
            if (num != null) {
                d11 = (double) num.intValue();
            } else {
                d11 = 100.0d;
            }
            String str4 = (String) a11.getThird();
            if (str4 == null) {
                str4 = "";
            }
            boolean a12 = bVar.a(d11, str2, str4, 100);
            a.C0299a.f(aVar, "sampler", "ReportInterception --> intercept() --> 采样率命中 = " + a12, false, 4, (Object) null);
            if (a12) {
                bundle2.putString("sampling_rate", String.valueOf(a11.getSecond()));
                EventConfig eventConfig = EventConfig.f52304a;
                eventConfig.i(str3);
                eventConfig.h(str3);
            } else {
                Integer num2 = (Integer) a11.getSecond();
                if (num2 != null) {
                    d12 = Double.valueOf((double) num2.intValue());
                } else {
                    d12 = null;
                }
                if (Intrinsics.a(d12, 0.0d)) {
                    EventConfig.f52304a.a(str3);
                } else {
                    EventConfig.f52304a.b(str3);
                }
            }
            if (!a12) {
                z10 = true;
            }
        } else {
            a.C0299a.f(aVar, "sampler", "ReportInterception --> intercept() --> 事件表达式 没有命中 --> 不需要处理采样率 --> 直接上报埋点 --> event = " + str3, false, 4, (Object) null);
        }
        if (z10) {
            a.C0299a.f(aVar, "sampler", "埋点拒绝上报 --> event = " + str3, false, 4, (Object) null);
        } else {
            EventConfig eventConfig2 = EventConfig.f52304a;
            bundle2.putString("close_event", eventConfig2.c().toString());
            bundle2.putString("miss_event", eventConfig2.d().toString());
            a.C0299a.f(aVar, "sampler", "track: 日志上报 --> bundle = " + bundle2, false, 4, (Object) null);
        }
        return z10;
    }
}
