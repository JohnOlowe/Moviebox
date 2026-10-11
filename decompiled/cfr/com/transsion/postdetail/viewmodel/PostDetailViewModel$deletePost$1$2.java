/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class PostDetailViewModel$deletePost$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$deletePost$1$2(PostDetailViewModel postDetailViewModel, Continuation continuation) {
        this.this$0 = postDetailViewModel;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        PostDetailViewModel postDetailViewModel = this.this$0;
        PostDetailViewModel$deletePost$1$2 postDetailViewModel$deletePost$1$2 = new PostDetailViewModel$deletePost$1$2(postDetailViewModel, continuation);
        postDetailViewModel$deletePost$1$2.L$0 = object;
        postDetailViewModel$deletePost$1$2.L$1 = throwable;
        object = Unit.a;
        return postDetailViewModel$deletePost$1$2.invokeSuspend(object);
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
            Object object3 = (Throwable)this.L$1;
            a$a a$a = a.a;
            String string2 = PostDetailViewModel.n(this.this$0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("deletePost ");
            stringBuilder.append(object3);
            String string3 = stringBuilder.toString();
            int n10 = 4;
            a$a.f(a$a, string2, string3, false, n10, null);
            object3 = ((Throwable)object3).getMessage();
            if (object3 == null) return Unit.a;
            a$a = null;
            this.L$0 = null;
            this.label = n9;
            if ((object = object.emit(object3, this)) != object2) return Unit.a;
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

