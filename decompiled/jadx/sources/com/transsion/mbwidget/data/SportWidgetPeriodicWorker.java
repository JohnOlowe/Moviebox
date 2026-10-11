package com.transsion.mbwidget.data;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH@¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/transsion/mbwidget/data/SportWidgetPeriodicWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/s$a;", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "a", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SportWidgetPeriodicWorker extends CoroutineWorker {

    /* renamed from: g  reason: collision with root package name */
    public static final a f55210g = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SportWidgetPeriodicWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008b A[Catch:{ all -> 0x0037 }, LOOP:0: B:25:0x0089->B:26:0x008b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object n(kotlin.coroutines.Continuation r14) {
        /*
            r13 = this;
            r0 = 1
            boolean r1 = r14 instanceof com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1
            if (r1 == 0) goto L_0x0014
            r1 = r14
            com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1 r1 = (com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0014
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x0019
        L_0x0014:
            com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1 r1 = new com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1
            r1.<init>(r13, r14)
        L_0x0019:
            java.lang.Object r14 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r1.label
            java.lang.String r4 = "SportWidget"
            if (r3 == 0) goto L_0x0042
            if (r3 != r0) goto L_0x003a
            java.lang.Object r2 = r1.L$2
            int[] r2 = (int[]) r2
            java.lang.Object r3 = r1.L$1
            android.appwidget.AppWidgetManager r3 = (android.appwidget.AppWidgetManager) r3
            java.lang.Object r1 = r1.L$0
            com.transsion.mbwidget.data.SportWidgetPeriodicWorker r1 = (com.transsion.mbwidget.data.SportWidgetPeriodicWorker) r1
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x0037 }
            goto L_0x0083
        L_0x0037:
            r14 = move-exception
            goto L_0x00ca
        L_0x003a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0042:
            kotlin.ResultKt.b(r14)
            kotlin.Result$Companion r14 = kotlin.Result.Companion     // Catch:{ all -> 0x0037 }
            android.content.Context r14 = r13.a()     // Catch:{ all -> 0x0037 }
            android.appwidget.AppWidgetManager r3 = android.appwidget.AppWidgetManager.getInstance(r14)     // Catch:{ all -> 0x0037 }
            android.content.ComponentName r14 = new android.content.ComponentName     // Catch:{ all -> 0x0037 }
            android.content.Context r5 = r13.a()     // Catch:{ all -> 0x0037 }
            java.lang.Class<com.transsion.mbwidget.SportSchedulePreviewWidgetProvider> r6 = com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.class
            r14.<init>(r5, r6)     // Catch:{ all -> 0x0037 }
            int[] r14 = r3.getAppWidgetIds(r14)     // Catch:{ all -> 0x0037 }
            kotlin.jvm.internal.Intrinsics.e(r14)     // Catch:{ all -> 0x0037 }
            int r5 = r14.length     // Catch:{ all -> 0x0037 }
            if (r5 != 0) goto L_0x0070
            lg.a$a r14 = lg.a.f27369a     // Catch:{ all -> 0x0037 }
            java.lang.String r1 = "SportWidgetPeriodicWorker: no sport widget instance, skip"
            r14.c(r4, r1, r0)     // Catch:{ all -> 0x0037 }
            androidx.work.s$a r14 = androidx.work.s.a.c()     // Catch:{ all -> 0x0037 }
            goto L_0x00c5
        L_0x0070:
            com.transsion.mbwidget.data.SportWidgetDataManager r5 = com.transsion.mbwidget.data.SportWidgetDataManager.f55203a     // Catch:{ all -> 0x0037 }
            r1.L$0 = r13     // Catch:{ all -> 0x0037 }
            r1.L$1 = r3     // Catch:{ all -> 0x0037 }
            r1.L$2 = r14     // Catch:{ all -> 0x0037 }
            r1.label = r0     // Catch:{ all -> 0x0037 }
            java.lang.Object r1 = r5.g(r1)     // Catch:{ all -> 0x0037 }
            if (r1 != r2) goto L_0x0081
            return r2
        L_0x0081:
            r1 = r13
            r2 = r14
        L_0x0083:
            kotlin.jvm.internal.Intrinsics.e(r2)     // Catch:{ all -> 0x0037 }
            int r14 = r2.length     // Catch:{ all -> 0x0037 }
            r5 = 0
            r12 = r5
        L_0x0089:
            if (r12 >= r14) goto L_0x00a5
            r8 = r2[r12]     // Catch:{ all -> 0x0037 }
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion r5 = com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.f55191a     // Catch:{ all -> 0x0037 }
            android.content.Context r6 = r1.a()     // Catch:{ all -> 0x0037 }
            java.lang.String r7 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r7)     // Catch:{ all -> 0x0037 }
            kotlin.jvm.internal.Intrinsics.e(r3)     // Catch:{ all -> 0x0037 }
            r10 = 8
            r11 = 0
            r9 = 0
            r7 = r3
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.Companion.r(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0037 }
            int r12 = r12 + r0
            goto L_0x0089
        L_0x00a5:
            lg.a$a r14 = lg.a.f27369a     // Catch:{ all -> 0x0037 }
            int r1 = r2.length     // Catch:{ all -> 0x0037 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0037 }
            r2.<init>()     // Catch:{ all -> 0x0037 }
            java.lang.String r3 = "SportWidgetPeriodicWorker: refreshed "
            r2.append(r3)     // Catch:{ all -> 0x0037 }
            r2.append(r1)     // Catch:{ all -> 0x0037 }
            java.lang.String r1 = " sport widget(s)"
            r2.append(r1)     // Catch:{ all -> 0x0037 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0037 }
            r14.c(r4, r1, r0)     // Catch:{ all -> 0x0037 }
            androidx.work.s$a r14 = androidx.work.s.a.c()     // Catch:{ all -> 0x0037 }
        L_0x00c5:
            java.lang.Object r14 = kotlin.Result.m1constructorimpl(r14)     // Catch:{ all -> 0x0037 }
            goto L_0x00d4
        L_0x00ca:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r14 = kotlin.ResultKt.a(r14)
            java.lang.Object r14 = kotlin.Result.m1constructorimpl(r14)
        L_0x00d4:
            java.lang.Throwable r3 = kotlin.Result.m4exceptionOrNullimpl(r14)
            if (r3 != 0) goto L_0x00db
            goto L_0x0104
        L_0x00db:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r14 = r3.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "SportWidgetPeriodicWorker error: "
            r1.append(r2)
            r1.append(r14)
            java.lang.String r2 = r1.toString()
            r5 = 8
            r6 = 0
            java.lang.String r1 = "SportWidget"
            r4 = 0
            lg.a.C0299a.k(r0, r1, r2, r3, r4, r5, r6)
            androidx.work.s$a r14 = androidx.work.s.a.a()
            java.lang.String r0 = "failure(...)"
            kotlin.jvm.internal.Intrinsics.g(r14, r0)
        L_0x0104:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.SportWidgetPeriodicWorker.n(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
