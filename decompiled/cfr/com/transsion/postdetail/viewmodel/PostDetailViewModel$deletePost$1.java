/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$deletePost$1$1;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$deletePost$1$2;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$deletePost$1$a;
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

final class PostDetailViewModel$deletePost$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$deletePost$1(String string2, PostDetailViewModel postDetailViewModel, Continuation continuation) {
        this.$postId = string2;
        this.this$0 = postDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        PostDetailViewModel postDetailViewModel = this.this$0;
        object = new PostDetailViewModel$deletePost$1(string2, postDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostDetailViewModel$deletePost$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailViewModel$deletePost$1)object).invokeSuspend(object2);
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
            PostDetailViewModel postDetailViewModel = this.this$0;
            object = new PostDetailViewModel$deletePost$1$1((String)object3, postDetailViewModel, null);
            object = d.s((Function2)object);
            postDetailViewModel = this.this$0;
            object3 = new PostDetailViewModel$deletePost$1$2(postDetailViewModel, null);
            object = d.f((b)object, (Function3)object3);
            postDetailViewModel = this.this$0;
            object3 = new PostDetailViewModel$deletePost$1$a(postDetailViewModel);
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

