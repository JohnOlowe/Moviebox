/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class PostDetailCommentsFragmentViewModel$getCommentList$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    int label;

    PostDetailCommentsFragmentViewModel$getCommentList$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable serializable, Continuation continuation) {
        serializable = new PostDetailCommentsFragmentViewModel$getCommentList$1$2(continuation);
        ((PostDetailCommentsFragmentViewModel$getCommentList$1$2)serializable).L$0 = object;
        object = Unit.a;
        return ((PostDetailCommentsFragmentViewModel$getCommentList$1$2)serializable).invokeSuspend(object);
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
            a$a a$a = a.a;
            int n10 = 4;
            String string2 = "CommentViewModel";
            String string3 = "getCommentList error";
            a$a.f(a$a, string2, string3, false, n10, null);
            this.label = n9;
            n8 = 0;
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

