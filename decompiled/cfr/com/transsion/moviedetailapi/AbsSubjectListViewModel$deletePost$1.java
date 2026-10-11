/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$deletePost$1$1;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$deletePost$1$2;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$deletePost$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class AbsSubjectListViewModel$deletePost$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    int label;
    final /* synthetic */ AbsSubjectListViewModel this$0;

    AbsSubjectListViewModel$deletePost$1(String string2, AbsSubjectListViewModel absSubjectListViewModel, Continuation continuation) {
        this.$postId = string2;
        this.this$0 = absSubjectListViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        AbsSubjectListViewModel absSubjectListViewModel = this.this$0;
        object = new AbsSubjectListViewModel$deletePost$1(string2, absSubjectListViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsSubjectListViewModel$deletePost$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsSubjectListViewModel$deletePost$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = this.$postId;
            AbsSubjectListViewModel absSubjectListViewModel = this.this$0;
            object = new AbsSubjectListViewModel$deletePost$1$1((String)object3, absSubjectListViewModel, null);
            object = d.s((Function2)object);
            object3 = new AbsSubjectListViewModel$deletePost$1$2(null);
            object = d.f((b)object, (Function3)object3);
            absSubjectListViewModel = this.this$0;
            object3 = new AbsSubjectListViewModel$deletePost$1$a(absSubjectListViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

