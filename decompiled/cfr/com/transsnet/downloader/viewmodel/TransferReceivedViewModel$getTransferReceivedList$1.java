/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TransferReceivedViewModel$getTransferReceivedList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $fromDb;
    int label;
    final /* synthetic */ TransferReceivedViewModel this$0;

    TransferReceivedViewModel$getTransferReceivedList$1(boolean bl, TransferReceivedViewModel transferReceivedViewModel, Continuation continuation) {
        this.$fromDb = bl;
        this.this$0 = transferReceivedViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$fromDb;
        TransferReceivedViewModel transferReceivedViewModel = this.this$0;
        object = new TransferReceivedViewModel$getTransferReceivedList$1(bl, transferReceivedViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferReceivedViewModel$getTransferReceivedList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferReceivedViewModel$getTransferReceivedList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object list2) {
        Object object = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                list2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw list2;
            }
            ResultKt.b(list2);
        } else {
            ResultKt.b(list2);
            list2 = DownloadEsHelper.m.a();
            boolean bl = this.$fromDb;
            this.label = n9;
            list2 = ((DownloadEsHelper)((Object)list2)).N(bl, this);
            if (list2 == object) {
                return object;
            }
        }
        list2 = list2;
        object = this.this$0.j();
        list2 = list2 != null ? CollectionsKt.U0(list2) : null;
        ((b0)object).n(list2);
        return Unit.a;
    }
}

