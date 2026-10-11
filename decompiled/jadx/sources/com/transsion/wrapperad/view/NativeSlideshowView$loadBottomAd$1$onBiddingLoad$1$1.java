package com.transsion.wrapperad.view;

import android.content.Context;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import cy.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1", f = "NativeSlideshowView.kt", l = {243}, m = "invokeSuspend")
/* compiled from: source */
final class NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ NativeSlideshowView this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1", f = "NativeSlideshowView.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(context, nativeSlideshowView, biddingIntermediateMaterialBean, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                b bVar = b.f72870a;
                Context context = context;
                BiddingNativeManager access$getBottomNative$p = nativeSlideshowView.f70381e;
                if (access$getBottomNative$p != null) {
                    str = access$getBottomNative$p.getSceneId();
                } else {
                    str = null;
                }
                r a11 = bVar.a(context, str);
                NativeWrapperAdView access$getVBottom$p = nativeSlideshowView.f70385i;
                if (access$getVBottom$p != null) {
                    access$getVBottom$p.bindNativeView(nativeSlideshowView.f70381e, a11, biddingIntermediateMaterialBean);
                }
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1(Context context, NativeSlideshowView nativeSlideshowView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation<? super NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.this$0 = nativeSlideshowView;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1(this.$ctx, this.this$0, this.$maxEcpmObject, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a2 c11 = y0.c();
            final Context context = this.$ctx;
            final NativeSlideshowView nativeSlideshowView = this.this$0;
            final BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (i.g(c11, r12, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
