package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.monopoly.intercept.ModelInWhitelistHandler", f = "ModelInWhitelistHandler.kt", l = {20, 30}, m = "doHandle")
/* compiled from: source */
final class ModelInWhitelistHandler$doHandle$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ModelInWhitelistHandler this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModelInWhitelistHandler$doHandle$1(ModelInWhitelistHandler modelInWhitelistHandler, Continuation<? super ModelInWhitelistHandler$doHandle$1> continuation) {
        super(continuation);
        this.this$0 = modelInWhitelistHandler;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b((String) null, (MbAdDbPlans) null, (Map) null, this);
    }
}
