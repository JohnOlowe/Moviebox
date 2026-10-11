package com.transsion.home.viewmodel.preload;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.preload.PreloadTrendingData$getAppTab$1", f = "PreloadTrendingData.kt", l = {242}, m = "invokeSuspend")
/* compiled from: source */
final class PreloadTrendingData$getAppTab$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PreloadTrendingData$getAppTab$1(PreloadTrendingData preloadTrendingData, Continuation<? super PreloadTrendingData$getAppTab$1> continuation) {
        super(2, continuation);
        this.this$0 = preloadTrendingData;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadTrendingData$getAppTab$1(this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01bc, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r0, r6) == false) goto L_0x01be;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 0
            java.lang.String r3 = " version="
            java.lang.String r4 = "PreloadTrending"
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x0025
            if (r1 != r5) goto L_0x001d
            java.lang.Object r0 = r12.L$0
            com.transsion.home.bean.AppTab r0 = (com.transsion.home.bean.AppTab) r0
            kotlin.ResultKt.b(r13)     // Catch:{ Exception -> 0x001a }
            goto L_0x00cc
        L_0x001a:
            r13 = move-exception
            goto L_0x01c2
        L_0x001d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0025:
            kotlin.ResultKt.b(r13)
            com.transsion.home.viewmodel.preload.PreloadTrendingData r13 = r12.this$0     // Catch:{ Exception -> 0x001a }
            com.transsion.home.bean.AppTab r13 = r13.B()     // Catch:{ Exception -> 0x001a }
            if (r13 == 0) goto L_0x0082
            com.transsion.home.viewmodel.preload.PreloadTrendingData r1 = r12.this$0     // Catch:{ Exception -> 0x001a }
            java.util.List r7 = r13.getHomeTabs()     // Catch:{ Exception -> 0x001a }
            java.util.List r7 = r1.y(r7)     // Catch:{ Exception -> 0x001a }
            r13.resetHomeTabs(r7)     // Catch:{ Exception -> 0x001a }
            java.util.List r7 = r1.x(r13)     // Catch:{ Exception -> 0x001a }
            r13.setBottomTabs(r7)     // Catch:{ Exception -> 0x001a }
            lg.a$a r7 = lg.a.f27369a     // Catch:{ Exception -> 0x001a }
            java.util.List r8 = r13.getBottomTabs()     // Catch:{ Exception -> 0x001a }
            if (r8 == 0) goto L_0x0055
            int r8 = r8.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)     // Catch:{ Exception -> 0x001a }
            goto L_0x0056
        L_0x0055:
            r8 = r6
        L_0x0056:
            java.lang.String r9 = r13.getVersion()     // Catch:{ Exception -> 0x001a }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001a }
            r10.<init>()     // Catch:{ Exception -> 0x001a }
            java.lang.String r11 = "get tab cache "
            r10.append(r11)     // Catch:{ Exception -> 0x001a }
            r10.append(r8)     // Catch:{ Exception -> 0x001a }
            r10.append(r3)     // Catch:{ Exception -> 0x001a }
            r10.append(r9)     // Catch:{ Exception -> 0x001a }
            java.lang.String r8 = r10.toString()     // Catch:{ Exception -> 0x001a }
            r7.c(r4, r8, r5)     // Catch:{ Exception -> 0x001a }
            r1.f1844k = r13     // Catch:{ Exception -> 0x001a }
            androidx.lifecycle.b0 r7 = r1.C()     // Catch:{ Exception -> 0x001a }
            r7.n(r13)     // Catch:{ Exception -> 0x001a }
            r1.O(r13)     // Catch:{ Exception -> 0x001a }
            goto L_0x0083
        L_0x0082:
            r13 = r6
        L_0x0083:
            com.transsion.baselib.report.launch.b r1 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ Exception -> 0x001a }
            com.tencent.mmkv.MMKV r1 = r1.b()     // Catch:{ Exception -> 0x001a }
            java.lang.String r7 = "key_or_content_mode_local"
            r8 = -1
            int r1 = r1.getInt(r7, r8)     // Catch:{ Exception -> 0x001a }
            if (r1 < 0) goto L_0x009c
            if (r1 != r5) goto L_0x0096
            r1 = r5
            goto L_0x0097
        L_0x0096:
            r1 = r2
        L_0x0097:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r1)     // Catch:{ Exception -> 0x001a }
            goto L_0x009d
        L_0x009c:
            r1 = r6
        L_0x009d:
            lg.a$a r7 = lg.a.f27369a     // Catch:{ Exception -> 0x001a }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001a }
            r8.<init>()     // Catch:{ Exception -> 0x001a }
            java.lang.String r9 = "homeTab getAppTab ,isUGCMode:"
            r8.append(r9)     // Catch:{ Exception -> 0x001a }
            r8.append(r1)     // Catch:{ Exception -> 0x001a }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x001a }
            r7.c(r4, r8, r5)     // Catch:{ Exception -> 0x001a }
            com.transsion.home.viewmodel.preload.PreloadTrendingData r7 = r12.this$0     // Catch:{ Exception -> 0x001a }
            ol.e r7 = r7.f1837d     // Catch:{ Exception -> 0x001a }
            vg.a$a r8 = vg.a.f27554a     // Catch:{ Exception -> 0x001a }
            java.lang.String r8 = r8.a()     // Catch:{ Exception -> 0x001a }
            r12.L$0 = r13     // Catch:{ Exception -> 0x001a }
            r12.label = r5     // Catch:{ Exception -> 0x001a }
            java.lang.Object r1 = r7.g(r1, r8, r12)     // Catch:{ Exception -> 0x001a }
            if (r1 != r0) goto L_0x00ca
            return r0
        L_0x00ca:
            r0 = r13
            r13 = r1
        L_0x00cc:
            com.transsion.home.viewmodel.preload.PreloadTrendingData r1 = r12.this$0     // Catch:{ Exception -> 0x001a }
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ Exception -> 0x001a }
            java.lang.Object r13 = r13.getData()     // Catch:{ Exception -> 0x001a }
            com.transsion.home.bean.AppTab r13 = (com.transsion.home.bean.AppTab) r13     // Catch:{ Exception -> 0x001a }
            if (r13 == 0) goto L_0x00dd
            java.util.List r7 = r13.getHomeTabs()     // Catch:{ Exception -> 0x001a }
            goto L_0x00de
        L_0x00dd:
            r7 = r6
        L_0x00de:
            java.util.List r7 = r1.y(r7)     // Catch:{ Exception -> 0x001a }
            if (r13 == 0) goto L_0x00e7
            r13.resetHomeTabs(r7)     // Catch:{ Exception -> 0x001a }
        L_0x00e7:
            if (r13 == 0) goto L_0x00f0
            java.util.List r7 = r1.x(r13)     // Catch:{ Exception -> 0x001a }
            r13.setBottomTabs(r7)     // Catch:{ Exception -> 0x001a }
        L_0x00f0:
            lg.a$a r7 = lg.a.f27369a     // Catch:{ Exception -> 0x001a }
            if (r13 == 0) goto L_0x0103
            java.util.List r8 = r13.getHomeTabs()     // Catch:{ Exception -> 0x001a }
            if (r8 == 0) goto L_0x0103
            int r8 = r8.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)     // Catch:{ Exception -> 0x001a }
            goto L_0x0104
        L_0x0103:
            r8 = r6
        L_0x0104:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001a }
            r9.<init>()     // Catch:{ Exception -> 0x001a }
            java.lang.String r10 = "homeTab size="
            r9.append(r10)     // Catch:{ Exception -> 0x001a }
            r9.append(r8)     // Catch:{ Exception -> 0x001a }
            java.lang.String r8 = r9.toString()     // Catch:{ Exception -> 0x001a }
            r7.c(r4, r8, r5)     // Catch:{ Exception -> 0x001a }
            if (r13 == 0) goto L_0x0129
            java.util.List r8 = r13.getBottomTabs()     // Catch:{ Exception -> 0x001a }
            if (r8 == 0) goto L_0x0129
            int r8 = r8.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)     // Catch:{ Exception -> 0x001a }
            goto L_0x012a
        L_0x0129:
            r8 = r6
        L_0x012a:
            if (r13 == 0) goto L_0x0131
            java.lang.String r9 = r13.getVersion()     // Catch:{ Exception -> 0x001a }
            goto L_0x0132
        L_0x0131:
            r9 = r6
        L_0x0132:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001a }
            r10.<init>()     // Catch:{ Exception -> 0x001a }
            java.lang.String r11 = "bottomTab size="
            r10.append(r11)     // Catch:{ Exception -> 0x001a }
            r10.append(r8)     // Catch:{ Exception -> 0x001a }
            r10.append(r3)     // Catch:{ Exception -> 0x001a }
            r10.append(r9)     // Catch:{ Exception -> 0x001a }
            java.lang.String r3 = r10.toString()     // Catch:{ Exception -> 0x001a }
            r7.c(r4, r3, r5)     // Catch:{ Exception -> 0x001a }
            androidx.lifecycle.b0 r3 = r1.D()     // Catch:{ Exception -> 0x001a }
            r3.n(r13)     // Catch:{ Exception -> 0x001a }
            r1.O(r13)     // Catch:{ Exception -> 0x001a }
            if (r0 == 0) goto L_0x015d
            java.lang.String r3 = r0.getVersion()     // Catch:{ Exception -> 0x001a }
            goto L_0x015e
        L_0x015d:
            r3 = r6
        L_0x015e:
            if (r13 == 0) goto L_0x0165
            java.lang.String r7 = r13.getVersion()     // Catch:{ Exception -> 0x001a }
            goto L_0x0166
        L_0x0165:
            r7 = r6
        L_0x0166:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r7)     // Catch:{ Exception -> 0x001a }
            if (r3 == 0) goto L_0x01be
            if (r0 == 0) goto L_0x017d
            java.util.List r3 = r0.getHomeTabs()     // Catch:{ Exception -> 0x001a }
            if (r3 == 0) goto L_0x017d
            int r3 = r3.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)     // Catch:{ Exception -> 0x001a }
            goto L_0x017e
        L_0x017d:
            r3 = r6
        L_0x017e:
            if (r13 == 0) goto L_0x018f
            java.util.List r7 = r13.getHomeTabs()     // Catch:{ Exception -> 0x001a }
            if (r7 == 0) goto L_0x018f
            int r7 = r7.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r7)     // Catch:{ Exception -> 0x001a }
            goto L_0x0190
        L_0x018f:
            r7 = r6
        L_0x0190:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r7)     // Catch:{ Exception -> 0x001a }
            if (r3 == 0) goto L_0x01be
            if (r0 == 0) goto L_0x01a7
            java.util.List r0 = r0.getBottomTabs()     // Catch:{ Exception -> 0x001a }
            if (r0 == 0) goto L_0x01a7
            int r0 = r0.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r0)     // Catch:{ Exception -> 0x001a }
            goto L_0x01a8
        L_0x01a7:
            r0 = r6
        L_0x01a8:
            if (r13 == 0) goto L_0x01b8
            java.util.List r3 = r13.getBottomTabs()     // Catch:{ Exception -> 0x001a }
            if (r3 == 0) goto L_0x01b8
            int r3 = r3.size()     // Catch:{ Exception -> 0x001a }
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r3)     // Catch:{ Exception -> 0x001a }
        L_0x01b8:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r6)     // Catch:{ Exception -> 0x001a }
            if (r0 != 0) goto L_0x01ed
        L_0x01be:
            r1.a0(r13)     // Catch:{ Exception -> 0x001a }
            goto L_0x01ed
        L_0x01c2:
            com.transsion.home.viewmodel.preload.PreloadTrendingData r0 = r12.this$0
            androidx.lifecycle.b0 r0 = r0.D()
            java.lang.Object r0 = r0.f()
            if (r0 != 0) goto L_0x01d3
            com.transsion.home.viewmodel.preload.PreloadTrendingData r0 = r12.this$0
            r0.f1836c = r2
        L_0x01d3:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r13 = r13.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getHomeTab error "
            r1.append(r2)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            r0.i(r4, r13, r5)
        L_0x01ed:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.preload.PreloadTrendingData$getAppTab$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PreloadTrendingData$getAppTab$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
