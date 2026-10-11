package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.model.MbAdPlansDto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.monopoly.manager.AdPlansRequestManager", f = "AdPlansRequestManager.kt", l = {173, 176, 179}, m = "handleResponse")
/* compiled from: source */
final class AdPlansRequestManager$handleResponse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansRequestManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AdPlansRequestManager$handleResponse$1(AdPlansRequestManager adPlansRequestManager, Continuation<? super AdPlansRequestManager$handleResponse$1> continuation) {
        super(continuation);
        this.this$0 = adPlansRequestManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r((MbAdPlansDto) null, (String) null, this);
    }
}
