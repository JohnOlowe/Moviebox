package com.transsion.mbwidget.data;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.o;
import com.transsion.gslb.GslbSdk;
import com.transsion.mbwidget.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import lg.a;
import org.mvel2.ast.ASTNode;
import zg.c;

/* compiled from: source */
public final class SportWidgetDataManager {

    /* renamed from: a  reason: collision with root package name */
    public static final SportWidgetDataManager f55203a = new SportWidgetDataManager();

    /* renamed from: b  reason: collision with root package name */
    private static volatile long f55204b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile boolean f55205c;

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f55206d = LazyKt.b(new e());

    /* renamed from: e  reason: collision with root package name */
    private static SportMatch f55207e;

    /* renamed from: f  reason: collision with root package name */
    private static final y0 f55208f;

    /* renamed from: g  reason: collision with root package name */
    private static final i1 f55209g;

    static {
        y0 a11 = j1.a((Object) null);
        f55208f = a11;
        f55209g = a11;
    }

    private SportWidgetDataManager() {
    }

    private final void d() {
        Context context;
        int i11;
        AlarmManager alarmManager;
        f55204b = 0;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            context = GslbSdk.context.createDeviceProtectedStorageContext();
        } else {
            context = GslbSdk.context;
        }
        Intent intent = new Intent(context, SportWidgetRefreshReceiver.class);
        intent.setAction("com.transsion.mbwidget.ACTION_MATCH_REFRESH");
        if (i12 >= 31) {
            i11 = 201326592;
        } else {
            i11 = ASTNode.NOJIT;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 202603051, intent, i11);
        Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (systemService instanceof AlarmManager) {
            alarmManager = (AlarmManager) systemService;
        } else {
            alarmManager = null;
        }
        if (alarmManager != null) {
            alarmManager.cancel(broadcast);
        }
        a.f27369a.c("SportWidget", "Cancel match refresh alarm", true);
    }

    /* access modifiers changed from: private */
    public final void f() {
        f55207e = null;
        t1 unused = k.d(o0.a(kotlinx.coroutines.y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SportWidgetDataManager$forceRefresh$1((Continuation<? super SportWidgetDataManager$forceRefresh$1>) null), 3, (Object) null);
    }

    private final SportMatch i() {
        try {
            String string = d.f55196a.k().getString("sport_widget_match_cache", (String) null);
            if (string != null) {
                return (SportMatch) o.d(string, SportMatch.class);
            }
            return null;
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = a.f27369a;
            String message = exc.getMessage();
            a.C0299a.k(aVar, "SportWidget", "Get cached match error: " + message, exc, false, 8, (Object) null);
            return null;
        }
    }

    private final a j() {
        return (a) f55206d.getValue();
    }

    /* access modifiers changed from: private */
    public static final a n() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009c A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009d A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a0 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a7 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00aa A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0111 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(kotlin.coroutines.Continuation r20) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            boolean r2 = r0 instanceof com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1
            if (r2 == 0) goto L_0x0018
            r2 = r0
            com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1 r2 = (com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0018
            int r3 = r3 - r4
            r2.label = r3
        L_0x0016:
            r6 = r2
            goto L_0x001e
        L_0x0018:
            com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1 r2 = new com.transsion.mbwidget.data.SportWidgetDataManager$requestMatch$1
            r2.<init>(r1, r0)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r6.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r6.label
            r9 = 0
            java.lang.String r10 = "SportWidget"
            r11 = 1
            if (r3 == 0) goto L_0x0049
            if (r3 != r11) goto L_0x0041
            java.lang.Object r2 = r6.L$2
            com.transsion.mbwidget.data.SportWidgetDataManager r2 = (com.transsion.mbwidget.data.SportWidgetDataManager) r2
            java.lang.Object r3 = r6.L$1
            kotlin.jvm.internal.Ref$BooleanRef r3 = (kotlin.jvm.internal.Ref.BooleanRef) r3
            java.lang.Object r4 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003e }
            goto L_0x008d
        L_0x003e:
            r0 = move-exception
            goto L_0x0124
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0049:
            kotlin.ResultKt.b(r0)
            boolean r0 = f55205c
            if (r0 == 0) goto L_0x0060
            lg.a$a r12 = lg.a.f27369a
            r16 = 4
            r17 = 0
            java.lang.String r13 = "SportWidget"
            java.lang.String r14 = "[Lab] requestMatch started (laboratory trigger)"
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
            f55205c = r9
        L_0x0060:
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r13 = new kotlin.jvm.internal.Ref$BooleanRef
            r13.<init>()
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0121 }
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0121 }
            java.lang.String r3 = "Request match from API..."
            r0.c(r10, r3, r11)     // Catch:{ all -> 0x0121 }
            com.transsion.mbwidget.data.a r3 = r19.j()     // Catch:{ all -> 0x0121 }
            r6.L$0 = r12     // Catch:{ all -> 0x0121 }
            r6.L$1 = r13     // Catch:{ all -> 0x0121 }
            r6.L$2 = r1     // Catch:{ all -> 0x0121 }
            r6.label = r11     // Catch:{ all -> 0x0121 }
            r4 = 0
            r5 = 0
            r7 = 3
            r8 = 0
            java.lang.Object r0 = com.transsion.mbwidget.data.a.C0685a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0121 }
            if (r0 != r2) goto L_0x008a
            return r2
        L_0x008a:
            r2 = r1
            r4 = r12
            r3 = r13
        L_0x008d:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0     // Catch:{ all -> 0x003e }
            java.lang.String r5 = r0.getCode()     // Catch:{ all -> 0x003e }
            java.lang.String r6 = "0"
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)     // Catch:{ all -> 0x003e }
            r6 = 0
            if (r5 == 0) goto L_0x009d
            goto L_0x009e
        L_0x009d:
            r0 = r6
        L_0x009e:
            if (r0 == 0) goto L_0x00a7
            java.lang.Object r0 = r0.getData()     // Catch:{ all -> 0x003e }
            com.transsion.mbwidget.data.BffMatchData r0 = (com.transsion.mbwidget.data.BffMatchData) r0     // Catch:{ all -> 0x003e }
            goto L_0x00a8
        L_0x00a7:
            r0 = r6
        L_0x00a8:
            if (r0 == 0) goto L_0x0111
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x003e }
            java.util.List r7 = r0.getList()     // Catch:{ all -> 0x003e }
            if (r7 == 0) goto L_0x00b6
            int r9 = r7.size()     // Catch:{ all -> 0x003e }
        L_0x00b6:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x003e }
            r7.<init>()     // Catch:{ all -> 0x003e }
            java.lang.String r8 = "API request success, data list size: "
            r7.append(r8)     // Catch:{ all -> 0x003e }
            r7.append(r9)     // Catch:{ all -> 0x003e }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x003e }
            r5.c(r10, r7, r11)     // Catch:{ all -> 0x003e }
            java.util.List r0 = r0.getList()     // Catch:{ all -> 0x003e }
            com.transsion.mbwidget.data.ServerMatchItem r0 = com.transsion.mbwidget.data.c.a(r0)     // Catch:{ all -> 0x003e }
            if (r0 == 0) goto L_0x00d9
            com.transsion.mbwidget.data.SportMatch r0 = com.transsion.mbwidget.data.c.b(r0)     // Catch:{ all -> 0x003e }
            goto L_0x00da
        L_0x00d9:
            r0 = r6
        L_0x00da:
            if (r0 == 0) goto L_0x0104
            r2.r(r0)     // Catch:{ all -> 0x003e }
            f55207e = r0     // Catch:{ all -> 0x003e }
            kotlinx.coroutines.flow.y0 r6 = f55208f     // Catch:{ all -> 0x003e }
            r6.setValue(r0)     // Catch:{ all -> 0x003e }
            java.lang.String r6 = r0.getMatchId()     // Catch:{ all -> 0x003e }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x003e }
            r7.<init>()     // Catch:{ all -> 0x003e }
            java.lang.String r8 = "Request match success: "
            r7.append(r8)     // Catch:{ all -> 0x003e }
            r7.append(r6)     // Catch:{ all -> 0x003e }
            java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x003e }
            r5.c(r10, r6, r11)     // Catch:{ all -> 0x003e }
            r2.s(r0)     // Catch:{ all -> 0x003e }
            r4.element = r0     // Catch:{ all -> 0x003e }
            goto L_0x011a
        L_0x0104:
            java.lang.String r0 = "No valid match from API response (conversion failed or empty list)"
            r5.c(r10, r0, r11)     // Catch:{ all -> 0x003e }
            f55207e = r6     // Catch:{ all -> 0x003e }
            kotlinx.coroutines.flow.y0 r0 = f55208f     // Catch:{ all -> 0x003e }
            r0.setValue(r6)     // Catch:{ all -> 0x003e }
            goto L_0x011a
        L_0x0111:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x003e }
            java.lang.String r2 = "API response failed, need fallback"
            r0.c(r10, r2, r11)     // Catch:{ all -> 0x003e }
            r3.element = r11     // Catch:{ all -> 0x003e }
        L_0x011a:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003e }
            goto L_0x012e
        L_0x0121:
            r0 = move-exception
            r4 = r12
            r3 = r13
        L_0x0124:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x012e:
            java.lang.Throwable r15 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r15 == 0) goto L_0x0158
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r0 = r15.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Request match error: "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r14 = r2.toString()
            r17 = 8
            r18 = 0
            java.lang.String r13 = "SportWidget"
            r16 = 0
            lg.a.C0299a.k(r12, r13, r14, r15, r16, r17, r18)
            r3.element = r11
        L_0x0158:
            T r0 = r4.element
            if (r0 != 0) goto L_0x016d
            boolean r0 = r3.element
            if (r0 == 0) goto L_0x016d
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r2 = "API failed, use fallback data (cache > mock)"
            r0.c(r10, r2, r11)
            com.transsion.mbwidget.data.SportMatch r0 = r19.t()
            r4.element = r0
        L_0x016d:
            T r0 = r4.element
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.SportWidgetDataManager.q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void r(SportMatch sportMatch) {
        try {
            d.f55196a.k().putString("sport_widget_match_cache", o.j(sportMatch));
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = a.f27369a;
            String message = exc.getMessage();
            a.C0299a.k(aVar, "SportWidget", "Save cache error: " + message, exc, false, 8, (Object) null);
        }
    }

    private final void s(SportMatch sportMatch) {
        Context context;
        int i11;
        AlarmManager alarmManager;
        if (sportMatch.getStatus() == MatchStatus.NOT_START && sportMatch.getMatchTime() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long matchTime = sportMatch.getMatchTime() + 300000;
            long j11 = matchTime - currentTimeMillis;
            if (j11 <= 0) {
                a.C0299a aVar = a.f27369a;
                String matchId = sportMatch.getMatchId();
                MatchStatus status = sportMatch.getStatus();
                aVar.c("SportWidget", "Skip scheduleMatchRefresh: triggerAt=" + matchTime + ", now=" + currentTimeMillis + ", delta=" + j11 + ", matchId=" + matchId + ", status=" + status, true);
                return;
            }
            long j12 = f55204b;
            if (currentTimeMillis + 1 > j12 || j12 >= matchTime) {
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 24) {
                    context = GslbSdk.context.createDeviceProtectedStorageContext();
                } else {
                    context = GslbSdk.context;
                }
                Intent intent = new Intent(context, SportWidgetRefreshReceiver.class);
                intent.setAction("com.transsion.mbwidget.ACTION_MATCH_REFRESH");
                if (i12 >= 31) {
                    i11 = 201326592;
                } else {
                    i11 = ASTNode.NOJIT;
                }
                PendingIntent broadcast = PendingIntent.getBroadcast(context, 202603051, intent, i11);
                Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                if (systemService instanceof AlarmManager) {
                    alarmManager = (AlarmManager) systemService;
                } else {
                    alarmManager = null;
                }
                if (alarmManager != null) {
                    alarmManager.setAndAllowWhileIdle(0, matchTime, broadcast);
                    f55204b = matchTime;
                }
                a.C0299a aVar2 = a.f27369a;
                String matchId2 = sportMatch.getMatchId();
                aVar2.c("SportWidget", "Schedule match refresh at " + matchTime + " (in " + j11 + "ms), matchId=" + matchId2, true);
                return;
            }
            a.C0299a aVar3 = a.f27369a;
            String matchId3 = sportMatch.getMatchId();
            aVar3.c("SportWidget", "Skip scheduleMatchRefresh: keep earlier alarm at " + j12 + ", new trigger " + matchTime + " is later, matchId=" + matchId3, true);
        }
    }

    private final SportMatch t() {
        a.C0299a aVar = a.f27369a;
        aVar.c("SportWidget", "Using fallback data...", true);
        SportMatch i11 = i();
        if (i11 != null) {
            String matchId = i11.getMatchId();
            aVar.c("SportWidget", "Use cached match as fallback: " + matchId, true);
            f55207e = i11;
            f55208f.setValue(i11);
            s(i11);
            return i11;
        }
        aVar.c("SportWidget", "Mock fallback disabled, return null to show Fallback UI", true);
        return null;
    }

    public final void e() {
        f55207e = null;
        f55208f.setValue((Object) null);
    }

    public final Object g(Continuation continuation) {
        a.f27369a.c("SportWidget", "Force refresh for match change (periodic or after match start)", true);
        Object q11 = q(continuation);
        if (q11 == IntrinsicsKt.f()) {
            return q11;
        }
        return Unit.f74408a;
    }

    public final void h() {
        f55205c = true;
        a.f27369a.c("SportWidget", "[Lab] forceRefresh triggered from Laboratory", true);
        f();
    }

    public final Object k(Continuation continuation) {
        String str;
        if (f55207e == null) {
            return q(continuation);
        }
        a.C0299a aVar = a.f27369a;
        SportMatch sportMatch = f55207e;
        if (sportMatch != null) {
            str = sportMatch.getMatchId();
        } else {
            str = null;
        }
        aVar.c("SportWidget", "Return memory cached match: " + str, true);
        return f55207e;
    }

    public final boolean l(SportMatch sportMatch) {
        if (sportMatch == null || !d.f55225a.a(sportMatch)) {
            return false;
        }
        return true;
    }

    public final boolean m(SportMatch sportMatch) {
        if (sportMatch == null || !d.f55225a.b(sportMatch)) {
            return false;
        }
        return true;
    }

    public final void o() {
        a.f27369a.c("SportWidget", "All sport widgets removed, clear memory and persistent cache", true);
        d();
        f55207e = null;
        f55208f.setValue((Object) null);
        try {
            d.f55196a.k().remove("sport_widget_match_cache");
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = a.f27369a;
            String message = exc.getMessage();
            a.C0299a.k(aVar, "SportWidget", "Clear persistent cache error: " + message, exc, false, 8, (Object) null);
        }
    }

    public final void p() {
        a.f27369a.c("SportWidget", "Refresh on user click (likely viewing live match)", true);
        t1 unused = k.d(o0.a(kotlinx.coroutines.y0.c()), (CoroutineContext) null, (CoroutineStart) null, new SportWidgetDataManager$refreshOnUserClick$1((Continuation<? super SportWidgetDataManager$refreshOnUserClick$1>) null), 3, (Object) null);
    }
}
