package com.transsion.ad.strategy;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2", f = "NationalInformationManager.kt", l = {57, 67}, m = "invokeSuspend")
/* compiled from: source */
final class NationalInformationManager$initLocalMcc$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NationalInformationManager$initLocalMcc$2(Context context, Continuation<? super NationalInformationManager$initLocalMcc$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NationalInformationManager$initLocalMcc$2(this.$context, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0013 }
            goto L_0x0099
        L_0x0013:
            r10 = move-exception
            goto L_0x00c0
        L_0x0016:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001e:
            java.lang.Object r1 = r9.L$0
            android.content.Context r1 = (android.content.Context) r1
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0013 }
            goto L_0x0042
        L_0x0026:
            kotlin.ResultKt.b(r10)
            android.content.Context r1 = r9.$context
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch:{ all -> 0x0013 }
            com.transsion.ad.db.MbAdDatabase$n r10 = com.transsion.ad.db.MbAdDatabase.f51428p     // Catch:{ all -> 0x0013 }
            com.transsion.ad.db.MbAdDatabase r10 = r10.b(r1)     // Catch:{ all -> 0x0013 }
            ki.a r10 = r10.y0()     // Catch:{ all -> 0x0013 }
            r9.L$0 = r1     // Catch:{ all -> 0x0013 }
            r9.label = r3     // Catch:{ all -> 0x0013 }
            java.lang.Object r10 = r10.d(r9)     // Catch:{ all -> 0x0013 }
            if (r10 != r0) goto L_0x0042
            return r0
        L_0x0042:
            com.transsion.ad.db.mcc.LocalMcc r10 = (com.transsion.ad.db.mcc.LocalMcc) r10     // Catch:{ all -> 0x0013 }
            if (r10 == 0) goto L_0x0069
            oi.a r3 = oi.a.f62864a     // Catch:{ all -> 0x0013 }
            com.transsion.ad.strategy.NationalInformationManager r10 = com.transsion.ad.strategy.NationalInformationManager.f51582a     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = r10.d()     // Catch:{ all -> 0x0013 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0013 }
            r0.<init>()     // Catch:{ all -> 0x0013 }
            r0.append(r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = " --> initLocalMcc() --> 数据库已存在 --> success"
            r0.append(r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = r0.toString()     // Catch:{ all -> 0x0013 }
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            oi.a.c(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0013 }
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0013 }
            return r10
        L_0x0069:
            ti.f r10 = ti.f.f63656a     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = "local_mcc.json"
            java.lang.String r10 = r10.b(r3)     // Catch:{ all -> 0x0013 }
            com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2$1$listType$1 r3 = new com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2$1$listType$1     // Catch:{ all -> 0x0013 }
            r3.<init>()     // Catch:{ all -> 0x0013 }
            java.lang.reflect.Type r3 = r3.getType()     // Catch:{ all -> 0x0013 }
            java.lang.Object r10 = com.blankj.utilcode.util.o.e(r10, r3)     // Catch:{ all -> 0x0013 }
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0013 }
            com.transsion.ad.db.MbAdDatabase$n r3 = com.transsion.ad.db.MbAdDatabase.f51428p     // Catch:{ all -> 0x0013 }
            com.transsion.ad.db.MbAdDatabase r1 = r3.b(r1)     // Catch:{ all -> 0x0013 }
            ki.a r1 = r1.y0()     // Catch:{ all -> 0x0013 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0013 }
            r3 = 0
            r9.L$0 = r3     // Catch:{ all -> 0x0013 }
            r9.label = r2     // Catch:{ all -> 0x0013 }
            java.lang.Object r10 = r1.a(r10, r9)     // Catch:{ all -> 0x0013 }
            if (r10 != r0) goto L_0x0099
            return r0
        L_0x0099:
            oi.a r1 = oi.a.f62864a     // Catch:{ all -> 0x0013 }
            com.transsion.ad.strategy.NationalInformationManager r10 = com.transsion.ad.strategy.NationalInformationManager.f51582a     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = r10.d()     // Catch:{ all -> 0x0013 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0013 }
            r0.<init>()     // Catch:{ all -> 0x0013 }
            r0.append(r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = " --> initLocalMcc() --> assets数据 -- 保存数据库成功 -- success"
            r0.append(r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r2 = r0.toString()     // Catch:{ all -> 0x0013 }
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            oi.a.c(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0013 }
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0013 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0013 }
            goto L_0x00ca
        L_0x00c0:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x00ca:
            java.lang.Throwable r10 = kotlin.Result.m4exceptionOrNullimpl(r10)
            if (r10 != 0) goto L_0x00d1
            goto L_0x00f4
        L_0x00d1:
            oi.a r0 = oi.a.f62864a
            com.transsion.ad.strategy.NationalInformationManager r1 = com.transsion.ad.strategy.NationalInformationManager.f51582a
            java.lang.String r1 = r1.d()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> initLocalMcc() --> assets数据 -- 保存数据库失败 -- error -- it = "
            r2.append(r1)
            r2.append(r10)
            java.lang.String r1 = r2.toString()
            r4 = 4
            r5 = 0
            r2 = 6
            r3 = 0
            oi.a.c(r0, r1, r2, r3, r4, r5)
        L_0x00f4:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((NationalInformationManager$initLocalMcc$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
