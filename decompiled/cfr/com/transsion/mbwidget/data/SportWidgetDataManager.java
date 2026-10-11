/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.profileinstaller.b;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.gslb.GslbSdk;
import com.transsion.mbwidget.d;
import com.transsion.mbwidget.data.BffMatchData;
import com.transsion.mbwidget.data.MatchStatus;
import com.transsion.mbwidget.data.ServerMatchItem;
import com.transsion.mbwidget.data.SportMatch;
import com.transsion.mbwidget.data.SportWidgetDataManager$forceRefresh$1;
import com.transsion.mbwidget.data.SportWidgetDataManager$refreshOnUserClick$1;
import com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1;
import com.transsion.mbwidget.data.SportWidgetRefreshReceiver;
import com.transsion.mbwidget.data.a;
import com.transsion.mbwidget.data.a$a;
import com.transsion.mbwidget.data.c;
import com.transsion.mbwidget.data.e;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SportWidgetDataManager {
    public static final SportWidgetDataManager a;
    private static volatile long b;
    private static volatile boolean c;
    private static final Lazy d;
    private static SportMatch e;
    private static final kotlinx.coroutines.flow.y0 f;
    private static final i1 g;

    static {
        Object object = new SportWidgetDataManager();
        a = object;
        object = new e();
        d = LazyKt.b((Function0)object);
        f = object = j1.a(null);
        g = object;
    }

    private SportWidgetDataManager() {
    }

    public static /* synthetic */ a a() {
        return SportWidgetDataManager.n();
    }

    public static final /* synthetic */ void b(SportWidgetDataManager sportWidgetDataManager) {
        sportWidgetDataManager.f();
    }

    public static final /* synthetic */ Object c(SportWidgetDataManager sportWidgetDataManager, Continuation continuation) {
        return sportWidgetDataManager.q(continuation);
    }

    private final void d() {
        long l8;
        b = l8 = 0L;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        Object object = n8 >= n9 ? androidx.profileinstaller.b.a(GslbSdk.context) : GslbSdk.context;
        Object object2 = new Intent((Context)object, SportWidgetRefreshReceiver.class);
        String string2 = "com.transsion.mbwidget.ACTION_MATCH_REFRESH";
        ((Intent)object2).setAction(string2);
        int n10 = 31;
        n8 = n8 >= n10 ? 0xC000000 : 0x8000000;
        n10 = 202603051;
        PendingIntent pendingIntent = PendingIntent.getBroadcast((Context)object, n10, (Intent)object2, n8);
        object2 = "alarm";
        object = ((Context)object).getSystemService((String)object2);
        boolean bl = object instanceof AlarmManager;
        if (bl) {
            object = (AlarmManager)object;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null) {
            ((AlarmManager)object).cancel(pendingIntent);
        }
        lg.a.a.c("SportWidget", "Cancel match refresh alarm", true);
    }

    private final void f() {
        e = null;
        n0 n02 = o0.a(y0.b());
        SportWidgetDataManager$forceRefresh$1 sportWidgetDataManager$forceRefresh$1 = new SportWidgetDataManager$forceRefresh$1(null);
        i.d(n02, null, null, sportWidgetDataManager$forceRefresh$1, 3, null);
    }

    private final SportMatch i() {
        Object object;
        block6: {
            object = null;
            Object object2 = com.transsion.mbwidget.d.a;
            object2 = ((d)object2).k();
            Class<SportMatch> clazz = "sport_widget_match_cache";
            object2 = ((MMKV)object2).getString((String)((Object)clazz), null);
            if (object2 == null) break block6;
            clazz = SportMatch.class;
            object2 = o.d((String)object2, clazz);
            try {
                object = object2 = (SportMatch)object2;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                clazz = lg.a.a;
                String string2 = exception.getMessage();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("Get cached match error: ");
                charSequence.append(string2);
                String string3 = charSequence.toString();
                int n8 = 8;
                charSequence = "SportWidget";
                lg.a$a.k(clazz, (String)charSequence, string3, exception2, false, n8, null);
            }
        }
        return object;
    }

    private final a j() {
        return (a)d.getValue();
    }

    private static final a n() {
        return (a)zg.c.e.a().h(a.class);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object q(Continuation var1_1) {
        block22: {
            block24: {
                var2_2 = this;
                var3_3 = var1_1;
                var4_6 = var1_1 instanceof SportWidgetDataManager$requestMatch$1;
                if (!var4_6) ** GOTO lbl-1000
                var5_7 = var1_1;
                var5_7 = (SportWidgetDataManager$requestMatch$1)var1_1;
                var6_8 = var5_7.label;
                var7_9 = -1 << -1;
                var8_10 = var6_8 & var7_9;
                if (var8_10 != 0) {
                    var5_7.label = var6_8 -= var7_9;
                } else lbl-1000:
                // 2 sources

                {
                    var5_7 = new SportWidgetDataManager$requestMatch$1(var2_2, (Continuation)var3_3);
                }
                var9_11 = var5_7;
                var3_3 = var5_7.result;
                var5_7 = IntrinsicsKt.f();
                var6_8 = var9_11.label;
                var10_12 = 0;
                var11_13 = "SportWidget";
                var12_14 = 1;
                if (var6_8 == 0) ** GOTO lbl33
                if (var6_8 != var12_14) {
                    var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var3_3;
                }
                var5_7 = (SportWidgetDataManager)var9_11.L$2;
                var13_15 = (Ref$BooleanRef)var9_11.L$1;
                var14_16 = (Ref$ObjectRef)var9_11.L$0;
                ResultKt.b(var3_3);
                break block24;
                finally {
                    break block22;
                }
lbl33:
                // 1 sources

                ResultKt.b(var3_3);
                var15_17 = SportWidgetDataManager.c;
                if (var15_17) {
                    var16_18 = lg.a.a;
                    var17_19 = 4;
                    var18_20 = 0;
                    var19_21 = "SportWidget";
                    var20_22 = "[Lab] requestMatch started (laboratory trigger)";
                    var21_23 = null;
                    lg.a$a.f((lg.a$a)var16_18, (String)var19_21, var20_22, false, var17_19, null);
                    SportWidgetDataManager.c = false;
                }
                var16_18 = new Ref$ObjectRef();
                var19_21 = new Ref$BooleanRef();
                try {
                    var3_3 = Result.Companion;
                    var3_3 = lg.a.a;
                    var13_15 = "Request match from API...";
                    var3_3.c(var11_13, (String)var13_15, (boolean)var12_14);
                    var13_15 = this.j();
                    var9_11.L$0 = var16_18;
                    var9_11.L$1 = var19_21;
                    var9_11.L$2 = var2_2;
                    var9_11.label = var12_14;
                    var7_9 = 0;
                    var14_16 = null;
                    var8_10 = 0;
                    var22_24 = null;
                    var23_25 = 3;
                    var24_26 = null;
                    var3_3 = a$a.a((a)var13_15, null, null, (Continuation)var9_11, var23_25, null);
                    if (var3_3 == var5_7) {
                        return var5_7;
                    }
                    var5_7 = var2_2;
                    var14_16 = var16_18;
                    var13_15 = var19_21;
                }
                catch (Throwable var3_5) {
                    var14_16 = var16_18;
                    var13_15 = var19_21;
                    break block22;
                }
            }
            var3_3 = (BaseDto)var3_3;
            var22_24 = var3_3.getCode();
            var9_11 = "0";
            var8_10 = (int)Intrinsics.c(var22_24, var9_11);
            var9_11 = null;
            if (var8_10 == 0) {
                var15_17 = false;
                var3_3 = null;
            }
            if (var3_3 != null) {
                var3_3 = var3_3.getData();
                var3_3 = (BffMatchData)var3_3;
            } else {
                var15_17 = false;
                var3_3 = null;
            }
            if (var3_3 != null) {
                var22_24 = lg.a.a;
                var25_27 = var3_3.getList();
                if (var25_27 != null) {
                    var10_12 = var25_27.size();
                }
                var25_27 = new StringBuilder();
                var24_26 = "API request success, data list size: ";
                var25_27.append(var24_26);
                var25_27.append(var10_12);
                var25_27 = var25_27.toString();
                var22_24.c(var11_13, (String)var25_27, (boolean)var12_14);
                var3_3 = var3_3.getList();
                var3_3 = com.transsion.mbwidget.data.c.a((List)var3_3);
                if (var3_3 != null) {
                    var3_3 = com.transsion.mbwidget.data.c.b((ServerMatchItem)var3_3);
                } else {
                    var15_17 = false;
                    var3_3 = null;
                }
                if (var3_3 != null) {
                    super.r((SportMatch)var3_3);
                    SportWidgetDataManager.e = var3_3;
                    var9_11 = SportWidgetDataManager.f;
                    var9_11.setValue(var3_3);
                    var9_11 = var3_3.getMatchId();
                    var25_27 = new StringBuilder();
                    var24_26 = "Request match success: ";
                    var25_27.append(var24_26);
                    var25_27.append((String)var9_11);
                    var9_11 = var25_27.toString();
                    var22_24.c(var11_13, (String)var9_11, (boolean)var12_14);
                    super.s((SportMatch)var3_3);
                    var14_16.element = var3_3;
                } else {
                    var3_3 = "No valid match from API response (conversion failed or empty list)";
                    var22_24.c(var11_13, (String)var3_3, (boolean)var12_14);
                    SportWidgetDataManager.e = null;
                    var3_3 = SportWidgetDataManager.f;
                    var3_3.setValue(null);
                }
            } else {
                var3_3 = lg.a.a;
                var5_7 = "API response failed, need fallback";
                var3_3.c(var11_13, (String)var5_7, (boolean)var12_14);
                var13_15.element = var12_14;
            }
            var3_3 = Unit.a;
            var3_3 = Result.constructor-impl(var3_3);
            return var3_3;
        }
        var5_7 = Result.Companion;
        var3_3 = Result.constructor-impl(ResultKt.a((Throwable)var3_3));
        var21_23 = Result.exceptionOrNull-impl(var3_3);
        if (var21_23 != null) {
            var16_18 = lg.a.a;
            var3_3 = var21_23.getMessage();
            var5_7 = new StringBuilder();
            var22_24 = "Request match error: ";
            var5_7.append((String)var22_24);
            var5_7.append((String)var3_3);
            var20_22 = var5_7.toString();
            var18_20 = 8;
            var19_21 = "SportWidget";
            var17_19 = 0;
            lg.a$a.k((lg.a$a)var16_18, (String)var19_21, var20_22, var21_23, false, var18_20, null);
            var13_15.element = var12_14;
        }
        if ((var3_3 = var14_16.element) != null) return var14_16.element;
        var15_17 = var13_15.element;
        if (var15_17 == false) return var14_16.element;
        var3_3 = lg.a.a;
        var5_7 = "API failed, use fallback data (cache > mock)";
        var3_3.c(var11_13, (String)var5_7, (boolean)var12_14);
        var14_16.element = var3_3 = this.t();
        return var14_16.element;
    }

    private final void r(SportMatch object) {
        object = o.j(object);
        Object object2 = com.transsion.mbwidget.d.a;
        object2 = ((d)object2).k();
        CharSequence charSequence = "sport_widget_match_cache";
        try {
            ((MMKV)object2).putString((String)charSequence, (String)object);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            object2 = lg.a.a;
            String string2 = exception.getMessage();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("Save cache error: ");
            ((StringBuilder)charSequence).append(string2);
            String string3 = ((StringBuilder)charSequence).toString();
            int n8 = 8;
            charSequence = "SportWidget";
            lg.a$a.k((lg.a$a)object2, (String)charSequence, string3, exception2, false, n8, null);
        }
    }

    private final void s(SportMatch object) {
        long l8;
        Object object2;
        Object object3 = ((SportMatch)object).getStatus();
        if (object3 != (object2 = MatchStatus.NOT_START)) {
            return;
        }
        long l9 = ((SportMatch)object).getMatchTime();
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            return;
        }
        l9 = System.currentTimeMillis();
        long l12 = ((SportMatch)object).getMatchTime() + 300000L;
        long l13 = l12 - l9;
        long l14 = l13 == l8 ? 0 : (l13 < l8 ? -1 : 1);
        boolean bl = true;
        String string2 = "SportWidget";
        if (l14 <= 0) {
            lg.a$a a$a = lg.a.a;
            String string3 = ((SportMatch)object).getMatchId();
            object = ((SportMatch)object).getStatus();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Skip scheduleMatchRefresh: triggerAt=");
            stringBuilder.append(l12);
            stringBuilder.append(", now=");
            stringBuilder.append(l9);
            stringBuilder.append(", delta=");
            stringBuilder.append(l13);
            stringBuilder.append(", matchId=");
            stringBuilder.append(string3);
            stringBuilder.append(", status=");
            stringBuilder.append(object);
            object = stringBuilder.toString();
            a$a.c(string2, (String)object, bl);
            return;
        }
        long l15 = 1L;
        long l16 = b;
        long l17 = (l9 += l15) - l16;
        l11 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
        if (l11 <= 0 && (l11 = l16 == l12 ? 0 : (l16 < l12 ? -1 : 1)) < 0) {
            object3 = lg.a.a;
            object = ((SportMatch)object).getMatchId();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Skip scheduleMatchRefresh: keep earlier alarm at ");
            ((StringBuilder)object2).append(l16);
            ((StringBuilder)object2).append(", new trigger ");
            ((StringBuilder)object2).append(l12);
            ((StringBuilder)object2).append(" is later, matchId=");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            ((lg.a$a)object3).c(string2, (String)object, bl);
            return;
        }
        l11 = Build.VERSION.SDK_INT;
        int n8 = 24;
        object2 = l11 >= n8 ? androidx.profileinstaller.b.a(GslbSdk.context) : GslbSdk.context;
        Object object4 = new Intent((Context)object2, SportWidgetRefreshReceiver.class);
        String string4 = "com.transsion.mbwidget.ACTION_MATCH_REFRESH";
        ((Intent)object4).setAction(string4);
        int n9 = 31;
        l11 = l11 >= n9 ? (long)0xC000000 : (long)0x8000000;
        n9 = 202603051;
        object3 = PendingIntent.getBroadcast((Context)object2, n9, (Intent)object4, (int)l11);
        object4 = "alarm";
        object2 = ((Context)object2).getSystemService((String)object4);
        l14 = object2 instanceof AlarmManager;
        if (l14 != false) {
            object2 = (AlarmManager)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null) {
            l14 = 0;
            object4 = null;
            ((AlarmManager)object2).setAndAllowWhileIdle(0, l12, (PendingIntent)object3);
            b = l12;
        }
        object3 = lg.a.a;
        object = ((SportMatch)object).getMatchId();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("Schedule match refresh at ");
        ((StringBuilder)object2).append(l12);
        ((StringBuilder)object2).append(" (in ");
        ((StringBuilder)object2).append(l13);
        ((StringBuilder)object2).append("ms), matchId=");
        ((StringBuilder)object2).append((String)object);
        object = ((StringBuilder)object2).toString();
        ((lg.a$a)object3).c(string2, (String)object, bl);
    }

    private final SportMatch t() {
        lg.a$a a$a = lg.a.a;
        String string2 = "SportWidget";
        boolean bl = true;
        a$a.c(string2, "Using fallback data...", bl);
        SportMatch sportMatch = this.i();
        if (sportMatch != null) {
            String string3 = sportMatch.getMatchId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Use cached match as fallback: ");
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
            a$a.c(string2, string3, bl);
            e = sportMatch;
            f.setValue(sportMatch);
            this.s(sportMatch);
            return sportMatch;
        }
        a$a.c(string2, "Mock fallback disabled, return null to show Fallback UI", bl);
        return null;
    }

    public final void e() {
        e = null;
        f.setValue(null);
    }

    public final Object g(Continuation object) {
        Object object2 = lg.a.a;
        String string2 = "Force refresh for match change (periodic or after match start)";
        boolean bl = true;
        String string3 = "SportWidget";
        ((lg.a$a)object2).c(string3, string2, bl);
        object = this.q((Continuation)object);
        object2 = IntrinsicsKt.f();
        if (object == object2) {
            return object;
        }
        return Unit.a;
    }

    public final void h() {
        boolean bl;
        c = bl = true;
        lg.a.a.c("SportWidget", "[Lab] forceRefresh triggered from Laboratory", bl);
        this.f();
    }

    public final Object k(Continuation object) {
        Object object2 = e;
        if (object2 != null) {
            object = lg.a.a;
            object2 = e;
            object2 = object2 != null ? ((SportMatch)object2).getMatchId() : null;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Return memory cached match: ");
            stringBuilder.append((String)object2);
            object2 = stringBuilder.toString();
            ((lg.a$a)object).c("SportWidget", (String)object2, true);
            return e;
        }
        return this.q((Continuation)object);
    }

    public final boolean l(SportMatch sportMatch) {
        com.transsion.mbwidget.data.d d9;
        boolean bl;
        if (sportMatch != null && (bl = (d9 = com.transsion.mbwidget.data.d.a).a(sportMatch))) {
            bl = true;
        } else {
            bl = false;
            sportMatch = null;
        }
        return bl;
    }

    public final boolean m(SportMatch sportMatch) {
        com.transsion.mbwidget.data.d d9;
        boolean bl;
        if (sportMatch != null && (bl = (d9 = com.transsion.mbwidget.data.d.a).b(sportMatch))) {
            bl = true;
        } else {
            bl = false;
            sportMatch = null;
        }
        return bl;
    }

    public final void o() {
        Object object = lg.a.a;
        boolean bl = true;
        String string2 = "SportWidget";
        ((lg.a$a)object).c(string2, "All sport widgets removed, clear memory and persistent cache", bl);
        this.d();
        object = null;
        e = null;
        Object object2 = f;
        object2.setValue(null);
        object = com.transsion.mbwidget.d.a;
        object = ((d)object).k();
        object2 = "sport_widget_match_cache";
        try {
            ((MMKV)object).remove((String)object2);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            object2 = lg.a.a;
            String string3 = exception.getMessage();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("Clear persistent cache error: ");
            charSequence.append(string3);
            string2 = charSequence.toString();
            int n8 = 8;
            charSequence = "SportWidget";
            lg.a$a.k((lg.a$a)object2, (String)charSequence, string2, exception2, false, n8, null);
        }
    }

    public final void p() {
        lg.a.a.c("SportWidget", "Refresh on user click (likely viewing live match)", true);
        n0 n02 = o0.a(y0.c());
        SportWidgetDataManager$refreshOnUserClick$1 sportWidgetDataManager$refreshOnUserClick$1 = new SportWidgetDataManager$refreshOnUserClick$1(null);
        i.d(n02, null, null, sportWidgetDataManager$refreshOnUserClick$1, 3, null);
    }
}

