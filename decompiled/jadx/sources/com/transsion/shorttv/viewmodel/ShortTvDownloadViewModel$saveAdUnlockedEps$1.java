package com.transsion.shorttv.viewmodel;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$saveAdUnlockedEps$1", f = "ShortTvDownloadViewModel.kt", l = {257}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDownloadViewModel$saveAdUnlockedEps$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<Integer> $eps;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDownloadViewModel$saveAdUnlockedEps$1(String str, Set<Integer> set, ShortTvDownloadViewModel shortTvDownloadViewModel, Continuation<? super ShortTvDownloadViewModel$saveAdUnlockedEps$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.$eps = set;
        this.this$0 = shortTvDownloadViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvDownloadViewModel$saveAdUnlockedEps$1 shortTvDownloadViewModel$saveAdUnlockedEps$1 = new ShortTvDownloadViewModel$saveAdUnlockedEps$1(this.$subjectId, this.$eps, this.this$0, continuation);
        shortTvDownloadViewModel$saveAdUnlockedEps$1.L$0 = obj;
        return shortTvDownloadViewModel$saveAdUnlockedEps$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0066  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x000f }
            goto L_0x004d
        L_0x000f:
            r15 = move-exception
            goto L_0x0056
        L_0x0011:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0019:
            kotlin.ResultKt.b(r15)
            java.lang.Object r15 = r14.L$0
            kotlinx.coroutines.n0 r15 = (kotlinx.coroutines.n0) r15
            java.lang.String r15 = r14.$subjectId
            java.util.Set<java.lang.Integer> r1 = r14.$eps
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r3 = r14.this$0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x000f }
            com.transsion.shorttv.db.e r4 = new com.transsion.shorttv.db.e     // Catch:{ all -> 0x000f }
            r5 = r1
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch:{ all -> 0x000f }
            java.lang.String r6 = ","
            r12 = 62
            r13 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.s0(r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x000f }
            r4.<init>(r15, r1)     // Catch:{ all -> 0x000f }
            com.transsion.shorttv.db.ShortTvAdUnlockDao r15 = r3.h()     // Catch:{ all -> 0x000f }
            if (r15 == 0) goto L_0x0050
            r14.label = r2     // Catch:{ all -> 0x000f }
            java.lang.Object r15 = r15.b(r4, r14)     // Catch:{ all -> 0x000f }
            if (r15 != r0) goto L_0x004d
            return r0
        L_0x004d:
            kotlin.Unit r15 = kotlin.Unit.f74408a     // Catch:{ all -> 0x000f }
            goto L_0x0051
        L_0x0050:
            r15 = 0
        L_0x0051:
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)     // Catch:{ all -> 0x000f }
            goto L_0x0060
        L_0x0056:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r15 = kotlin.ResultKt.a(r15)
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)
        L_0x0060:
            java.lang.Throwable r15 = kotlin.Result.m4exceptionOrNullimpl(r15)
            if (r15 == 0) goto L_0x0081
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "saveAdUnlockedEps error: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "ShortTvDownload"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
        L_0x0081:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$saveAdUnlockedEps$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDownloadViewModel$saveAdUnlockedEps$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
