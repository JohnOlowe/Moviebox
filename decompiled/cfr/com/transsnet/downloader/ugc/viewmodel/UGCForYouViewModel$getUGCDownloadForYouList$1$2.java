/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCForYouViewModel$getUGCDownloadForYouList$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ UGCForYouViewModel this$0;

    UGCForYouViewModel$getUGCDownloadForYouList$1$2(UGCForYouViewModel uGCForYouViewModel, Continuation continuation) {
        this.this$0 = uGCForYouViewModel;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        UGCForYouViewModel uGCForYouViewModel = this.this$0;
        UGCForYouViewModel$getUGCDownloadForYouList$1$2 uGCForYouViewModel$getUGCDownloadForYouList$1$2 = new UGCForYouViewModel$getUGCDownloadForYouList$1$2(uGCForYouViewModel, continuation);
        uGCForYouViewModel$getUGCDownloadForYouList$1$2.L$0 = object;
        uGCForYouViewModel$getUGCDownloadForYouList$1$2.L$1 = throwable;
        object = Unit.a;
        return uGCForYouViewModel$getUGCDownloadForYouList$1$2.invokeSuspend(object);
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
            object = (c)this.L$0;
            Object object3 = (Throwable)this.L$1;
            a$a a$a = a.a;
            String string2 = UGCForYouViewModel.d(this.this$0);
            Intrinsics.g(string2, "access$getTAG$p(...)");
            object3 = ((Throwable)object3).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getUGCDownloadForYouList error: ");
            stringBuilder.append((String)object3);
            String string3 = stringBuilder.toString();
            int n10 = 4;
            a$a.l(a$a, string2, string3, false, n10, null);
            n8 = 0;
            object3 = null;
            this.L$0 = null;
            this.label = n9;
            object = object.emit(null, this);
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

