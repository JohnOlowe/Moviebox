/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $averageColor;
    int label;
    final /* synthetic */ SubBannerADViewHolder this$0;

    SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1(SubBannerADViewHolder subBannerADViewHolder, int n8, Continuation continuation) {
        this.this$0 = subBannerADViewHolder;
        this.$averageColor = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubBannerADViewHolder subBannerADViewHolder = this.this$0;
        int n8 = this.$averageColor;
        object = new SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1(subBannerADViewHolder, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            n8 = this.$averageColor;
            SubBannerADViewHolder.h((SubBannerADViewHolder)object, n8);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

