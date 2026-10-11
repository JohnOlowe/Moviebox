/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$like$1$1;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$like$1$2;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$like$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class PostDetailViewModel$like$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    final /* synthetic */ int $reqType;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$like$1(String string2, int n8, PostDetailViewModel postDetailViewModel, Continuation continuation) {
        this.$postId = string2;
        this.$reqType = n8;
        this.this$0 = postDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        int n8 = this.$reqType;
        PostDetailViewModel postDetailViewModel = this.this$0;
        object = new PostDetailViewModel$like$1(string2, n8, postDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostDetailViewModel$like$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailViewModel$like$1)object).invokeSuspend(object2);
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
            int n10 = this.$reqType;
            PostDetailViewModel postDetailViewModel = this.this$0;
            object = new PostDetailViewModel$like$1$1((String)object3, n10, postDetailViewModel, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new PostDetailViewModel$like$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object3 = PostDetailViewModel$like$1$a.a;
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

