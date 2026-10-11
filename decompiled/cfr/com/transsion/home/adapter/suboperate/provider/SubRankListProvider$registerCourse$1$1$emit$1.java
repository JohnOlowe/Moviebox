/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$registerCourse$1$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubRankListProvider$registerCourse$1$1$emit$1
extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubRankListProvider$registerCourse$1$1 this$0;

    SubRankListProvider$registerCourse$1$1$emit$1(SubRankListProvider$registerCourse$1$1 var1_1, Continuation continuation) {
        this.this$0 = var1_1;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

