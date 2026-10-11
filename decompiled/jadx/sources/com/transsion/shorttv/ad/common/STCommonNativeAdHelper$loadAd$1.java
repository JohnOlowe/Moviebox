package com.transsion.shorttv.ad.common;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ad.common.STCommonNativeAdHelper$loadAd$1", f = "STCommonNativeAdHelper.kt", l = {134}, m = "invokeSuspend")
/* compiled from: source */
final class STCommonNativeAdHelper$loadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    STCommonNativeAdHelper$loadAd$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1<? super Boolean, Unit> function1, Continuation<? super STCommonNativeAdHelper$loadAd$1> continuation) {
        super(2, continuation);
        this.this$0 = sTCommonNativeAdHelper;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STCommonNativeAdHelper$loadAd$1(this.this$0, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0010 }
            goto L_0x0091
        L_0x0010:
            r8 = move-exception
            goto L_0x0098
        L_0x0013:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001b:
            kotlin.ResultKt.b(r8)
            com.transsion.shorttv.ad.common.STCommonNativeAdHelper r8 = r7.this$0
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r7.$callback
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x0010 }
            r3 = 3
            r8.m(r3)     // Catch:{ all -> 0x0010 }
            ur.a r3 = ur.a.f77324a     // Catch:{ all -> 0x0010 }
            java.lang.String r4 = r8.o()     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = "trigger load ad"
            java.lang.String r6 = r8.p()     // Catch:{ all -> 0x0010 }
            r3.b(r4, r5, r6)     // Catch:{ all -> 0x0010 }
            com.transsion.shorttv.ad.AdLoadState r3 = com.transsion.shorttv.ad.AdLoadState.LOADING     // Catch:{ all -> 0x0010 }
            r8.f64903i = r3     // Catch:{ all -> 0x0010 }
            r8.f64899e = r1     // Catch:{ all -> 0x0010 }
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = new com.transsion.ad.bidding.nativead.BiddingNativeManager     // Catch:{ all -> 0x0010 }
            r1.<init>()     // Catch:{ all -> 0x0010 }
            r8.f64897c = r1     // Catch:{ all -> 0x0010 }
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = r8.f64897c     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0054
            java.lang.String r3 = r8.p()     // Catch:{ all -> 0x0010 }
            r1.O0(r3)     // Catch:{ all -> 0x0010 }
        L_0x0054:
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = r8.f64897c     // Catch:{ all -> 0x0010 }
            r3 = 0
            if (r1 == 0) goto L_0x005e
            r1.M0(r3)     // Catch:{ all -> 0x0010 }
        L_0x005e:
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = r8.f64897c     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0070
            android.content.Context r4 = com.cloud.sdk.commonutil.util.e.a()     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ all -> 0x0010 }
            r1.L0(r4)     // Catch:{ all -> 0x0010 }
        L_0x0070:
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = r8.f64897c     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x007d
            com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1 r4 = r8.f64904j     // Catch:{ all -> 0x0010 }
            r1.N0(r4)     // Catch:{ all -> 0x0010 }
        L_0x007d:
            com.transsion.ad.bidding.nativead.BiddingNativeManager r1 = r8.f64897c     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0093
            r7.label = r2     // Catch:{ all -> 0x0010 }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4 = r7
            java.lang.Object r8 = com.transsion.ad.bidding.base.AbsAdBidding.w0(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0010 }
            if (r8 != r0) goto L_0x0091
            return r0
        L_0x0091:
            kotlin.Unit r3 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0010 }
        L_0x0093:
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x0010 }
            goto L_0x00a2
        L_0x0098:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x00a2:
            com.transsion.shorttv.ad.common.STCommonNativeAdHelper r0 = r7.this$0
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00af
            com.transsion.shorttv.ad.AdLoadState r8 = com.transsion.shorttv.ad.AdLoadState.IDLE
            r0.f64903i = r8
        L_0x00af:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ad.common.STCommonNativeAdHelper$loadAd$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((STCommonNativeAdHelper$loadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
