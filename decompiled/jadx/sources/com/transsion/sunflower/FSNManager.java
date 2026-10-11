package com.transsion.sunflower;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.b0;
import androidx.work.d;
import com.cloud.config.utils.XLogUtil;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class FSNManager {

    /* renamed from: f  reason: collision with root package name */
    public static final a f67187f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static volatile FSNManager f67188g;

    /* renamed from: a  reason: collision with root package name */
    private final d f67189a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Context f67190b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f67191c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f67192d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f67193e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FSNManager a() {
            return FSNManager.f67188g;
        }

        public final FSNManager b(d dVar) {
            Intrinsics.h(dVar, XLogUtil.TAG);
            FSNManager c11 = FSNManager.f67188g;
            if (c11 == null) {
                synchronized (this) {
                    c11 = new FSNManager(dVar, (DefaultConstructorMarker) null);
                    FSNManager.f67188g = c11;
                }
            }
            return c11;
        }

        private a() {
        }
    }

    public /* synthetic */ FSNManager(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    private final boolean e() {
        Object systemService = this.f67190b.getSystemService("power");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isScreenOn();
    }

    private final boolean f(FSNConfig fSNConfig) {
        try {
            int i11 = Calendar.getInstance().get(11);
            int[] banTimeScope = fSNConfig.getBanTimeScope();
            List I0 = ArraysKt.I0(banTimeScope);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("checkBlockTimeWithConfig: hour:");
            sb2.append(i11);
            sb2.append(", banTimeScope:");
            sb2.append(I0);
            return ArraysKt.M(banTimeScope, i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private final boolean h(FSNConfig fSNConfig) {
        boolean z10;
        boolean z11;
        Function0 g11;
        boolean enable = fSNConfig.getEnable();
        if (!fSNConfig.getOnly4SilentUser() || ((g11 = this.f67189a.g()) != null && ((Boolean) g11.invoke()).booleanValue())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((System.currentTimeMillis() / ((long) 1000)) - j() > fSNConfig.getEffectInterval()) {
            z11 = true;
        } else {
            z11 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("effectBlock: ");
        sb2.append(!enable);
        sb2.append(", ");
        sb2.append(!z11);
        sb2.append(", ");
        sb2.append(!z10);
        if (!enable || !z11 || !z10) {
            return true;
        }
        return false;
    }

    private final long i() {
        long j11;
        if (this.f67189a.j()) {
            FSNConfig b11 = this.f67189a.b();
            if (b11 != null) {
                j11 = b11.getDelayTime();
            } else {
                j11 = 20;
            }
        } else {
            FSNConfig b12 = this.f67189a.b();
            if (b12 != null) {
                j11 = b12.getDelayTime();
            } else {
                j11 = 900;
            }
        }
        return j11 * ((long) 1000);
    }

    private final long j() {
        return k().getLong("dauupupup_last_effect_time", 0);
    }

    private final c l() {
        return (c) this.f67193e.getValue();
    }

    private final List m(FSNConfig fSNConfig) {
        String str;
        List list;
        long currentTimeMillis = System.currentTimeMillis();
        int f11 = RangesKt.f(fSNConfig.getDayLimit(), 1);
        String string = k().getString("dauupupup_show_time_day", "");
        if (string == null) {
            str = "";
        } else {
            str = string;
        }
        if (str.length() == 0) {
            list = new ArrayList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (String x10 : StringsKt.R0(str, new char[]{','}, false, 0, 6, (Object) null)) {
                Long x11 = StringsKt.x(x10);
                if (x11 != null) {
                    arrayList.add(x11);
                }
            }
            list = CollectionsKt.U0(arrayList);
        }
        CollectionsKt.I(list, new FSNManager$getShowListTime$1(currentTimeMillis - (((long) f11) * 86400000)));
        return list;
    }

    /* access modifiers changed from: private */
    public static final void q(FSNManager fSNManager, String str) {
        Intrinsics.h(fSNManager, "this$0");
        Intrinsics.h(str, "$eventSource");
        fSNManager.r(str);
    }

    private final boolean s(FSNConfig fSNConfig) {
        List m11 = m(fSNConfig);
        if (m11.size() >= RangesKt.f(fSNConfig.getTimesLimit(), 1)) {
            return true;
        }
        return false;
    }

    private final void u(FSNConfig fSNConfig) {
        k().putLong("dauupupup_last_effect_time", System.currentTimeMillis() / ((long) 1000));
        List m11 = m(fSNConfig);
        m11.add(Long.valueOf(System.currentTimeMillis()));
        k().putString("dauupupup_show_time_day", CollectionsKt.s0(m11, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    public final void g() {
        c.f67196d.a(this.f67190b, 10001);
    }

    public final MMKV k() {
        Object value = this.f67192d.getValue();
        Intrinsics.g(value, "<get-mmkv>(...)");
        return (MMKV) value;
    }

    public final void n(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2128145023:
                    if (!str.equals("android.intent.action.SCREEN_OFF")) {
                        return;
                    }
                    break;
                case -1886648615:
                    if (!str.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        return;
                    }
                    break;
                case -1454123155:
                    if (str.equals("android.intent.action.SCREEN_ON")) {
                        g();
                        return;
                    }
                    return;
                case 823795052:
                    if (str.equals("android.intent.action.USER_PRESENT")) {
                        this.f67191c = false;
                        return;
                    }
                    return;
                case 1019184907:
                    if (!str.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            p(false, str);
        }
    }

    public final void o() {
        long j11;
        d a11 = new d.a().a();
        WorkManager f11 = WorkManager.f(this.f67190b.getApplicationContext());
        ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.UPDATE;
        if (this.f67189a.j()) {
            j11 = 1;
        } else {
            j11 = 60;
        }
        f11.e("FSIWorker", existingPeriodicWorkPolicy, (b0) ((b0.a) new b0.a(FSIWorker.class, j11, TimeUnit.MINUTES).i(a11)).b());
    }

    public final void p(boolean z10, String str) {
        Intrinsics.h(str, "eventSource");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 33) {
            if (i11 < 24 || i11 > 33 || z10) {
                r(str);
                return;
            }
            long i12 = i();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onReceive: fsi delay:");
            sb2.append(i12);
            sb2.append(" start");
            try {
                Result.Companion companion = Result.Companion;
                Object systemService = this.f67190b.getApplicationContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
                Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                ((AlarmManager) systemService).set(0, System.currentTimeMillis() + i(), "tag", new b(this, str), new Handler(Looper.getMainLooper()));
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    public final void r(String str) {
        Intrinsics.h(str, "eventSource");
        if (this.f67191c) {
            Function1 e11 = this.f67189a.e();
            if (e11 != null) {
                e11.invoke("block by had post");
                return;
            }
            return;
        }
        FSNConfig b11 = this.f67189a.b();
        if (b11 == null) {
            Function1 e12 = this.f67189a.e();
            if (e12 != null) {
                e12.invoke(" block by simba config null");
                return;
            }
            return;
        }
        Function0 i11 = this.f67189a.i();
        if (i11 != null && !((Boolean) i11.invoke()).booleanValue()) {
            Function1 e13 = this.f67189a.e();
            if (e13 != null) {
                e13.invoke(" block by app foreground");
            }
        } else if (h(b11)) {
            Function1 e14 = this.f67189a.e();
            if (e14 != null) {
                e14.invoke(" block by remote switcher");
            }
        } else if (s(b11)) {
            Function1 e15 = this.f67189a.e();
            if (e15 != null) {
                e15.invoke(" block by remote times limit");
            }
        } else if (f(b11)) {
            Function1 e16 = this.f67189a.e();
            if (e16 != null) {
                e16.invoke(" block by time limit");
            }
        } else if (e()) {
            Function1 e17 = this.f67189a.e();
            if (e17 != null) {
                e17.invoke(" block by remote screen state");
            }
        } else {
            Intent h11 = this.f67189a.h();
            if (h11 == null) {
                Function1 e18 = this.f67189a.e();
                if (e18 != null) {
                    String deepLink = b11.getDeepLink();
                    e18.invoke(" block by intent == null, deeplink:" + deepLink);
                    return;
                }
                return;
            }
            PendingIntent activity = PendingIntent.getActivity(this.f67190b, 1, h11, 201326592);
            c l11 = l();
            u(b11);
            Function1 f11 = this.f67189a.f();
            if (f11 != null) {
                f11.invoke(str);
            }
            Context context = this.f67190b;
            NotificationCompat.m l12 = new NotificationCompat.m(context, "dauupupup").J(this.f67189a.d()).O(-1).l(true);
            Intrinsics.g(l12, "Builder(ctx, CHANNEL_ID)…     .setAutoCancel(true)");
            l11.a(context, l12, activity, 10001);
            this.f67191c = true;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sendFSI-");
            sb2.append(str);
            sb2.append(" done");
        }
    }

    public final void t(FSNConfig fSNConfig) {
        this.f67189a.l(fSNConfig);
    }

    private FSNManager(d dVar) {
        this.f67189a = dVar;
        this.f67190b = dVar.c();
        this.f67192d = LazyKt.b(FSNManager$mmkv$2.INSTANCE);
        this.f67193e = LazyKt.b(new FSNManager$notificationHelper$2(this));
    }
}
