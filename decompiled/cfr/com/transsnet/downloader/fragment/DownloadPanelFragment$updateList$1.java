/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.fragment.DownloadPanelFragment$updateList$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadPanelFragment$updateList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadPanelFragment this$0;

    DownloadPanelFragment$updateList$1(DownloadPanelFragment downloadPanelFragment, Continuation continuation) {
        this.this$0 = downloadPanelFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadPanelFragment downloadPanelFragment = this.this$0;
        object = new DownloadPanelFragment$updateList$1(downloadPanelFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadPanelFragment$updateList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadPanelFragment$updateList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.S0();
            if (object != null) {
                DownloadPanelFragment downloadPanelFragment = this.this$0;
                ((AbsAdBidding)object).O0("DownloadListScene");
                DownloadPanelFragment$updateList$1$a downloadPanelFragment$updateList$1$a = new DownloadPanelFragment$updateList$1$a(downloadPanelFragment);
                ((AbsAdBidding)object).N0(downloadPanelFragment$updateList$1$a);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

