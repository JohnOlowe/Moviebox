/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat$m;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.b0;
import androidx.work.b0$a;
import androidx.work.d$a;
import com.tencent.mmkv.MMKV;
import com.transsion.sunflower.FSIWorker;
import com.transsion.sunflower.FSNConfig;
import com.transsion.sunflower.FSNManager$a;
import com.transsion.sunflower.FSNManager$getShowListTime$1;
import com.transsion.sunflower.FSNManager$mmkv$2;
import com.transsion.sunflower.FSNManager$notificationHelper$2;
import com.transsion.sunflower.a;
import com.transsion.sunflower.b;
import com.transsion.sunflower.c;
import com.transsion.sunflower.c$a;
import com.transsion.sunflower.d;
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

public final class FSNManager {
    public static final FSNManager$a f;
    private static volatile FSNManager g;
    private final d a;
    private final Context b;
    private boolean c;
    private final Lazy d;
    private final Lazy e;

    static {
        FSNManager$a fSNManager$a;
        f = fSNManager$a = new FSNManager$a(null);
    }

    private FSNManager(d object) {
        this.a = object;
        this.b = object = ((d)object).c();
        this.d = object = LazyKt.b(FSNManager$mmkv$2.INSTANCE);
        object = new FSNManager$notificationHelper$2(this);
        this.e = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ FSNManager(d d9, DefaultConstructorMarker defaultConstructorMarker) {
        this(d9);
    }

    public static /* synthetic */ void a(FSNManager fSNManager, String string2) {
        FSNManager.q(fSNManager, string2);
    }

    public static final /* synthetic */ Context b(FSNManager fSNManager) {
        return fSNManager.b;
    }

    public static final /* synthetic */ FSNManager c() {
        return g;
    }

    public static final /* synthetic */ void d(FSNManager fSNManager) {
        g = fSNManager;
    }

    private final boolean e() {
        Object object = this.b.getSystemService("power");
        Intrinsics.f(object, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager)object).isScreenOn();
    }

    private final boolean f(FSNConfig object) {
        int n8;
        Calendar calendar;
        try {
            calendar = Calendar.getInstance();
            n8 = 11;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
        int n9 = calendar.get(n8);
        object = ((FSNConfig)object).getBanTimeScope();
        List list2 = ArraysKt.I0((int[])object);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "checkBlockTimeWithConfig: hour:";
        stringBuilder.append(string2);
        stringBuilder.append(n9);
        string2 = ", banTimeScope:";
        stringBuilder.append(string2);
        stringBuilder.append(list2);
        return ArraysKt.M((int[])object, n9);
    }

    private final boolean h(FSNConfig fSNConfig) {
        Object object;
        boolean bl = fSNConfig.getEnable();
        int bl2 = fSNConfig.getOnly4SilentUser();
        int bl3 = 0;
        int bl4 = 1;
        if (bl2 == 0 || (object = this.a.g()) != null && (bl2 = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) == bl4) {
            bl2 = bl4;
        } else {
            bl2 = 0;
            object = null;
        }
        long l8 = System.currentTimeMillis();
        int bl5 = 1000;
        long l9 = bl5;
        l8 /= l9;
        l9 = this.j();
        l8 -= l9;
        l9 = fSNConfig.getEffectInterval();
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            l10 = bl4;
        } else {
            l10 = 0;
            fSNConfig = null;
        }
        boolean bl6 = bl ^ true;
        boolean bl7 = l10 ^ 1;
        boolean bl8 = bl2 ^ 1;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "effectBlock: ";
        stringBuilder.append(string2);
        stringBuilder.append(bl6);
        String string3 = ", ";
        stringBuilder.append(string3);
        stringBuilder.append(bl7);
        stringBuilder.append(string3);
        stringBuilder.append(bl8);
        if (!bl || l10 == false || bl2 == 0) {
            bl3 = bl4;
        }
        return bl3 != 0;
    }

    private final long i() {
        Object object = this.a;
        boolean bl = ((d)object).j();
        long l8 = bl ? ((object = this.a.b()) != null ? ((FSNConfig)object).getDelayTime() : (long)20) : ((object = this.a.b()) != null ? ((FSNConfig)object).getDelayTime() : 900L);
        long l9 = 1000;
        return l8 * l9;
    }

    private final long j() {
        return this.k().getLong("dauupupup_last_effect_time", 0L);
    }

    private final c l() {
        return (c)this.e.getValue();
    }

    private final List m(FSNConfig object) {
        Object object2;
        long l8 = System.currentTimeMillis();
        int n8 = ((FSNConfig)object).getDayLimit();
        int n9 = 1;
        n8 = RangesKt.f(n8, n9);
        ArrayList<Object> arrayList = this.k();
        Object object3 = "dauupupup_show_time_day";
        String string2 = "";
        Object object4 = (arrayList = ((MMKV)((Object)arrayList)).getString((String)object3, string2)) == null ? string2 : arrayList;
        int n10 = object4.length();
        if (n10 == 0) {
            object2 = new ArrayList();
        } else {
            boolean bl;
            char[] cArray = new char[n9];
            n9 = 44;
            n10 = 0;
            cArray[0] = n9;
            int n11 = 6;
            object2 = StringsKt.R0((CharSequence)object4, cArray, false, 0, n11, null);
            arrayList = new ArrayList<Object>();
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                object3 = StringsKt.x((String)object2.next());
                if (object3 == null) continue;
                arrayList.add(object3);
            }
            object2 = CollectionsKt.U0(arrayList);
        }
        long l9 = (long)n8 * 86400000L;
        object = new FSNManager$getShowListTime$1(l8 -= l9);
        CollectionsKt.I(object2, (Function1)object);
        return object2;
    }

    private static final void q(FSNManager fSNManager, String string2) {
        Intrinsics.h(fSNManager, "this$0");
        Intrinsics.h(string2, "$eventSource");
        fSNManager.r(string2);
    }

    private final boolean s(FSNConfig fSNConfig) {
        List list2 = this.m(fSNConfig);
        int n8 = fSNConfig.getTimesLimit();
        boolean bl = true;
        n8 = RangesKt.f(n8, bl ? 1 : 0);
        int n9 = list2.size();
        if (n9 < n8) {
            bl = false;
        }
        return bl;
    }

    private final void u(FSNConfig object) {
        Object object2 = this.k();
        long l8 = System.currentTimeMillis();
        long l9 = 1000;
        ((MMKV)object2).putLong("dauupupup_last_effect_time", l8 /= l9);
        object = this.m((FSNConfig)object);
        object2 = System.currentTimeMillis();
        object.add(object2);
        object = CollectionsKt.s0((Iterable)object, ",", null, null, 0, null, null, 62, null);
        this.k().putString("dauupupup_show_time_day", (String)object);
    }

    public final void g() {
        c$a c$a = com.transsion.sunflower.c.d;
        Context context = this.b;
        c$a.a(context, 10001);
    }

    public final MMKV k() {
        Object object = this.d.getValue();
        Intrinsics.g(object, "<get-mmkv>(...)");
        return (MMKV)object;
    }

    public final void n(String string2) {
        block9: {
            if (string2 == null) break block9;
            int n8 = string2.hashCode();
            switch (n8) {
                default: {
                    break block9;
                }
                case 1019184907: {
                    String string3 = "android.intent.action.ACTION_POWER_CONNECTED";
                    n8 = string2.equals(string3) ? 1 : 0;
                    if (n8 != 0) break;
                    break block9;
                }
                case 823795052: {
                    String string4 = "android.intent.action.USER_PRESENT";
                    boolean bl = string2.equals(string4);
                    if (bl) {
                        this.c = false;
                    }
                    break block9;
                }
                case -1454123155: {
                    String string5 = "android.intent.action.SCREEN_ON";
                    boolean bl = string2.equals(string5);
                    if (bl) {
                        this.g();
                    }
                    break block9;
                }
                case -1886648615: {
                    String string6 = "android.intent.action.ACTION_POWER_DISCONNECTED";
                    n8 = string2.equals(string6) ? 1 : 0;
                    if (n8 != 0) break;
                    break block9;
                }
                case -2128145023: {
                    String string7 = "android.intent.action.SCREEN_OFF";
                    n8 = string2.equals(string7) ? 1 : 0;
                    if (n8 == 0) break block9;
                }
            }
            this.p(false, string2);
        }
    }

    public final void o() {
        Object object = new d$a();
        object = ((d$a)object).a();
        WorkManager workManager = WorkManager.f(this.b.getApplicationContext());
        ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.UPDATE;
        d d9 = this.a;
        boolean bl = d9.j();
        long l8 = bl ? 1L : (long)60;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        b0$a b0$a = new b0$a(FSIWorker.class, l8, timeUnit);
        object = (b0)((b0$a)b0$a.i((androidx.work.d)object)).b();
        workManager.e("FSIWorker", existingPeriodicWorkPolicy, (b0)object);
    }

    public final void p(boolean bl, String object) {
        String string2 = "eventSource";
        Intrinsics.h(object, string2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 > n9) {
            return;
        }
        int n10 = 24;
        if (n8 >= n10 && n8 <= n9 && !bl) {
            long l8 = this.i();
            Object object2 = new StringBuilder();
            String string3 = "onReceive: fsi delay:";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(l8);
            string2 = " start";
            ((StringBuilder)object2).append(string2);
            object2 = Result.Companion;
            object2 = this.b;
            object2 = ((Context)object2).getApplicationContext();
            string2 = "alarm";
            object2 = ((Context)object2).getSystemService(string2);
            string2 = "null cannot be cast to non-null type android.app.AlarmManager";
            Intrinsics.f(object2, string2);
            Object object3 = object2;
            object3 = (AlarmManager)object2;
            long l9 = System.currentTimeMillis();
            long l10 = this.i();
            long l11 = l9 + l10;
            String string4 = "tag";
            b b9 = new b(this, (String)object);
            object2 = Looper.getMainLooper();
            Handler handler = new Handler((Looper)object2);
            n10 = 0;
            string3 = null;
            com.transsion.sunflower.a.a((AlarmManager)object3, 0, l11, string4, b9, handler);
            object2 = Unit.a;
            try {
                Result.constructor-impl(object2);
            }
            catch (Throwable throwable) {
                object = Result.Companion;
                Object object4 = ResultKt.a(throwable);
                Result.constructor-impl(object4);
            }
        } else {
            this.r((String)object);
        }
    }

    public final void r(String object) {
        boolean bl;
        Object object2 = "eventSource";
        Intrinsics.h(object, (String)object2);
        boolean bl2 = this.c;
        if (bl2) {
            object = this.a.e();
            if (object != null) {
                object2 = "block by had post";
                object.invoke(object2);
            }
            return;
        }
        object2 = this.a.b();
        if (object2 == null) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by simba config null";
                object.invoke(object2);
            }
            return;
        }
        Object object3 = this.a.i();
        if (object3 != null && !(bl = ((Boolean)(object3 = (Boolean)object3.invoke())).booleanValue())) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by app foreground";
                object.invoke(object2);
            }
            return;
        }
        bl = this.h((FSNConfig)object2);
        if (bl) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by remote switcher";
                object.invoke(object2);
            }
            return;
        }
        bl = this.s((FSNConfig)object2);
        if (bl) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by remote times limit";
                object.invoke(object2);
            }
            return;
        }
        bl = this.f((FSNConfig)object2);
        if (bl) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by time limit";
                object.invoke(object2);
            }
            return;
        }
        bl = this.e();
        if (bl) {
            object = this.a.e();
            if (object != null) {
                object2 = " block by remote screen state";
                object.invoke(object2);
            }
            return;
        }
        object3 = this.a.h();
        if (object3 == null) {
            object = this.a.e();
            if (object != null) {
                object2 = ((FSNConfig)object2).getDeepLink();
                object3 = new StringBuilder();
                String string2 = " block by intent == null, deeplink:";
                ((StringBuilder)object3).append(string2);
                ((StringBuilder)object3).append((String)object2);
                object2 = ((StringBuilder)object3).toString();
                object.invoke(object2);
            }
            return;
        }
        Object object4 = this.b;
        int n8 = 0xC000000;
        boolean bl3 = true;
        object3 = PendingIntent.getActivity((Context)object4, bl3 ? 1 : 0, (Intent)object3, n8);
        object4 = this.l();
        this.u((FSNConfig)object2);
        object2 = this.a.f();
        if (object2 != null) {
            object2.invoke(object);
        }
        object2 = this.b;
        NotificationCompat$m notificationCompat$m = new NotificationCompat$m((Context)object2, "dauupupup");
        int n9 = this.a.d();
        notificationCompat$m = notificationCompat$m.J(n9).O(-1).l(bl3);
        Intrinsics.g(notificationCompat$m, "Builder(ctx, CHANNEL_ID)\u2026     .setAutoCancel(true)");
        ((c)object4).a((Context)object2, notificationCompat$m, (PendingIntent)object3, 10001);
        this.c = bl3;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("sendFSI-");
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" done");
    }

    public final void t(FSNConfig fSNConfig) {
        this.a.l(fSNConfig);
    }
}

