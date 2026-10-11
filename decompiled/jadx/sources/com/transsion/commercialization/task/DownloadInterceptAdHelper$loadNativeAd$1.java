package com.transsion.commercialization.task;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.commercialization.task.DownloadInterceptAdHelper$loadNativeAd$1", f = "DownloadInterceptAdHelper.kt", l = {71}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadInterceptAdHelper$loadNativeAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadInterceptAdHelper this$0;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadInterceptAdHelper f53044d;

        a(DownloadInterceptAdHelper downloadInterceptAdHelper) {
            this.f53044d = downloadInterceptAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f53044d.m();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f53044d.o(biddingIntermediateMaterialBean);
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            AdInterceptDialog c11 = this.f53044d.f53043g;
            if (c11 != null) {
                c11.E0();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadInterceptAdHelper$loadNativeAd$1(DownloadInterceptAdHelper downloadInterceptAdHelper, Continuation<? super DownloadInterceptAdHelper$loadNativeAd$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadInterceptAdHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadInterceptAdHelper$loadNativeAd$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f53041e = new BiddingNativeManager();
            BiddingNativeManager e11 = this.this$0.f53041e;
            if (e11 != null) {
                e11.O0("DownloadInterceptDialogNativeScene");
            }
            BiddingNativeManager e12 = this.this$0.f53041e;
            if (e12 != null) {
                e12.M0(d.f51589a.a(this.this$0.f53039c));
            }
            BiddingNativeManager e13 = this.this$0.f53041e;
            if (e13 != null) {
                e13.N0(new a(this.this$0));
            }
            BiddingNativeManager e14 = this.this$0.f53041e;
            if (e14 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(e14, 0, false, this, 3, (Object) null) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadInterceptAdHelper$loadNativeAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
