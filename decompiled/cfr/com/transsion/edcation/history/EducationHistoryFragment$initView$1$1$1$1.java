/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.edcation.history.EducationHistoryFragment;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import r6.f;

final class EducationHistoryFragment$initView$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    EducationHistoryFragment$initView$1$1$1$1(List list2, EducationHistoryFragment educationHistoryFragment, Continuation continuation) {
        this.$list = list2;
        this.this$0 = educationHistoryFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        EducationHistoryFragment educationHistoryFragment = this.this$0;
        object = new EducationHistoryFragment$initView$1$1$1$1(list2, educationHistoryFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryFragment$initView$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryFragment$initView$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$list;
            boolean bl = object.isEmpty();
            if (!bl) {
                object = EducationHistoryFragment.f0(this.this$0);
                if (object != null) {
                    Collection collection = this.$list;
                    ((BaseQuickAdapter)object).q(collection);
                }
                if ((object = EducationHistoryFragment.f0(this.this$0)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).s();
                }
            } else {
                object = EducationHistoryFragment.f0(this.this$0);
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    n8 = 1;
                    f.u((f)object, false, n8, null);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

