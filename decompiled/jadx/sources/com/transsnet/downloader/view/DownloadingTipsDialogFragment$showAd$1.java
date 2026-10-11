package com.transsnet.downloader.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.baselib.db.download.DownloadBean;
import di.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.view.DownloadingTipsDialogFragment$showAd$1", f = "DownloadingTipsDialogFragment.kt", l = {237}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadingTipsDialogFragment$showAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadingTipsDialogFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadingTipsDialogFragment$showAd$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment, Continuation<? super DownloadingTipsDialogFragment$showAd$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadingTipsDialogFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadingTipsDialogFragment$showAd$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.this$0.f71953c == null) {
                this.this$0.f71953c = new BiddingNativeManager();
                BiddingNativeManager B0 = this.this$0.f71953c;
                if (B0 != null) {
                    B0.O0("DownloadPopupScene");
                }
                BiddingNativeManager B02 = this.this$0.f71953c;
                if (B02 != null) {
                    d dVar = d.f51589a;
                    DownloadBean w02 = this.this$0.f71960j;
                    if (w02 == null || (str = w02.getGenre()) == null) {
                        str = "";
                    }
                    B02.M0(dVar.a(str));
                }
                BiddingNativeManager B03 = this.this$0.f71953c;
                if (B03 != null) {
                    final DownloadingTipsDialogFragment downloadingTipsDialogFragment = this.this$0;
                    B03.N0(new a() {
                        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
                            super.j(biddingIntermediateMaterialBean);
                            FragmentActivity activity = downloadingTipsDialogFragment.getActivity();
                            if (activity != null) {
                                t1 unused = k.d(v.a(activity), (CoroutineContext) null, (CoroutineStart) null, new DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1(downloadingTipsDialogFragment, activity, biddingIntermediateMaterialBean, (Continuation<? super DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1>) null), 3, (Object) null);
                            }
                        }
                    });
                }
            }
            BiddingNativeManager B04 = this.this$0.f71953c;
            if (B04 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(B04, 0, false, this, 3, (Object) null) == f11) {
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
        return ((DownloadingTipsDialogFragment$showAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
