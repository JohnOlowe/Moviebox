package com.transsion.startup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.startup.StartupManager$coldBootStage$2", f = "StartupManager.kt", l = {310, 311, 315, 325, 328, 329}, m = "invokeSuspend")
/* compiled from: source */
final class StartupManager$coldBootStage$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ StartupManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StartupManager$coldBootStage$2(StartupManager startupManager, Continuation<? super StartupManager$coldBootStage$2> continuation) {
        super(2, continuation);
        this.this$0 = startupManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StartupManager$coldBootStage$2(this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0102, code lost:
        r13.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x010b, code lost:
        if (kotlinx.coroutines.u0.a(5000, r13) != r0) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x010d, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x010e, code lost:
        com.transsion.push.utils.k.f59792a.q();
        r14 = com.transsion.startup.work.a.f66739a;
        r1 = r13.this$0.f2061c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x011b, code lost:
        if (r1 != null) goto L_0x0121;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x011d, code lost:
        kotlin.jvm.internal.Intrinsics.z("app");
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0121, code lost:
        r14.a(r1);
        r13.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x012d, code lost:
        if (kotlinx.coroutines.u0.a(10000, r13) != r0) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x012f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0130, code lost:
        com.transsion.subtitle.h.f2110a.b().init();
        r14 = com.transsnet.downloader.manager.p.f71502a;
        r1 = r13.this$0.f2061c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0141, code lost:
        if (r1 != null) goto L_0x0147;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0143, code lost:
        kotlin.jvm.internal.Intrinsics.z("app");
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0147, code lost:
        r14.a(r1);
        om.e.f62878a.d();
        com.transsion.usercenter.setting.labelsfeedback.UploadInit.f69527a.g();
        r14 = r13.this$0;
        r13.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x015d, code lost:
        if (r14.o0(r13) != r0) goto L_0x0160;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x015f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0160, code lost:
        r14 = r13.this$0;
        r1 = Integer.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0165, code lost:
        if (r3 >= r1) goto L_0x01a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0167, code lost:
        r13.L$0 = r14;
        r13.I$0 = r1;
        r13.I$1 = r3;
        r13.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0177, code lost:
        if (kotlinx.coroutines.u0.a(240000, r13) != r0) goto L_0x017a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0179, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x017a, code lost:
        r6 = r14;
        r12 = r3;
        r3 = r1;
        r1 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x017e, code lost:
        r14 = com.transsnet.downloader.manager.p.f71502a;
        r7 = r6.f2061c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0184, code lost:
        if (r7 != null) goto L_0x018a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0186, code lost:
        kotlin.jvm.internal.Intrinsics.z("app");
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x018a, code lost:
        r14 = r14.a(r7);
        r13.L$0 = r6;
        r13.I$0 = r3;
        r13.I$1 = r1;
        r13.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x019b, code lost:
        if (r14.C(r13) != r0) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x019d, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x019e, code lost:
        r12 = r3;
        r3 = r1 + 1;
        r1 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01a5, code lost:
        return kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        r14 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r13.label
            r2 = 1
            r3 = 0
            java.lang.String r4 = "app"
            r5 = 0
            switch(r1) {
                case 0: goto L_0x0045;
                case 1: goto L_0x0040;
                case 2: goto L_0x003b;
                case 3: goto L_0x0036;
                case 4: goto L_0x0031;
                case 5: goto L_0x0024;
                case 6: goto L_0x0016;
                default: goto L_0x000e;
            }
        L_0x000e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0016:
            int r1 = r13.I$1
            int r3 = r13.I$0
            java.lang.Object r6 = r13.L$0
            com.transsion.startup.StartupManager r6 = (com.transsion.startup.StartupManager) r6
            kotlin.ResultKt.b(r14)
        L_0x0021:
            r14 = r6
            goto L_0x019e
        L_0x0024:
            int r1 = r13.I$1
            int r3 = r13.I$0
            java.lang.Object r6 = r13.L$0
            com.transsion.startup.StartupManager r6 = (com.transsion.startup.StartupManager) r6
            kotlin.ResultKt.b(r14)
            goto L_0x017e
        L_0x0031:
            kotlin.ResultKt.b(r14)
            goto L_0x0160
        L_0x0036:
            kotlin.ResultKt.b(r14)
            goto L_0x0130
        L_0x003b:
            kotlin.ResultKt.b(r14)
            goto L_0x010e
        L_0x0040:
            kotlin.ResultKt.b(r14)
            goto L_0x0102
        L_0x0045:
            kotlin.ResultKt.b(r14)
            com.transsion.startup.StartupManager r14 = r13.this$0
            r14.f0()
            com.transsion.startup.StartupManager r14 = r13.this$0
            r14.I()
            ih.b r14 = ih.b.f2362a
            com.transsion.startup.StartupManager r1 = r13.this$0
            android.app.Application r1 = r1.f2061c
            if (r1 != 0) goto L_0x0060
            kotlin.jvm.internal.Intrinsics.z(r4)
            r1 = r5
        L_0x0060:
            r14.b(r1)
            com.transsion.startup.StartupManager r14 = r13.this$0
            r14.P()
            com.transsion.payment.lib.f$a r14 = com.transsion.payment.lib.f.f56683b
            com.transsion.payment.lib.f r14 = r14.a()
            r14.g()
            java.lang.Class<com.transsion.memberapi.IMemberApi> r14 = com.transsion.memberapi.IMemberApi.class
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r14 = com.therouter.TheRouter.d(r14, r1)
            com.transsion.memberapi.IMemberApi r14 = (com.transsion.memberapi.IMemberApi) r14
            if (r14 == 0) goto L_0x0080
            com.transsion.memberapi.IMemberApi.a.a(r14, r5, r2, r5)
        L_0x0080:
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r14 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r14 = com.therouter.TheRouter.d(r14, r1)
            com.transsion.memberapi.IPremiumApi r14 = (com.transsion.memberapi.IPremiumApi) r14
            if (r14 == 0) goto L_0x008f
            r14.g(r5)
        L_0x008f:
            lg.a$a r14 = lg.a.f27369a
            r10 = 4
            r11 = 0
            java.lang.String r7 = "StartupManager"
            java.lang.String r8 = "stage 2 end"
            r9 = 0
            r6 = r14
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.W()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.h0()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.K()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.X()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.g0()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.a0()
            com.transsion.startup.StartupManager r1 = r13.this$0
            r1.T()
            com.transsion.spwaitkiller.SpWaitKiller$Companion r1 = com.transsion.spwaitkiller.SpWaitKiller.Companion
            com.transsion.startup.StartupManager r6 = r13.this$0
            android.app.Application r6 = r6.f2061c
            if (r6 != 0) goto L_0x00cd
            kotlin.jvm.internal.Intrinsics.z(r4)
            r6 = r5
        L_0x00cd:
            com.transsion.spwaitkiller.SpWaitKiller$Builder r1 = r1.builder(r6)
            com.transsion.spwaitkiller.SpWaitKiller r1 = r1.build()
            r1.work()
            com.transsion.spwaitkiller.gchacker.GCHacker r1 = com.transsion.spwaitkiller.gchacker.GCHacker.INSTANCE
            r1.hookGCTimeout()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "StartupManager"
            java.lang.String r8 = "stage 3 end"
            r9 = 0
            r6 = r14
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            com.transsion.startup.StartupManager r14 = r13.this$0
            r14.Q(r2)
            java.lang.Class<com.transsion.wrapperadapi.IWrapperAdApi> r14 = com.transsion.wrapperadapi.IWrapperAdApi.class
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r14 = com.therouter.TheRouter.d(r14, r1)
            com.transsion.wrapperadapi.IWrapperAdApi r14 = (com.transsion.wrapperadapi.IWrapperAdApi) r14
            if (r14 == 0) goto L_0x0102
            r13.label = r2
            java.lang.Object r14 = r14.a(r13)
            if (r14 != r0) goto L_0x0102
            return r0
        L_0x0102:
            r14 = 2
            r13.label = r14
            r6 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r14 = kotlinx.coroutines.u0.a(r6, r13)
            if (r14 != r0) goto L_0x010e
            return r0
        L_0x010e:
            com.transsion.push.utils.k r14 = com.transsion.push.utils.k.f59792a
            r14.q()
            com.transsion.startup.work.a r14 = com.transsion.startup.work.a.f66739a
            com.transsion.startup.StartupManager r1 = r13.this$0
            android.app.Application r1 = r1.f2061c
            if (r1 != 0) goto L_0x0121
            kotlin.jvm.internal.Intrinsics.z(r4)
            r1 = r5
        L_0x0121:
            r14.a(r1)
            r14 = 3
            r13.label = r14
            r6 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r14 = kotlinx.coroutines.u0.a(r6, r13)
            if (r14 != r0) goto L_0x0130
            return r0
        L_0x0130:
            com.transsion.subtitle.h$a r14 = com.transsion.subtitle.h.f2110a
            com.transsion.subtitle.h r14 = r14.b()
            r14.init()
            com.transsnet.downloader.manager.p$a r14 = com.transsnet.downloader.manager.p.f71502a
            com.transsion.startup.StartupManager r1 = r13.this$0
            android.app.Application r1 = r1.f2061c
            if (r1 != 0) goto L_0x0147
            kotlin.jvm.internal.Intrinsics.z(r4)
            r1 = r5
        L_0x0147:
            r14.a(r1)
            om.e r14 = om.e.f62878a
            r14.d()
            com.transsion.usercenter.setting.labelsfeedback.UploadInit r14 = com.transsion.usercenter.setting.labelsfeedback.UploadInit.f69527a
            r14.g()
            com.transsion.startup.StartupManager r14 = r13.this$0
            r1 = 4
            r13.label = r1
            java.lang.Object r14 = r14.o0(r13)
            if (r14 != r0) goto L_0x0160
            return r0
        L_0x0160:
            com.transsion.startup.StartupManager r14 = r13.this$0
            r1 = 2147483647(0x7fffffff, float:NaN)
        L_0x0165:
            if (r3 >= r1) goto L_0x01a3
            r13.L$0 = r14
            r13.I$0 = r1
            r13.I$1 = r3
            r6 = 5
            r13.label = r6
            r6 = 240000(0x3a980, double:1.18576E-318)
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r6, r13)
            if (r6 != r0) goto L_0x017a
            return r0
        L_0x017a:
            r6 = r14
            r12 = r3
            r3 = r1
            r1 = r12
        L_0x017e:
            com.transsnet.downloader.manager.p$a r14 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r7 = r6.f2061c
            if (r7 != 0) goto L_0x018a
            kotlin.jvm.internal.Intrinsics.z(r4)
            r7 = r5
        L_0x018a:
            com.transsnet.downloader.manager.g r14 = r14.a(r7)
            r13.L$0 = r6
            r13.I$0 = r3
            r13.I$1 = r1
            r7 = 6
            r13.label = r7
            java.lang.Object r14 = r14.C(r13)
            if (r14 != r0) goto L_0x0021
            return r0
        L_0x019e:
            int r1 = r1 + r2
            r12 = r3
            r3 = r1
            r1 = r12
            goto L_0x0165
        L_0x01a3:
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.startup.StartupManager$coldBootStage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((StartupManager$coldBootStage$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
