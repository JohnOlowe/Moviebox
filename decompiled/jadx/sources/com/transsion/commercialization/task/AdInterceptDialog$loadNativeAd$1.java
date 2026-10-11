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
@DebugMetadata(c = "com.transsion.commercialization.task.AdInterceptDialog$loadNativeAd$1", f = "AdInterceptDialog.kt", l = {269}, m = "invokeSuspend")
/* compiled from: source */
final class AdInterceptDialog$loadNativeAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdInterceptDialog this$0;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AdInterceptDialog f53036d;

        a(AdInterceptDialog adInterceptDialog) {
            this.f53036d = adInterceptDialog;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f53036d.R0();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f53036d.f53027f = biddingIntermediateMaterialBean;
            this.f53036d.R0();
            this.f53036d.y0();
        }

        public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.l(biddingIntermediateMaterialBean);
            this.f53036d.E0();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AdInterceptDialog$loadNativeAd$1(AdInterceptDialog adInterceptDialog, Continuation<? super AdInterceptDialog$loadNativeAd$1> continuation) {
        super(2, continuation);
        this.this$0 = adInterceptDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdInterceptDialog$loadNativeAd$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f53025d = new BiddingNativeManager();
            BiddingNativeManager t02 = this.this$0.f53025d;
            if (t02 != null) {
                t02.O0("DownloadInterceptDialogNativeScene");
            }
            BiddingNativeManager t03 = this.this$0.f53025d;
            if (t03 != null) {
                t03.M0(d.f51589a.a(this.this$0.f53024c));
            }
            BiddingNativeManager t04 = this.this$0.f53025d;
            if (t04 != null) {
                t04.N0(new a(this.this$0));
            }
            BiddingNativeManager t05 = this.this$0.f53025d;
            if (t05 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(t05, 0, false, this, 3, (Object) null) == f11) {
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
        return ((AdInterceptDialog$loadNativeAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
