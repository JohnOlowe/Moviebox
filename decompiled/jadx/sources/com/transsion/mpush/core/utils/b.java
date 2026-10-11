package com.transsion.mpush.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.mpush.core.fcm.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f56498a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f56499b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f56500c;

    /* compiled from: source */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f56501a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56502b;

        public a(String str, int i11) {
            Intrinsics.h(str, "seed");
            this.f56501a = str;
            this.f56502b = i11;
        }

        public final int a() {
            return this.f56502b;
        }

        public final String b() {
            return this.f56501a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f56501a, aVar.f56501a) && this.f56502b == aVar.f56502b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f56501a.hashCode() * 31) + this.f56502b;
        }

        public String toString() {
            String str = this.f56501a;
            int i11 = this.f56502b;
            return "CachedSeed(seed=" + str + ", priority=" + i11 + ")";
        }
    }

    /* renamed from: com.transsion.mpush.core.utils.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    private static final class C0687b {

        /* renamed from: a  reason: collision with root package name */
        private final String f56503a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56504b;

        public C0687b(String str, int i11) {
            Intrinsics.h(str, "raw");
            this.f56503a = str;
            this.f56504b = i11;
        }

        public final int a() {
            return this.f56504b;
        }

        public final String b() {
            return this.f56503a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0687b)) {
                return false;
            }
            C0687b bVar = (C0687b) obj;
            if (Intrinsics.c(this.f56503a, bVar.f56503a) && this.f56504b == bVar.f56504b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f56503a.hashCode() * 31) + this.f56504b;
        }

        public String toString() {
            String str = this.f56503a;
            int i11 = this.f56504b;
            return "DeviceCandidate(raw=" + str + ", priority=" + i11 + ")";
        }
    }

    /* compiled from: source */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f56505a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56506b;

        /* renamed from: c  reason: collision with root package name */
        private final int f56507c;

        /* renamed from: d  reason: collision with root package name */
        private final int f56508d;

        /* renamed from: e  reason: collision with root package name */
        private final int f56509e;

        public c(int i11, int i12, int i13, int i14, int i15) {
            this.f56505a = i11;
            this.f56506b = i12;
            this.f56507c = i13;
            this.f56508d = i14;
            this.f56509e = i15;
        }

        public final int a() {
            return this.f56506b;
        }

        public final int b() {
            return this.f56508d;
        }

        public final int c() {
            return this.f56505a;
        }

        public final int d() {
            return this.f56507c;
        }

        public final boolean e() {
            if (this.f56505a >= this.f56508d) {
                return true;
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f56505a == cVar.f56505a && this.f56506b == cVar.f56506b && this.f56507c == cVar.f56507c && this.f56508d == cVar.f56508d && this.f56509e == cVar.f56509e) {
                return true;
            }
            return false;
        }

        public final int f() {
            return this.f56509e;
        }

        public int hashCode() {
            return (((((((this.f56505a * 31) + this.f56506b) * 31) + this.f56507c) * 31) + this.f56508d) * 31) + this.f56509e;
        }

        public String toString() {
            int i11 = this.f56505a;
            int i12 = this.f56506b;
            int i13 = this.f56507c;
            int i14 = this.f56508d;
            int i15 = this.f56509e;
            return "RequestWindow(nowMinutes=" + i11 + ", baseStartMinutes=" + i12 + ", offsetMinutes=" + i13 + ", hashedStartMinutes=" + i14 + ", seedPriority=" + i15 + ")";
        }
    }

    /* compiled from: source */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final int f56510a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56511b;

        /* renamed from: c  reason: collision with root package name */
        private final int f56512c;

        /* renamed from: d  reason: collision with root package name */
        private final int f56513d;

        public d(int i11, int i12, int i13, int i14) {
            this.f56510a = i11;
            this.f56511b = i12;
            this.f56512c = i13;
            this.f56513d = i14;
        }

        public final int a() {
            return this.f56512c;
        }

        public final int b() {
            return this.f56510a;
        }

        public final int c() {
            return this.f56511b;
        }

        public final boolean d() {
            if (this.f56510a >= this.f56512c) {
                return true;
            }
            return false;
        }

        public final int e() {
            return this.f56513d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f56510a == dVar.f56510a && this.f56511b == dVar.f56511b && this.f56512c == dVar.f56512c && this.f56513d == dVar.f56513d) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f56510a * 31) + this.f56511b) * 31) + this.f56512c) * 31) + this.f56513d;
        }

        public String toString() {
            int i11 = this.f56510a;
            int i12 = this.f56511b;
            int i13 = this.f56512c;
            int i14 = this.f56513d;
            return "SecondRequestWindow(nowSeconds=" + i11 + ", offsetSeconds=" + i12 + ", hashedStartSeconds=" + i13 + ", seedPriority=" + i14 + ")";
        }
    }

    private b() {
    }

    private final String a() {
        String str = Build.FINGERPRINT;
        if (str == null) {
            str = "";
        }
        String obj = StringsKt.n1(str).toString();
        if (!StringsKt.q0(obj) && !StringsKt.H(obj, TmcConstants.ROUTE_UNKNOWN, true)) {
            return obj;
        }
        Iterable<String> o11 = CollectionsKt.o(Build.BRAND, Build.MANUFACTURER, Build.MODEL, Build.DEVICE, Build.PRODUCT, Build.HARDWARE, Build.BOARD);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(o11, 10));
        for (String str2 : o11) {
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(StringsKt.n1(str2).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            String str3 = (String) next;
            if (!StringsKt.q0(str3) && !StringsKt.H(str3, TmcConstants.ROUTE_UNKNOWN, true)) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt.s0(arrayList2, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static /* synthetic */ c c(b bVar, Context context, String str, int i11, int i12, int i13, Calendar calendar, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i11 = 480;
        }
        int i15 = i11;
        if ((i14 & 8) != 0) {
            i12 = 60;
        }
        int i16 = i12;
        if ((i14 & 16) != 0) {
            i13 = 30;
        }
        int i17 = i13;
        if ((i14 & 32) != 0) {
            calendar = Calendar.getInstance();
        }
        return bVar.b(context, str, i15, i16, i17, calendar);
    }

    private final int e(Calendar calendar) {
        return (calendar.get(11) * 3600) + (calendar.get(12) * 60) + calendar.get(13);
    }

    private final Pair h(Context context, int i11) {
        if (i11 <= 1) {
            return new Pair(0, 0);
        }
        Pair k11 = k(context);
        int intValue = ((Number) k11.component2()).intValue();
        double l11 = l((String) k11.component1());
        int v11 = v(l11, i11);
        a.C0299a aVar = lg.a.f27369a;
        String u11 = u(intValue);
        String format = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(l11)}, 1));
        Intrinsics.g(format, "format(...)");
        a.C0299a.r(aVar, "PUSH_HASH", new String[]{"【时间散列】分钟偏移=" + v11 + "/" + i11 + ", seed来源=" + u11 + ", hash=" + format}, false, 4, (Object) null);
        return new Pair(Integer.valueOf(v11), Integer.valueOf(intValue));
    }

    private final Pair i(Context context, int i11) {
        if (i11 <= 1) {
            return new Pair(0, 0);
        }
        Pair k11 = k(context);
        int intValue = ((Number) k11.component2()).intValue();
        double l11 = l((String) k11.component1());
        int v11 = v(l11, i11);
        a.C0299a aVar = lg.a.f27369a;
        String u11 = u(intValue);
        String format = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(l11)}, 1));
        Intrinsics.g(format, "format(...)");
        a.C0299a.r(aVar, "PUSH_HASH", new String[]{"【时间散列】秒偏移=" + v11 + "/" + i11 + ", seed来源=" + u11 + ", hash=" + format}, false, 4, (Object) null);
        return new Pair(Integer.valueOf(v11), Integer.valueOf(intValue));
    }

    private final String j(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mpush_hash_fallback_prefs", 0);
        String string = sharedPreferences.getString("key_install_fallback_id", (String) null);
        if (string != null && !StringsKt.q0(string)) {
            return string;
        }
        synchronized (f56499b) {
            String string2 = sharedPreferences.getString("key_install_fallback_id", (String) null);
            if (string2 != null && !StringsKt.q0(string2)) {
                return string2;
            }
            String str = "install-" + UUID.randomUUID();
            Intrinsics.e(sharedPreferences);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("key_install_fallback_id", str);
            edit.apply();
            return str;
        }
    }

    private final Pair k(Context context) {
        a aVar = f56500c;
        if (aVar != null) {
            return TuplesKt.a(aVar.b(), Integer.valueOf(aVar.a()));
        }
        synchronized (f56499b) {
            a aVar2 = f56500c;
            if (aVar2 != null) {
                Pair a11 = TuplesKt.a(aVar2.b(), Integer.valueOf(aVar2.a()));
                return a11;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mpush_hash_fallback_prefs", 0);
            String string = sharedPreferences.getString("key_stable_device_id", (String) null);
            if (string == null) {
                string = "";
            }
            b bVar = f56498a;
            Intrinsics.e(sharedPreferences);
            int q11 = bVar.q(sharedPreferences);
            C0687b s11 = bVar.s(context);
            String t11 = bVar.t(s11.b());
            if (StringsKt.q0(string)) {
                bVar.o(sharedPreferences, t11, s11.a());
                q11 = s11.a();
            } else {
                if (s11.a() > q11 && !Intrinsics.c(string, t11)) {
                    bVar.o(sharedPreferences, t11, s11.a());
                    q11 = s11.a();
                }
                f56500c = new a(string, q11);
                Pair a12 = TuplesKt.a(string, Integer.valueOf(q11));
                return a12;
            }
            string = t11;
            f56500c = new a(string, q11);
            Pair a122 = TuplesKt.a(string, Integer.valueOf(q11));
            return a122;
        }
    }

    private final double l(String str) {
        byte[] bytes = str.getBytes(Charsets.f74831b);
        Intrinsics.g(bytes, "getBytes(...)");
        UUID nameUUIDFromBytes = UUID.nameUUIDFromBytes(bytes);
        return ((double) ((nameUUIDFromBytes.getMostSignificantBits() ^ nameUUIDFromBytes.getLeastSignificantBits()) >>> 1)) / 9.223372036854776E18d;
    }

    private final boolean m(String str) {
        if (StringsKt.q0(str) || StringsKt.H(str, "9774d56d682e549c", true) || StringsKt.H(str, TmcConstants.ROUTE_UNKNOWN, true)) {
            return false;
        }
        return true;
    }

    private final int n(String str, int i11) {
        Integer v11;
        if (str != null && !StringsKt.q0(str)) {
            String obj = StringsKt.n1(str).toString();
            if (StringsKt.c0(obj, ":", false, 2, (Object) null)) {
                List S0 = StringsKt.S0(obj, new String[]{":"}, false, 2, 2, (Object) null);
                if (S0.size() == 2 && (v11 = StringsKt.v((String) S0.get(0))) != null) {
                    int m11 = RangesKt.m(v11.intValue(), 0, 23);
                    Integer v12 = StringsKt.v((String) S0.get(1));
                    if (v12 != null) {
                        return (m11 * 60) + RangesKt.m(v12.intValue(), 0, 59);
                    }
                }
                return i11;
            }
            Integer v13 = StringsKt.v(obj);
            if (v13 != null) {
                return RangesKt.m(v13.intValue(), 0, 23) * 60;
            }
        }
        return i11;
    }

    private final void o(SharedPreferences sharedPreferences, String str, int i11) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("key_stable_device_id", str);
        edit.putInt("key_stable_device_priority", i11);
        edit.apply();
    }

    private final String p(Context context) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(Settings.Secure.getString(context.getContentResolver(), "android_id"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final int q(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt("key_stable_device_priority", 0);
    }

    private final String r() {
        Object obj;
        String str;
        String str2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Function0 p11 = m.f56400a.p();
            if (p11 != null) {
                str = (String) p11.invoke();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            obj = Result.m1constructorimpl(str);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (!Result.m7isFailureimpl(obj)) {
            str2 = obj;
        }
        String str3 = str2;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    private final C0687b s(Context context) {
        String p11 = p(context);
        if (m(p11)) {
            return new C0687b(p11, 4);
        }
        String r11 = r();
        if (!StringsKt.q0(r11)) {
            return new C0687b(r11, 3);
        }
        String j11 = j(context);
        if (!StringsKt.q0(j11)) {
            return new C0687b(j11, 2);
        }
        String a11 = a();
        if (!StringsKt.q0(a11)) {
            return new C0687b(a11, 1);
        }
        UUID randomUUID = UUID.randomUUID();
        return new C0687b("volatile-" + randomUUID, 0);
    }

    private final String t(String str) {
        byte[] bytes = str.getBytes(Charsets.f74831b);
        Intrinsics.g(bytes, "getBytes(...)");
        UUID nameUUIDFromBytes = UUID.nameUUIDFromBytes(bytes);
        return "stable-" + nameUUIDFromBytes;
    }

    private final int v(double d11, int i11) {
        return RangesKt.m((int) (RangesKt.k(d11, 0.0d, a.a(1.0d)) * ((double) i11)), 0, i11 - 1);
    }

    public final c b(Context context, String str, int i11, int i12, int i13, Calendar calendar) {
        Intrinsics.h(context, "context");
        Intrinsics.h(calendar, "calendar");
        int n11 = n(str, i11);
        Pair h11 = h(context, RangesKt.f(i13 + i12 + 1, 1));
        int intValue = ((Number) h11.component1()).intValue();
        int i14 = intValue - i12;
        return new c((calendar.get(11) * 60) + calendar.get(12), n11, i14, RangesKt.m(n11 + i14, 0, 1439), ((Number) h11.component2()).intValue());
    }

    public final d d(Context context, String str, int i11, int i12, int i13) {
        Intrinsics.h(context, "context");
        int f11 = RangesKt.f(i12, 0) * 60;
        Pair i14 = i(context, (RangesKt.f(i13, 0) * 60) + f11 + 1);
        int intValue = ((Number) i14.component1()).intValue();
        int intValue2 = ((Number) i14.component2()).intValue();
        int i15 = intValue - f11;
        int m11 = RangesKt.m((n(str, i11) * 60) + i15, 0, 86399);
        Calendar instance = Calendar.getInstance();
        Intrinsics.g(instance, "getInstance(...)");
        return new d(e(instance), i15, m11, intValue2);
    }

    public final String f(int i11) {
        int m11 = RangesKt.m(i11, 0, 1439);
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(m11 / 60), Integer.valueOf(m11 % 60)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    public final String g(int i11) {
        int m11 = RangesKt.m(i11, 0, 86399);
        String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(m11 / 3600), Integer.valueOf((m11 % 3600) / 60), Integer.valueOf(m11 % 60)}, 3));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    public final String u(int i11) {
        if (i11 == 0) {
            return "VOLATILE_UUID";
        }
        if (i11 == 1) {
            return "BUILD_FINGERPRINT";
        }
        if (i11 == 2) {
            return "INSTALL_ID";
        }
        if (i11 == 3) {
            return "UID";
        }
        if (i11 == 4) {
            return "ANDROID_ID";
        }
        return "UNKNOWN(" + i11 + ")";
    }
}
