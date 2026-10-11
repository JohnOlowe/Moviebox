/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCListData$1$1;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCListData$1$2;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCListData$1$a;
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

final class UGCDownloadViewModel$loadUGCListData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $finalResolution;
    final /* synthetic */ b0 $liveData;
    final /* synthetic */ String $page;
    final /* synthetic */ String $tabName;
    int label;
    final /* synthetic */ UGCDownloadViewModel this$0;

    UGCDownloadViewModel$loadUGCListData$1(UGCDownloadViewModel uGCDownloadViewModel, String string2, String string3, int n8, String string4, b0 b02, Continuation continuation) {
        this.this$0 = uGCDownloadViewModel;
        this.$collectionId = string2;
        this.$page = string3;
        this.$finalResolution = n8;
        this.$tabName = string4;
        this.$liveData = b02;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
        String string2 = this.$collectionId;
        String string3 = this.$page;
        int n8 = this.$finalResolution;
        String string4 = this.$tabName;
        b0 b02 = this.$liveData;
        object = new UGCDownloadViewModel$loadUGCListData$1(uGCDownloadViewModel, string2, string3, n8, string4, b02, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCDownloadViewModel$loadUGCListData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadViewModel$loadUGCListData$1)object).invokeSuspend(object2);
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
            UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
            String string2 = this.$collectionId;
            String string3 = this.$page;
            int n10 = this.$finalResolution;
            object = new UGCDownloadViewModel$loadUGCListData$1$1(uGCDownloadViewModel, string2, string3, n10, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCDownloadViewModel$loadUGCListData$1$2(null);
            object = d.f((b)object, (Function3)object3);
            uGCDownloadViewModel = this.this$0;
            int n11 = this.$finalResolution;
            string3 = this.$page;
            String string4 = this.$tabName;
            b0 b02 = this.$liveData;
            object3 = new UGCDownloadViewModel$loadUGCListData$1$a(uGCDownloadViewModel, n11, string3, string4, b02);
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

