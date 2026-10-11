/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.core.utils.a;
import hj.i;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;

public final class h {
    public static final h a;
    private static String b;
    private static long c;
    private static String d;
    private static String e;
    private static Uri f;

    static {
        Object object = new h();
        a = object;
        b = "cold";
        c = SystemClock.elapsedRealtime();
        d = object = "";
        e = object;
    }

    private h() {
    }

    private final int a(long l8) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l8);
        int n8 = 1;
        int n9 = calendar.get(n8) * 10000;
        int n10 = (calendar.get(2) + n8) * 100;
        n8 = calendar.get(5);
        return (n9 += n10) + n8;
    }

    private final String d(Uri object) {
        String string2;
        if (object == null) {
            return "launch";
        }
        boolean bl = Intrinsics.c(object = com.transsion.baselib.helper.b.a.c((Uri)object).getUtmSource(), string2 = "push");
        if (!bl) {
            string2 = "deeplink";
        }
        return string2;
    }

    private final void g(long l8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = d;
        hashMap.put("source", string2);
        string2 = e;
        hashMap.put("channel", string2);
        String string3 = String.valueOf(l8);
        hashMap.put("duration", string3);
        i.a.t("app_stop", hashMap);
    }

    private final void h(String object) {
        HashMap<String, String> hashMap = f;
        d = this.d((Uri)((Object)hashMap));
        hashMap = com.transsion.baselib.helper.b.a;
        Object object2 = f;
        if ((hashMap = ((com.transsion.baselib.helper.b)((Object)hashMap)).c((Uri)object2).getUtmSource()) == null) {
            hashMap = "";
        }
        e = hashMap;
        f = null;
        hashMap = new HashMap<String, String>();
        hashMap.put("type", (String)object);
        object2 = d;
        hashMap.put("source", (String)object2);
        object2 = e;
        hashMap.put("channel", (String)object2);
        object = i.a;
        ((i)object).t("app_start", hashMap);
        object2 = d;
        String string2 = "launch";
        boolean bl = Intrinsics.c(object2, string2);
        if (bl) {
            object2 = "app_launch_channel";
            ((i)object).t((String)object2, hashMap);
            object = e;
            this.j((String)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void j(String string2) {
        h h9 = this;
        Object object = string2;
        int n8 = 1;
        String string3 = null;
        Object object2 = "k_open_day_count";
        String string4 = "k_last_open_time";
        try {
            b b9 = com.transsion.baselib.report.launch.b.a;
            Object object3 = b9.b();
            String string5 = "k_last_open_channel";
            ((MMKV)object3).putString(string5, string2);
            object3 = b9.b();
            string5 = "0";
            object3 = ((MMKV)object3).getString(string4, string5);
            long l8 = object3 != null && (object3 = StringsKt.x((String)object3)) != null ? (Long)object3 : 0L;
            int n9 = DateUtils.isToday(l8);
            if (n9 == 0) {
                Object object4 = b9.b();
                n9 = ((MMKV)object4).getInt((String)object2, 0);
                int n10 = h9.a(l8);
                long l9 = System.currentTimeMillis();
                int n11 = h9.a(l9);
                int n12 = n11 - n10;
                n9 = n12 == n8 ? (n9 += n8) : n8;
                Pair[] pairArray = b9.b();
                pairArray.putInt((String)object2, n9);
                a$a a$a = lg.a.a;
                String string6 = "ReportLaunchManager";
                object2 = new StringBuilder();
                pairArray = "openDayCount:";
                ((StringBuilder)object2).append((String)pairArray);
                ((StringBuilder)object2).append(n9);
                object4 = ", lastDay:";
                ((StringBuilder)object2).append((String)object4);
                ((StringBuilder)object2).append(n10);
                object3 = ", curDay:";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(n11);
                String string7 = ((StringBuilder)object2).toString();
                int n13 = 4;
                a$a.f(a$a, string6, string7, false, n13, null);
                object2 = i.a;
                object3 = "app_fg_alive";
                string5 = "app_perf";
                object4 = "source";
                pairArray = d;
                object4 = TuplesKt.a(object4, pairArray);
                pairArray = "channel";
                object = TuplesKt.a(pairArray, object);
                n12 = 2;
                pairArray = new Pair[n12];
                pairArray[0] = object4;
                pairArray[n8] = object;
                object = MapsKt.j(pairArray);
                ((i)object2).s((String)object3, string5, (Map)object);
            }
            object = b9.b();
            long l10 = System.currentTimeMillis();
            String string8 = String.valueOf(l10);
            ((MMKV)object).putString(string4, string8);
            object = b9.b();
            string8 = "k_last_open_version";
            string3 = com.transsion.core.utils.a.c();
            ((MMKV)object).putString(string8, string3);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final String b() {
        return e;
    }

    public final Uri c() {
        return f;
    }

    public final String e() {
        String string2 = d;
        boolean bl = TextUtils.isEmpty(string2);
        string2 = bl ? "launch" : d;
        return string2;
    }

    public final void f(boolean bl) {
        if (bl) {
            String string2;
            b = string2 = "warm";
            long l8 = SystemClock.elapsedRealtime();
            long l9 = c;
            this.g(l8 -= l9);
        } else {
            long l10;
            c = l10 = SystemClock.elapsedRealtime();
            String string3 = b;
            this.h(string3);
        }
    }

    public final void i(String string2, String string3) {
        Intrinsics.h(string2, "shortUrl");
        Intrinsics.h(string3, "wholeUrl");
        Object object = "";
        boolean bl = Intrinsics.c(string3, object);
        Object object2 = !bl ? Uri.parse(string3) : Uri.parse(string2);
        d = this.d((Uri)object2);
        HashMap<String, String> hashMap = com.transsion.baselib.helper.b.a.c((Uri)object2).getUtmSource();
        if (hashMap == null) {
            hashMap = object;
        }
        e = hashMap;
        hashMap = new HashMap<String, String>();
        String string4 = d;
        hashMap.put("source", string4);
        string4 = e;
        hashMap.put("channel", string4);
        String string5 = "msgId";
        if (object2 == null || (string4 = ((Uri)object2).getQueryParameter(string5)) == null) {
            string4 = object;
        }
        hashMap.put(string5, string4);
        string5 = "msg_type";
        if (object2 != null && (object2 = ((Uri)object2).getQueryParameter(string5)) != null) {
            object = object2;
        }
        hashMap.put(string5, (String)object);
        hashMap.put("url", string3);
        hashMap.put("surl", string2);
        i.a.t("app_launch_channel", hashMap);
        string2 = e;
        this.j(string2);
    }

    public final void k(Uri uri) {
        f = uri;
    }
}

