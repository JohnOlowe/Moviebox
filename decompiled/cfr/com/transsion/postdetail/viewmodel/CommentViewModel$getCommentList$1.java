/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.CommentViewModel$getCommentList$1$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$getCommentList$1$2;
import com.transsion.postdetail.viewmodel.CommentViewModel$getCommentList$1$a;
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

final class CommentViewModel$getCommentList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $locCommentId;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $rootCommentId;
    final /* synthetic */ String $topicType;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$getCommentList$1(CommentViewModel commentViewModel, String string2, String string3, String string4, String string5, String string6, int n8, Continuation continuation) {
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
        object = new CommentViewModel$getCommentList$1(commentViewModel, string2, string3, string4, string5, string6, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CommentViewModel$getCommentList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$getCommentList$1)object).invokeSuspend(object2);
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
            CommentViewModel commentViewModel = this.this$0;
            String string2 = this.$postId;
            String string3 = this.$topicType;
            String string4 = this.$rootCommentId;
            String string5 = this.$page;
            String string6 = this.$locCommentId;
            int n10 = this.$perPage;
            Object object3 = object;
            object = new CommentViewModel$getCommentList$1$1(commentViewModel, string2, string3, string4, string5, string6, n10, null);
            object = d.s((Function2)object);
            Object object4 = y0.b();
            object = d.u((b)object, (CoroutineContext)object4);
            object4 = new CommentViewModel$getCommentList$1$2(null);
            object = d.f((b)object, (Function3)object4);
            object3 = this.this$0;
            object4 = new CommentViewModel$getCommentList$1$a((CommentViewModel)object3);
            this.label = n9;
            object = object.a((c)object4, this);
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

