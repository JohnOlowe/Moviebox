package com.transsion.ad.monopoly.manager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.monopoly.manager.AdPlansAssetsManager$innerCopy$2", f = "AdPlansAssetsManager.kt", l = {31, 44}, m = "invokeSuspend")
/* compiled from: source */
final class AdPlansAssetsManager$innerCopy$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    AdPlansAssetsManager$innerCopy$2(Continuation<? super AdPlansAssetsManager$innerCopy$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPlansAssetsManager$innerCopy$2(continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0077 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008e A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0097 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009e A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r0 = r11.L$0
            com.transsion.ad.monopoly.model.MbAdPlansDto r0 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r0
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0016 }
            goto L_0x0068
        L_0x0016:
            r12 = move-exception
            goto L_0x00e7
        L_0x0019:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0021:
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0016 }
            goto L_0x0035
        L_0x0025:
            kotlin.ResultKt.b(r12)
            kotlin.Result$Companion r12 = kotlin.Result.Companion     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r12 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a     // Catch:{ all -> 0x0016 }
            r11.label = r3     // Catch:{ all -> 0x0016 }
            java.lang.Object r12 = r12.j(r11)     // Catch:{ all -> 0x0016 }
            if (r12 != r0) goto L_0x0035
            return r0
        L_0x0035:
            java.lang.Number r12 = (java.lang.Number) r12     // Catch:{ all -> 0x0016 }
            int r12 = r12.intValue()     // Catch:{ all -> 0x0016 }
            if (r12 > 0) goto L_0x00d3
            ti.f r12 = ti.f.f63656a     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = "local_non_ad_plan.json"
            java.lang.String r12 = r12.b(r1)     // Catch:{ all -> 0x0016 }
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x0016 }
            if (r1 != 0) goto L_0x00c5
            java.lang.Class<com.transsion.ad.monopoly.model.MbAdPlansDto> r1 = com.transsion.ad.monopoly.model.MbAdPlansDto.class
            java.lang.Object r12 = com.blankj.utilcode.util.o.d(r12, r1)     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.model.MbAdPlansDto r12 = (com.transsion.ad.monopoly.model.MbAdPlansDto) r12     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r1 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b     // Catch:{ all -> 0x0016 }
            kotlin.jvm.internal.Intrinsics.e(r12)     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.model.MbAdPlansDto r12 = r1.e(r12)     // Catch:{ all -> 0x0016 }
            r11.L$0 = r12     // Catch:{ all -> 0x0016 }
            r11.label = r2     // Catch:{ all -> 0x0016 }
            java.lang.Object r1 = r1.f(r12, r11)     // Catch:{ all -> 0x0016 }
            if (r1 != r0) goto L_0x0067
            return r0
        L_0x0067:
            r0 = r12
        L_0x0068:
            com.transsion.ad.strategy.f r12 = com.transsion.ad.strategy.f.f51590a     // Catch:{ all -> 0x0016 }
            com.tencent.mmkv.MMKV r12 = r12.c()     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = "non_ad_plan_version"
            com.transsion.ad.monopoly.model.MbAdPlansBean r2 = r0.getData()     // Catch:{ all -> 0x0016 }
            r3 = 0
            if (r2 == 0) goto L_0x007c
            java.lang.String r2 = r2.getVersion()     // Catch:{ all -> 0x0016 }
            goto L_0x007d
        L_0x007c:
            r2 = r3
        L_0x007d:
            r12.putString(r1, r2)     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r4 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b     // Catch:{ all -> 0x0016 }
            com.transsion.ad.monopoly.model.MbAdPlansBean r12 = r0.getData()     // Catch:{ all -> 0x0016 }
            if (r12 == 0) goto L_0x0097
            java.util.List r12 = r12.getAdPlans()     // Catch:{ all -> 0x0016 }
            if (r12 == 0) goto L_0x0097
            int r12 = r12.size()     // Catch:{ all -> 0x0016 }
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.d(r12)     // Catch:{ all -> 0x0016 }
            goto L_0x0098
        L_0x0097:
            r12 = r3
        L_0x0098:
            com.transsion.ad.monopoly.model.MbAdPlansBean r0 = r0.getData()     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x00a2
            java.util.List r3 = r0.getAdPlans()     // Catch:{ all -> 0x0016 }
        L_0x00a2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0016 }
            r0.<init>()     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = "innerCopy() --> success --> adPlans?.size -- "
            r0.append(r1)     // Catch:{ all -> 0x0016 }
            r0.append(r12)     // Catch:{ all -> 0x0016 }
            java.lang.String r12 = " --> adPlans = "
            r0.append(r12)     // Catch:{ all -> 0x0016 }
            r0.append(r3)     // Catch:{ all -> 0x0016 }
            java.lang.String r6 = r0.toString()     // Catch:{ all -> 0x0016 }
            r9 = 12
            r10 = 0
            r5 = 4
            r7 = 0
            r8 = 0
            oi.b.a.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0016 }
            goto L_0x00e0
        L_0x00c5:
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r0 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "innerCopy() --> assets数据 -- 保存数据库失败 -- fail fail fail -- readAssets = null"
            r5 = 12
            r6 = 0
            r1 = 6
            r3 = 0
            r4 = 0
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0016 }
            goto L_0x00e0
        L_0x00d3:
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r0 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "innerCopy() --> 本地存在非标广告计划，不需要从assets下载"
            r5 = 12
            r6 = 0
            r1 = 4
            r3 = 0
            r4 = 0
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0016 }
        L_0x00e0:
            kotlin.Unit r12 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0016 }
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)     // Catch:{ all -> 0x0016 }
            goto L_0x00f1
        L_0x00e7:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)
        L_0x00f1:
            java.lang.Throwable r12 = kotlin.Result.m4exceptionOrNullimpl(r12)
            if (r12 != 0) goto L_0x00f8
            goto L_0x0114
        L_0x00f8:
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r0 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "innerCopy() --> 保存本地数据异常 -- error error error --> it = "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r2 = r1.toString()
            r5 = 12
            r6 = 0
            r1 = 6
            r3 = 0
            r4 = 0
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
        L_0x0114:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansAssetsManager$innerCopy$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AdPlansAssetsManager$innerCopy$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
