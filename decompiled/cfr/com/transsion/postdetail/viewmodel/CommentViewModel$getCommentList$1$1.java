/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import xo.a;

final class CommentViewModel$getCommentList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $locCommentId;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $rootCommentId;
    final /* synthetic */ String $topicType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$getCommentList$1$1(CommentViewModel commentViewModel, String string2, String string3, String string4, String string5, String string6, int n8, Continuation continuation) {
        this.this$0 = commentViewModel;
        this.$postId = string2;
        this.$topicType = string3;
        this.$rootCommentId = string4;
        this.$page = string5;
        this.$locCommentId = string6;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CommentViewModel commentViewModel = this.this$0;
        String string2 = this.$postId;
        String string3 = this.$topicType;
        String string4 = this.$rootCommentId;
        String string5 = this.$page;
        String string6 = this.$locCommentId;
        int n8 = this.$perPage;
        CommentViewModel$getCommentList$1$1 commentViewModel$getCommentList$1$1 = new CommentViewModel$getCommentList$1$1(commentViewModel, string2, string3, string4, string5, string6, n8, continuation);
        commentViewModel$getCommentList$1$1.L$0 = object;
        return commentViewModel$getCommentList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (CommentViewModel$getCommentList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$getCommentList$1$1)object).invokeSuspend(object2);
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
                a a9 = CommentViewModel.d(this.this$0);
                String string2 = vg.a.a.a();
                String string3 = this.$postId;
                String string4 = this.$topicType;
                String string5 = this.$rootCommentId;
                String string6 = this.$page;
                String string7 = this.$locCommentId;
                int n11 = this.$perPage;
                this.L$0 = object2;
                this.label = n8;
                object = a9.g(string2, string3, string4, string5, string6, string7, n11, this);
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

