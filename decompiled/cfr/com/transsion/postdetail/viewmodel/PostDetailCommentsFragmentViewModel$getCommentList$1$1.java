/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.PostDetailCommentsFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import xo.a;

final class PostDetailCommentsFragmentViewModel$getCommentList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $rootCommentId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PostDetailCommentsFragmentViewModel this$0;

    PostDetailCommentsFragmentViewModel$getCommentList$1$1(PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel, String string2, String string3, String string4, int n8, Continuation continuation) {
        this.this$0 = postDetailCommentsFragmentViewModel;
        this.$postId = string2;
        this.$rootCommentId = string3;
        this.$page = string4;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel = this.this$0;
        String string2 = this.$postId;
        String string3 = this.$rootCommentId;
        String string4 = this.$page;
        int n8 = this.$perPage;
        PostDetailCommentsFragmentViewModel$getCommentList$1$1 postDetailCommentsFragmentViewModel$getCommentList$1$1 = new PostDetailCommentsFragmentViewModel$getCommentList$1$1(postDetailCommentsFragmentViewModel, string2, string3, string4, n8, continuation);
        postDetailCommentsFragmentViewModel$getCommentList$1$1.L$0 = object;
        return postDetailCommentsFragmentViewModel$getCommentList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (PostDetailCommentsFragmentViewModel$getCommentList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailCommentsFragmentViewModel$getCommentList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                a a9 = PostDetailCommentsFragmentViewModel.c(this.this$0);
                String string2 = vg.a.a.a();
                String string3 = this.$postId;
                String string4 = this.$rootCommentId;
                String string5 = this.$page;
                int n11 = this.$perPage;
                this.L$0 = object2;
                this.label = n8;
                String string6 = "POST";
                String string7 = "";
                object = a9.g(string2, string3, string6, string4, string5, string7, n11, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

