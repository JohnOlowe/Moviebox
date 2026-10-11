package com.transsion.shorttv.ad.common;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ad.common.STCommonVideoAdHelper$loadAd$1", f = "STCommonVideoAdHelper.kt", l = {114}, m = "invokeSuspend")
/* compiled from: source */
final class STCommonVideoAdHelper$loadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<Boolean, String, String, Unit> $loadCallback;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    STCommonVideoAdHelper$loadAd$1(STCommonVideoAdHelper sTCommonVideoAdHelper, Function3<? super Boolean, ? super String, ? super String, Unit> function3, Continuation<? super STCommonVideoAdHelper$loadAd$1> continuation) {
        super(2, continuation);
        this.this$0 = sTCommonVideoAdHelper;
        this.$loadCallback = function3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STCommonVideoAdHelper$loadAd$1(this.this$0, this.$loadCallback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x000f }
            goto L_0x0077
        L_0x000f:
            r8 = move-exception
            goto L_0x0080
        L_0x0011:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0019:
            kotlin.ResultKt.b(r8)
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper r8 = r7.this$0
            kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.String, java.lang.String, kotlin.Unit> r1 = r7.$loadCallback
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x000f }
            r3 = 3
            r8.p(r3)     // Catch:{ all -> 0x000f }
            ur.a r3 = ur.a.f77324a     // Catch:{ all -> 0x000f }
            java.lang.String r4 = r8.r()     // Catch:{ all -> 0x000f }
            java.lang.String r5 = "trigger load ad"
            java.lang.String r6 = r8.s()     // Catch:{ all -> 0x000f }
            r3.b(r4, r5, r6)     // Catch:{ all -> 0x000f }
            com.transsion.shorttv.ad.AdLoadState r3 = com.transsion.shorttv.ad.AdLoadState.LOADING     // Catch:{ all -> 0x000f }
            r8.f64914i = r3     // Catch:{ all -> 0x000f }
            r3 = 0
            r8.f64915j = r3     // Catch:{ all -> 0x000f }
            r8.f64910e = r1     // Catch:{ all -> 0x000f }
            com.transsion.ad.bidding.video.BiddingVideoManager r1 = new com.transsion.ad.bidding.video.BiddingVideoManager     // Catch:{ all -> 0x000f }
            r1.<init>()     // Catch:{ all -> 0x000f }
            r8.f64908c = r1     // Catch:{ all -> 0x000f }
            com.transsion.ad.bidding.video.BiddingVideoManager r1 = r8.f64908c     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0056
            java.lang.String r3 = r8.s()     // Catch:{ all -> 0x000f }
            r1.O0(r3)     // Catch:{ all -> 0x000f }
        L_0x0056:
            com.transsion.ad.bidding.video.BiddingVideoManager r1 = r8.f64908c     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0063
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1 r3 = r8.f64916k     // Catch:{ all -> 0x000f }
            r1.N0(r3)     // Catch:{ all -> 0x000f }
        L_0x0063:
            com.transsion.ad.bidding.video.BiddingVideoManager r1 = r8.f64908c     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x007a
            r7.label = r2     // Catch:{ all -> 0x000f }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4 = r7
            java.lang.Object r8 = com.transsion.ad.bidding.base.AbsAdBidding.w0(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x000f }
            if (r8 != r0) goto L_0x0077
            return r0
        L_0x0077:
            kotlin.Unit r8 = kotlin.Unit.f74408a     // Catch:{ all -> 0x000f }
            goto L_0x007b
        L_0x007a:
            r8 = 0
        L_0x007b:
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)     // Catch:{ all -> 0x000f }
            goto L_0x008a
        L_0x0080:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x008a:
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper r0 = r7.this$0
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x0097
            com.transsion.shorttv.ad.AdLoadState r8 = com.transsion.shorttv.ad.AdLoadState.IDLE
            r0.f64914i = r8
        L_0x0097:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ad.common.STCommonVideoAdHelper$loadAd$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((STCommonVideoAdHelper$loadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
