/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$showAd$1$1;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadingTipsDialogFragment$showAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadingTipsDialogFragment this$0;

    DownloadingTipsDialogFragment$showAd$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment, Continuation continuation) {
        this.this$0 = downloadingTipsDialogFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadingTipsDialogFragment downloadingTipsDialogFragment = this.this$0;
        object = new DownloadingTipsDialogFragment$showAd$1(downloadingTipsDialogFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadingTipsDialogFragment$showAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadingTipsDialogFragment$showAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = DownloadingTipsDialogFragment.B0(this.this$0);
        if (object == null) {
            object = this.this$0;
            Object object4 = new BiddingNativeManager();
            DownloadingTipsDialogFragment.C0((DownloadingTipsDialogFragment)object, (BiddingNativeManager)object4);
            object = DownloadingTipsDialogFragment.B0(this.this$0);
            if (object != null) {
                object4 = "DownloadPopupScene";
                ((AbsAdBidding)object).O0((String)object4);
            }
            if ((object = DownloadingTipsDialogFragment.B0(this.this$0)) != null) {
                object4 = d.a;
                object2 = DownloadingTipsDialogFragment.w0(this.this$0);
                if (object2 == null || (object2 = ((DownloadBean)object2).getGenre()) == null) {
                    object2 = "";
                }
                object4 = ((d)object4).a((String)object2);
                ((AbsAdBidding)object).M0((Map)object4);
            }
            if ((object = DownloadingTipsDialogFragment.B0(this.this$0)) != null) {
                object2 = this.this$0;
                object4 = new DownloadingTipsDialogFragment$showAd$1$1((DownloadingTipsDialogFragment)object2);
                ((AbsAdBidding)object).N0((a)object4);
            }
        }
        if ((object2 = DownloadingTipsDialogFragment.B0((DownloadingTipsDialogFragment)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

