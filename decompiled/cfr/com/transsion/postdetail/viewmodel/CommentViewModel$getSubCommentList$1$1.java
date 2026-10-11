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
import qo.a;

final class CommentViewModel$getSubCommentList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $info;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $topicType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$getSubCommentList$1$1(CommentViewModel commentViewModel, a a9, String string2, String string3, int n8, Continuation continuation) {
        this.this$0 = commentViewModel;
        this.$info = a9;
        this.$topicType = string2;
        this.$page = string3;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CommentViewModel commentViewModel = this.this$0;
        a a9 = this.$info;
        String string2 = this.$topicType;
        String string3 = this.$page;
        int n8 = this.$perPage;
        CommentViewModel$getSubCommentList$1$1 commentViewModel$getSubCommentList$1$1 = new CommentViewModel$getSubCommentList$1$1(commentViewModel, a9, string2, string3, n8, continuation);
        commentViewModel$getSubCommentList$1$1.L$0 = object;
        return commentViewModel$getSubCommentList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (CommentViewModel$getSubCommentList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$getSubCommentList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block4;
                            if (n10 == n8) break block5;
                            if (n10 != n9) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                xo.a a9 = CommentViewModel.d(this.this$0);
                String string2 = vg.a.a.a();
                object = this.$info.d();
                Object object4 = "";
                if (object == null) {
                    object = object4;
                }
                String string3 = this.$topicType;
                String string4 = this.$info.a();
                if (string4 == null) {
                    string4 = object4;
                }
                String string5 = this.$page;
                int n11 = this.$perPage;
                this.L$0 = object2;
                this.label = n8;
                String string6 = "";
                object4 = object;
                if ((object = a9.g(string2, (String)object, string3, string4, string5, string6, n11, this)) == object3) {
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

