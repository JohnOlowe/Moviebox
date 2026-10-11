/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import qm.b;

final class PostDetailViewModel$getImmVideoList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$getImmVideoList$1(PostDetailViewModel postDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = postDetailViewModel;
        this.$postId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostDetailViewModel postDetailViewModel = this.this$0;
        String string2 = this.$postId;
        object = new PostDetailViewModel$getImmVideoList$1(postDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostDetailViewModel$getImmVideoList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailViewModel$getImmVideoList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = PostDetailViewModel.o(this.this$0);
            if (object != null) {
                object2 = this.$postId;
                ((VideoDataLoader)object).p((String)object2);
            }
            if ((object = PostDetailViewModel.o(this.this$0)) != null) {
                object2 = PostDetailViewModel.k(this.this$0);
                ((b)object).f((b0)object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

