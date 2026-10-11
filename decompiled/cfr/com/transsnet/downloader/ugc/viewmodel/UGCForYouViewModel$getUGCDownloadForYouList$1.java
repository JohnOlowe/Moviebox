/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel$getUGCDownloadForYouList$1$1;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel$getUGCDownloadForYouList$1$2;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel$getUGCDownloadForYouList$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class UGCForYouViewModel$getUGCDownloadForYouList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    int label;
    final /* synthetic */ UGCForYouViewModel this$0;

    UGCForYouViewModel$getUGCDownloadForYouList$1(boolean bl, UGCForYouViewModel uGCForYouViewModel, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = uGCForYouViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        UGCForYouViewModel uGCForYouViewModel = this.this$0;
        object = new UGCForYouViewModel$getUGCDownloadForYouList$1(bl, uGCForYouViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCForYouViewModel$getUGCDownloadForYouList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCForYouViewModel$getUGCDownloadForYouList$1)object).invokeSuspend(object2);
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
            n8 = this.$isRefresh ? 1 : 0;
            UGCForYouViewModel uGCForYouViewModel = this.this$0;
            object = new UGCForYouViewModel$getUGCDownloadForYouList$1$1(n8 != 0, uGCForYouViewModel, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            uGCForYouViewModel = this.this$0;
            object3 = new UGCForYouViewModel$getUGCDownloadForYouList$1$2(uGCForYouViewModel, null);
            object = d.f((b)object, (Function3)object3);
            uGCForYouViewModel = this.this$0;
            object3 = new UGCForYouViewModel$getUGCDownloadForYouList$1$a(uGCForYouViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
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

