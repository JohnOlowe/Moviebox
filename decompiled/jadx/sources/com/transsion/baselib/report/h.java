package com.transsion.baselib.report;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.meituan.android.walle.ChannelReader;
import com.transsion.baselib.helper.b;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.startup.pref.consume.AppStartDotState;
import hj.i;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f52571a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static String f52572b = "cold";

    /* renamed from: c  reason: collision with root package name */
    private static long f52573c = SystemClock.elapsedRealtime();

    /* renamed from: d  reason: collision with root package name */
    private static String f52574d = "";

    /* renamed from: e  reason: collision with root package name */
    private static String f52575e = "";

    /* renamed from: f  reason: collision with root package name */
    private static Uri f52576f;

    private h() {
    }

    private final int a(long j11) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j11);
        return (instance.get(1) * 10000) + ((instance.get(2) + 1) * 100) + instance.get(5);
    }

    private final String d(Uri uri) {
        if (uri == null) {
            return "launch";
        }
        if (Intrinsics.c(b.f52516a.c(uri).getUtmSource(), PushMsgSource.SOURCE_PUSH)) {
            return PushMsgSource.SOURCE_PUSH;
        }
        return "deeplink";
    }

    private final void g(long j11) {
        HashMap hashMap = new HashMap();
        hashMap.put(EventConstants.KEY_SOURCE, f52574d);
        hashMap.put(ChannelReader.CHANNEL_KEY, f52575e);
        hashMap.put("duration", String.valueOf(j11));
        i.f61672a.t("app_stop", hashMap);
    }

    private final void h(String str) {
        f52574d = d(f52576f);
        String utmSource = b.f52516a.c(f52576f).getUtmSource();
        if (utmSource == null) {
            utmSource = "";
        }
        f52575e = utmSource;
        f52576f = null;
        HashMap hashMap = new HashMap();
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, str);
        hashMap.put(EventConstants.KEY_SOURCE, f52574d);
        hashMap.put(ChannelReader.CHANNEL_KEY, f52575e);
        i iVar = i.f61672a;
        iVar.t(AppStartDotState.APP_START, hashMap);
        if (Intrinsics.c(f52574d, "launch")) {
            iVar.t("app_launch_channel", hashMap);
            j(f52575e);
        }
    }

    private final void j(String str) {
        long j11;
        int i11;
        Long x10;
        String str2 = str;
        try {
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            bVar.b().putString("k_last_open_channel", str2);
            String string = bVar.b().getString("k_last_open_time", "0");
            if (string == null || (x10 = StringsKt.x(string)) == null) {
                j11 = 0;
            } else {
                j11 = x10.longValue();
            }
            if (!DateUtils.isToday(j11)) {
                int i12 = bVar.b().getInt("k_open_day_count", 0);
                int a11 = a(j11);
                int a12 = a(System.currentTimeMillis());
                if (a12 - a11 == 1) {
                    i11 = i12 + 1;
                } else {
                    i11 = 1;
                }
                bVar.b().putInt("k_open_day_count", i11);
                a.C0299a.f(a.f27369a, "ReportLaunchManager", "openDayCount:" + i11 + ", lastDay:" + a11 + ", curDay:" + a12, false, 4, (Object) null);
                i.f61672a.s("app_fg_alive", "app_perf", MapsKt.j(TuplesKt.a(EventConstants.KEY_SOURCE, f52574d), TuplesKt.a(ChannelReader.CHANNEL_KEY, str2)));
            }
            bVar.b().putString("k_last_open_time", String.valueOf(System.currentTimeMillis()));
            bVar.b().putString("k_last_open_version", com.transsion.core.utils.a.c());
        } catch (Exception unused) {
        }
    }

    public final String b() {
        return f52575e;
    }

    public final Uri c() {
        return f52576f;
    }

    public final String e() {
        if (TextUtils.isEmpty(f52574d)) {
            return "launch";
        }
        return f52574d;
    }

    public final void f(boolean z10) {
        if (z10) {
            f52572b = "warm";
            g(SystemClock.elapsedRealtime() - f52573c);
            return;
        }
        f52573c = SystemClock.elapsedRealtime();
        h(f52572b);
    }

    public final void i(String str, String str2) {
        Uri uri;
        String str3;
        String queryParameter;
        Intrinsics.h(str, "shortUrl");
        Intrinsics.h(str2, "wholeUrl");
        String str4 = "";
        if (!Intrinsics.c(str2, str4)) {
            uri = Uri.parse(str2);
        } else {
            uri = Uri.parse(str);
        }
        f52574d = d(uri);
        String utmSource = b.f52516a.c(uri).getUtmSource();
        if (utmSource == null) {
            utmSource = str4;
        }
        f52575e = utmSource;
        HashMap hashMap = new HashMap();
        hashMap.put(EventConstants.KEY_SOURCE, f52574d);
        hashMap.put(ChannelReader.CHANNEL_KEY, f52575e);
        if (uri == null || (str3 = uri.getQueryParameter("msgId")) == null) {
            str3 = str4;
        }
        hashMap.put("msgId", str3);
        if (!(uri == null || (queryParameter = uri.getQueryParameter("msg_type")) == null)) {
            str4 = queryParameter;
        }
        hashMap.put("msg_type", str4);
        hashMap.put("url", str2);
        hashMap.put("surl", str);
        i.f61672a.t("app_launch_channel", hashMap);
        j(f52575e);
    }

    public final void k(Uri uri) {
        f52576f = uri;
    }
}
