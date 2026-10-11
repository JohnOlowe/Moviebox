/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.scene.a;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AppDownloadAdFragment$loadDefaultData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AppDownloadAdFragment this$0;

    AppDownloadAdFragment$loadDefaultData$1(AppDownloadAdFragment appDownloadAdFragment, Continuation continuation) {
        this.this$0 = appDownloadAdFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AppDownloadAdFragment appDownloadAdFragment = this.this$0;
        object = new AppDownloadAdFragment$loadDefaultData$1(appDownloadAdFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppDownloadAdFragment$loadDefaultData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppDownloadAdFragment$loadDefaultData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            BiddingIconAdManager biddingIconAdManager = AppDownloadAdFragment.k0(this.this$0);
            object = a.a;
            n8 = 2;
            String string2 = "DownloadCenterAppDistributionScene";
            int n10 = a.r((a)object, string2, 0, n8, null);
            di.a a9 = AppDownloadAdFragment.m0(this.this$0);
            this.label = n9;
            String string3 = "DownloadCenterAppDistributionScene";
            boolean bl = true;
            int n11 = 16;
            object = BiddingIconAdManager.S(biddingIconAdManager, string3, bl, n10, a9, null, this, n11, null);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

