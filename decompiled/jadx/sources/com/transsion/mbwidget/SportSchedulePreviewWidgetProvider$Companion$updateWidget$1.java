package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1", f = "SportSchedulePreviewWidgetProvider.kt", l = {176, 178, 186, 197}, m = "invokeSuspend")
/* compiled from: source */
final class SportSchedulePreviewWidgetProvider$Companion$updateWidget$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $hDp;
    final /* synthetic */ boolean $reportExposure;
    final /* synthetic */ int $wDp;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(Context context, int i11, int i12, int i13, boolean z10, AppWidgetManager appWidgetManager, Continuation<? super SportSchedulePreviewWidgetProvider$Companion$updateWidget$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$wDp = i11;
        this.$hDp = i12;
        this.$appWidgetId = i13;
        this.$reportExposure = z10;
        this.$appWidgetManager = appWidgetManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(this.$context, this.$wDp, this.$hDp, this.$appWidgetId, this.$reportExposure, this.$appWidgetManager, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x008c A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c0 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r7 = r20
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r7.label
            java.lang.String r9 = "root"
            r10 = 4
            r11 = 3
            r1 = 2
            r2 = 1
            r12 = 0
            if (r0 == 0) goto L_0x0046
            if (r0 == r2) goto L_0x003c
            if (r0 == r1) goto L_0x0030
            if (r0 == r11) goto L_0x0026
            if (r0 != r10) goto L_0x001e
            kotlin.ResultKt.b(r21)
            goto L_0x0123
        L_0x001e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0026:
            kotlin.ResultKt.b(r21)     // Catch:{ Exception -> 0x002b }
            goto L_0x0123
        L_0x002b:
            r0 = move-exception
            r16 = r0
            goto L_0x00c1
        L_0x0030:
            java.lang.Object r0 = r7.L$1
            com.transsion.mbwidget.data.SportMatch r0 = (com.transsion.mbwidget.data.SportMatch) r0
            java.lang.Object r1 = r7.L$0
            android.widget.RemoteViews r1 = (android.widget.RemoteViews) r1
            kotlin.ResultKt.b(r21)     // Catch:{ Exception -> 0x002b }
            goto L_0x0088
        L_0x003c:
            java.lang.Object r0 = r7.L$0
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            kotlin.ResultKt.b(r21)     // Catch:{ Exception -> 0x002b }
            r2 = r21
            goto L_0x0063
        L_0x0046:
            kotlin.ResultKt.b(r21)
            android.widget.RemoteViews r0 = new android.widget.RemoteViews     // Catch:{ Exception -> 0x002b }
            android.content.Context r3 = r7.$context     // Catch:{ Exception -> 0x002b }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ Exception -> 0x002b }
            int r4 = com.transsion.mbwidget.R$layout.widget_sport     // Catch:{ Exception -> 0x002b }
            r0.<init>(r3, r4)     // Catch:{ Exception -> 0x002b }
            com.transsion.mbwidget.data.SportWidgetDataManager r3 = com.transsion.mbwidget.data.SportWidgetDataManager.f55203a     // Catch:{ Exception -> 0x002b }
            r7.L$0 = r0     // Catch:{ Exception -> 0x002b }
            r7.label = r2     // Catch:{ Exception -> 0x002b }
            java.lang.Object r2 = r3.k(r7)     // Catch:{ Exception -> 0x002b }
            if (r2 != r8) goto L_0x0063
            return r8
        L_0x0063:
            r13 = r2
            com.transsion.mbwidget.data.SportMatch r13 = (com.transsion.mbwidget.data.SportMatch) r13     // Catch:{ Exception -> 0x002b }
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion r2 = com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.f55191a     // Catch:{ Exception -> 0x002b }
            int r3 = r7.$wDp     // Catch:{ Exception -> 0x002b }
            int r4 = r7.$hDp     // Catch:{ Exception -> 0x002b }
            r2.e(r0, r3, r4)     // Catch:{ Exception -> 0x002b }
            android.content.Context r3 = r7.$context     // Catch:{ Exception -> 0x002b }
            int r4 = r7.$appWidgetId     // Catch:{ Exception -> 0x002b }
            r7.L$0 = r0     // Catch:{ Exception -> 0x002b }
            r7.L$1 = r13     // Catch:{ Exception -> 0x002b }
            r7.label = r1     // Catch:{ Exception -> 0x002b }
            r1 = r2
            r2 = r3
            r3 = r0
            r5 = r13
            r6 = r20
            java.lang.Object r1 = r1.f(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x002b }
            if (r1 != r8) goto L_0x0086
            return r8
        L_0x0086:
            r1 = r0
            r0 = r13
        L_0x0088:
            boolean r2 = r7.$reportExposure     // Catch:{ Exception -> 0x002b }
            if (r2 == 0) goto L_0x00a7
            com.transsion.mbwidget.utils.a r2 = com.transsion.mbwidget.utils.a.f55240a     // Catch:{ Exception -> 0x002b }
            if (r0 == 0) goto L_0x0093
            java.lang.String r3 = "match"
            goto L_0x0094
        L_0x0093:
            r3 = r9
        L_0x0094:
            if (r0 == 0) goto L_0x009b
            java.lang.String r4 = r0.getMatchId()     // Catch:{ Exception -> 0x002b }
            goto L_0x009c
        L_0x009b:
            r4 = r12
        L_0x009c:
            if (r0 == 0) goto L_0x00a3
            java.lang.String r0 = r0.getDeeplink()     // Catch:{ Exception -> 0x002b }
            goto L_0x00a4
        L_0x00a3:
            r0 = r12
        L_0x00a4:
            r2.g(r3, r4, r0)     // Catch:{ Exception -> 0x002b }
        L_0x00a7:
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()     // Catch:{ Exception -> 0x002b }
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$1 r2 = new com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$1     // Catch:{ Exception -> 0x002b }
            android.appwidget.AppWidgetManager r3 = r7.$appWidgetManager     // Catch:{ Exception -> 0x002b }
            int r4 = r7.$appWidgetId     // Catch:{ Exception -> 0x002b }
            r2.<init>(r3, r4, r1, r12)     // Catch:{ Exception -> 0x002b }
            r7.L$0 = r12     // Catch:{ Exception -> 0x002b }
            r7.L$1 = r12     // Catch:{ Exception -> 0x002b }
            r7.label = r11     // Catch:{ Exception -> 0x002b }
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r2, r7)     // Catch:{ Exception -> 0x002b }
            if (r0 != r8) goto L_0x0123
            return r8
        L_0x00c1:
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r0 = r16.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "updateWidget error: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r15 = r1.toString()
            r18 = 8
            r19 = 0
            java.lang.String r14 = "SportWidget_"
            r17 = 0
            lg.a.C0299a.k(r13, r14, r15, r16, r17, r18, r19)
            android.widget.RemoteViews r0 = new android.widget.RemoteViews
            android.content.Context r1 = r7.$context
            java.lang.String r1 = r1.getPackageName()
            int r2 = com.transsion.mbwidget.R$layout.widget_sport
            r0.<init>(r1, r2)
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion r1 = com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.f55191a
            int r2 = r7.$wDp
            int r3 = r7.$hDp
            r1.e(r0, r2, r3)
            android.content.Context r2 = r7.$context
            int r3 = r7.$appWidgetId
            r1.p(r2, r0, r3)
            boolean r1 = r7.$reportExposure
            if (r1 == 0) goto L_0x0109
            com.transsion.mbwidget.utils.a r1 = com.transsion.mbwidget.utils.a.f55240a
            r1.g(r9, r12, r12)
        L_0x0109:
            kotlinx.coroutines.a2 r1 = kotlinx.coroutines.y0.c()
            com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2 r2 = new com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2
            android.appwidget.AppWidgetManager r3 = r7.$appWidgetManager
            int r4 = r7.$appWidgetId
            r2.<init>(r3, r4, r0, r12)
            r7.L$0 = r12
            r7.L$1 = r12
            r7.label = r10
            java.lang.Object r0 = kotlinx.coroutines.i.g(r1, r2, r7)
            if (r0 != r8) goto L_0x0123
            return r8
        L_0x0123:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SportSchedulePreviewWidgetProvider$Companion$updateWidget$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
