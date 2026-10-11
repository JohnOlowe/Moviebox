/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import android.content.Context;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$string;
import com.transsion.edcation.list.CourseListAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class CourseListAdapter$convert$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BaseViewHolder $holder;
    final /* synthetic */ String $percentStr;
    int label;
    final /* synthetic */ CourseListAdapter this$0;

    CourseListAdapter$convert$2$1(BaseViewHolder baseViewHolder, CourseListAdapter courseListAdapter, String string2, Continuation continuation) {
        this.$holder = baseViewHolder;
        this.this$0 = courseListAdapter;
        this.$percentStr = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseViewHolder baseViewHolder = this.$holder;
        CourseListAdapter courseListAdapter = this.this$0;
        String string2 = this.$percentStr;
        object = new CourseListAdapter$convert$2$1(baseViewHolder, courseListAdapter, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseListAdapter$convert$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseListAdapter$convert$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$holder;
            n8 = R$id.item_progress;
            Object object2 = this.this$0.getContext();
            int n9 = R$string.course_learn_progress;
            String string2 = this.$percentStr;
            Object[] objectArray = new Object[]{string2};
            object2 = ((Context)object2).getString(n9, objectArray);
            ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

