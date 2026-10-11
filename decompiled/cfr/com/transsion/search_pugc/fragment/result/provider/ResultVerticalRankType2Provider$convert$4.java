/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ResultVerticalRankType2Provider$convert$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BaseViewHolder $helper;
    int label;

    ResultVerticalRankType2Provider$convert$4(BaseViewHolder baseViewHolder, Continuation continuation) {
        this.$helper = baseViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseViewHolder baseViewHolder = this.$helper;
        object = new ResultVerticalRankType2Provider$convert$4(baseViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ResultVerticalRankType2Provider$convert$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ResultVerticalRankType2Provider$convert$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$helper;
            n8 = R$id.iv_cover2;
            return ((BaseViewHolder)object).setVisible(n8, false);
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

