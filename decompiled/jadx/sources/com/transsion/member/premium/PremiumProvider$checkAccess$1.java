package com.transsion.member.premium;

import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.member.premium.PremiumProvider", f = "PremiumProvider.kt", l = {268, 278}, m = "checkAccess")
/* compiled from: source */
final class PremiumProvider$checkAccess$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PremiumProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PremiumProvider$checkAccess$1(PremiumProvider premiumProvider, Continuation<? super PremiumProvider$checkAccess$1> continuation) {
        super(continuation);
        this.this$0 = premiumProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.q((PremiumV2CheckAccessRequestBean) null, (Function1) null, this);
    }
}
