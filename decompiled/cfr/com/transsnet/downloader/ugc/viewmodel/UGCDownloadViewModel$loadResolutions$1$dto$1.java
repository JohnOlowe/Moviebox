/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import sy.a;
import sy.a$a;

final class UGCDownloadViewModel$loadResolutions$1$dto$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    int label;
    final /* synthetic */ UGCDownloadViewModel this$0;

    UGCDownloadViewModel$loadResolutions$1$dto$1(UGCDownloadViewModel uGCDownloadViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCDownloadViewModel;
        this.$collectionId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
        String string2 = this.$collectionId;
        object = new UGCDownloadViewModel$loadResolutions$1$dto$1(uGCDownloadViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCDownloadViewModel$loadResolutions$1$dto$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadViewModel$loadResolutions$1$dto$1)object).invokeSuspend(object2);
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
            a a9 = UGCDownloadViewModel.e(this.this$0);
            String string2 = this.$collectionId;
            this.label = n9;
            int n10 = 2;
            object = a$a.d(a9, string2, null, this, n10, null);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

