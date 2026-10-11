/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResolutions;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadResolutions$1$dto$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class UGCDownloadViewModel$loadResolutions$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    int label;
    final /* synthetic */ UGCDownloadViewModel this$0;

    UGCDownloadViewModel$loadResolutions$1(UGCDownloadViewModel uGCDownloadViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCDownloadViewModel;
        this.$collectionId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
        String string2 = this.$collectionId;
        object = new UGCDownloadViewModel$loadResolutions$1(uGCDownloadViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCDownloadViewModel$loadResolutions$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadViewModel$loadResolutions$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        block22: {
            block21: {
                block20: {
                    object2 = IntrinsicsKt.f();
                    int n8 = this.label;
                    int n9 = 1;
                    if (n8 != 0) {
                        if (n8 == n9) {
                            ResultKt.b(object);
                            break block20;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    try {
                        object = y0.b();
                    }
                    catch (Throwable throwable) {
                        return Unit.a;
                    }
                    UGCDownloadViewModel uGCDownloadViewModel = this.this$0;
                    String string2 = this.$collectionId;
                    UGCDownloadViewModel$loadResolutions$1$dto$1 uGCDownloadViewModel$loadResolutions$1$dto$1 = new UGCDownloadViewModel$loadResolutions$1$dto$1(uGCDownloadViewModel, string2, null);
                    this.label = n9;
                    object = i.g((CoroutineContext)object, uGCDownloadViewModel$loadResolutions$1$dto$1, this);
                    if (object != object2) break block20;
                    return object2;
                }
                object = (BaseDto)object;
                object = ((BaseDto)object).getData();
                object = (UGCVideoDownloadResolutions)object;
                if (object == null) break block21;
                object = ((UGCVideoDownloadResolutions)object).getResolutions();
                if (object != null) break block22;
            }
            object = CollectionsKt.l();
        }
        object2 = this.this$0;
        object2 = UGCDownloadViewModel.i((UGCDownloadViewModel)object2);
        ((b0)object2).q(object);
        return Unit.a;
    }
}

