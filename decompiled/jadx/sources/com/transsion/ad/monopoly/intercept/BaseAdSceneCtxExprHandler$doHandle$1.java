package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler", f = "BaseAdSceneCtxExprHandler.kt", l = {61, 67, 111}, m = "doHandle$suspendImpl")
/* compiled from: source */
final class BaseAdSceneCtxExprHandler$doHandle$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseAdSceneCtxExprHandler this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseAdSceneCtxExprHandler$doHandle$1(BaseAdSceneCtxExprHandler baseAdSceneCtxExprHandler, Continuation<? super BaseAdSceneCtxExprHandler$doHandle$1> continuation) {
        super(continuation);
        this.this$0 = baseAdSceneCtxExprHandler;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BaseAdSceneCtxExprHandler.i(this.this$0, (String) null, (MbAdDbPlans) null, (Map) null, this);
    }
}
