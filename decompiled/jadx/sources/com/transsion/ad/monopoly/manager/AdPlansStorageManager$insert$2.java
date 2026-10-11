package com.transsion.ad.monopoly.manager;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.monopoly.manager.AdPlansStorageManager", f = "AdPlansStorageManager.kt", l = {218, 219}, m = "insert")
/* compiled from: source */
final class AdPlansStorageManager$insert$2 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansStorageManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AdPlansStorageManager$insert$2(AdPlansStorageManager adPlansStorageManager, Continuation<? super AdPlansStorageManager$insert$2> continuation) {
        super(continuation);
        this.this$0 = adPlansStorageManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.q((List) null, this);
    }
}
