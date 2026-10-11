package com.transsion.base.infras_config;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.base.infras_config.InfraInitManager", f = "InfraInitManager.kt", l = {130}, m = "initIfNeeded-yxL6bBk")
/* compiled from: source */
final class InfraInitManager$initIfNeeded$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InfraInitManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InfraInitManager$initIfNeeded$1(InfraInitManager infraInitManager, Continuation<? super InfraInitManager$initIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = infraInitManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object f11 = this.this$0.f((List) null, (String) null, 0, (String) null, this);
        if (f11 == IntrinsicsKt.f()) {
            return f11;
        }
        return Result.m0boximpl(f11);
    }
}
