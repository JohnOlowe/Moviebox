/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import android.view.View;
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

final class EducationHistoryFragment$lazyLoadData$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    EducationHistoryFragment$lazyLoadData$1$1(EducationHistoryFragment educationHistoryFragment, List list2, Continuation continuation) {
        this.this$0 = educationHistoryFragment;
        this.$list = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        EducationHistoryFragment educationHistoryFragment = this.this$0;
        List list2 = this.$list;
        object = new EducationHistoryFragment$lazyLoadData$1$1(educationHistoryFragment, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryFragment$lazyLoadData$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryFragment$lazyLoadData$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = this.this$0;
            int n9 = EducationHistoryFragment.h0((EducationHistoryFragment)object);
            if (n9 > 0) {
                object = EducationHistoryFragment.f0(this.this$0);
                if (object != null) {
                    object2 = this.$list;
                    ((BaseQuickAdapter)object).n1((Collection)object2);
                }
            } else {
                object = EducationHistoryFragment.f0(this.this$0);
                if (object != null) {
                    object2 = EducationHistoryFragment.e0(this.this$0);
                    ((BaseQuickAdapter)object).Y0((View)object2);
                }
            }
            if ((n9 = (object = this.$list).size()) < (n8 = EducationHistoryFragment.g0((EducationHistoryFragment)(object2 = this.this$0))) && (object = EducationHistoryFragment.f0(this.this$0)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                n8 = 1;
                f.u((f)object, false, n8, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

