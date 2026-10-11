/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class CommentViewModel$deleteComment$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$deleteComment$1$2(CommentViewModel commentViewModel, Continuation continuation) {
        this.this$0 = commentViewModel;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable serializable, Continuation continuation) {
        CommentViewModel commentViewModel = this.this$0;
        serializable = new CommentViewModel$deleteComment$1$2(commentViewModel, continuation);
        ((CommentViewModel$deleteComment$1$2)serializable).L$0 = object;
        object = Unit.a;
        return ((CommentViewModel$deleteComment$1$2)serializable).invokeSuspend(object);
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
            object = (c)this.L$0;
            CommentViewModel commentViewModel = this.this$0;
            String string2 = "delete comment error";
            CommentViewModel.e(commentViewModel, string2);
            this.label = n9;
            n8 = 0;
            commentViewModel = null;
            object = object.emit(null, this);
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

