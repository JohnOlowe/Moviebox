package com.transsion.push.feature.toolbar;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1", f = "ToolbarNotificationUtils.kt", l = {109}, m = "invokeSuspend")
/* compiled from: source */
final class ToolbarNotificationUtils$checkNotice$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    ToolbarNotificationUtils$checkNotice$1(Continuation<? super ToolbarNotificationUtils$checkNotice$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ToolbarNotificationUtils$checkNotice$1 toolbarNotificationUtils$checkNotice$1 = new ToolbarNotificationUtils$checkNotice$1(continuation);
        toolbarNotificationUtils$checkNotice$1.L$0 = obj;
        return toolbarNotificationUtils$checkNotice$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051 A[SYNTHETIC, Splitter:B:21:0x0051] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0056 A[Catch:{ all -> 0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0065 A[Catch:{ all -> 0x000f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x000f }
            goto L_0x0077
        L_0x000f:
            r10 = move-exception
            goto L_0x007d
        L_0x0011:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0019:
            kotlin.ResultKt.b(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.n0 r10 = (kotlinx.coroutines.n0) r10
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch:{ all -> 0x000f }
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x000f }
            java.lang.String r4 = "ToolbarNo"
            java.lang.String r5 = "checkNotice-----"
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.v(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x000f }
            r10 = 0
            sm.f$a r1 = sm.f.f2508c     // Catch:{ Exception -> 0x004e }
            sm.f r1 = r1.a()     // Catch:{ Exception -> 0x004e }
            java.lang.String r3 = "sa_toolbar_notice"
            r4 = 0
            r5 = 2
            com.transsion.mb.config.manager.ConfigBean r1 = sm.f.d(r1, r3, r4, r5, r10)     // Catch:{ Exception -> 0x004e }
            if (r1 == 0) goto L_0x004e
            java.lang.String r1 = r1.getValue()     // Catch:{ Exception -> 0x004e }
            if (r1 == 0) goto L_0x004e
            java.lang.Class<com.transsion.push.feature.toolbar.ToolbarNoticeConfig> r3 = com.transsion.push.feature.toolbar.ToolbarNoticeConfig.class
            java.lang.Object r1 = com.blankj.utilcode.util.o.d(r1, r3)     // Catch:{ Exception -> 0x004e }
            com.transsion.push.feature.toolbar.ToolbarNoticeConfig r1 = (com.transsion.push.feature.toolbar.ToolbarNoticeConfig) r1     // Catch:{ Exception -> 0x004e }
            goto L_0x004f
        L_0x004e:
            r1 = r10
        L_0x004f:
            if (r1 == 0) goto L_0x0056
            int r3 = r1.getDays()     // Catch:{ all -> 0x000f }
            goto L_0x0057
        L_0x0056:
            r3 = 3
        L_0x0057:
            com.transsion.push.feature.toolbar.ToolbarNotificationUtils.f59714e = r1     // Catch:{ all -> 0x000f }
            com.transsion.push.feature.toolbar.ToolbarNotificationUtils r4 = com.transsion.push.feature.toolbar.ToolbarNotificationUtils.f59710a     // Catch:{ all -> 0x000f }
            r4.w(r1)     // Catch:{ all -> 0x000f }
            boolean r1 = r4.s(r3)     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0077
            kotlinx.coroutines.a2 r1 = kotlinx.coroutines.y0.c()     // Catch:{ all -> 0x000f }
            com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1$1$1 r3 = new com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1$1$1     // Catch:{ all -> 0x000f }
            r3.<init>(r10)     // Catch:{ all -> 0x000f }
            r9.label = r2     // Catch:{ all -> 0x000f }
            java.lang.Object r10 = kotlinx.coroutines.i.g(r1, r3, r9)     // Catch:{ all -> 0x000f }
            if (r10 != r0) goto L_0x0077
            return r0
        L_0x0077:
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x000f }
            kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x000f }
            goto L_0x0086
        L_0x007d:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            kotlin.Result.m1constructorimpl(r10)
        L_0x0086:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ToolbarNotificationUtils$checkNotice$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
