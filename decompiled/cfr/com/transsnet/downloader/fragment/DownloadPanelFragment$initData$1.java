/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.fragment.DownloadPanelFragment$initData$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadPanelFragment$initData$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadPanelFragment this$0;

    DownloadPanelFragment$initData$1(DownloadPanelFragment downloadPanelFragment, Continuation continuation) {
        this.this$0 = downloadPanelFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadPanelFragment downloadPanelFragment = this.this$0;
        object = new DownloadPanelFragment$initData$1(downloadPanelFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadPanelFragment$initData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadPanelFragment$initData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingNativeManager biddingNativeManager;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (DownloadPanelFragment)this.L$1;
            biddingNativeManager = (BiddingNativeManager)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            biddingNativeManager = new BiddingNativeManager();
            Object object3 = this.this$0;
            biddingNativeManager.O0("DownloadTvListScene");
            DownloadPanelFragment$initData$1$a downloadPanelFragment$initData$1$a = new DownloadPanelFragment$initData$1$a((DownloadPanelFragment)object3);
            biddingNativeManager.N0(downloadPanelFragment$initData$1$a);
            this.L$0 = biddingNativeManager;
            this.L$1 = object;
            this.label = n9;
            downloadPanelFragment$initData$1$a = null;
            int n10 = 3;
            object3 = biddingNativeManager;
            Object object4 = AbsAdBidding.w0(biddingNativeManager, 0, false, this, n10, null);
            if (object4 == object2) {
                return object2;
            }
            object2 = object;
        }
        ((DownloadPanelFragment)object2).y1(biddingNativeManager);
        return Unit.a;
    }
}

