package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader$loadDataFromService$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4", f = "ShortTvVideoImmersiveDataLoader.kt", l = {46}, m = "emit")
/* compiled from: source */
final class ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvVideoImmersiveDataLoader$loadDataFromService$1.AnonymousClass4 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1(ShortTvVideoImmersiveDataLoader$loadDataFromService$1.AnonymousClass4 r12, Continuation<? super ShortTvVideoImmersiveDataLoader$loadDataFromService$1$4$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ShortTVRespData) null, this);
    }
}
