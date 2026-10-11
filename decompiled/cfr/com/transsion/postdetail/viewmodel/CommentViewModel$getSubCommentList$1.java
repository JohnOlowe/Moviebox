/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.CommentViewModel$getSubCommentList$1$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$getSubCommentList$1$2;
import com.transsion.postdetail.viewmodel.CommentViewModel$getSubCommentList$1$a;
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
import qo.a;

final class CommentViewModel$getSubCommentList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $info;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $topicType;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$getSubCommentList$1(CommentViewModel commentViewModel, a a9, String string2, String string3, int n8, Continuation continuation) {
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
        object = new CommentViewModel$getSubCommentList$1(commentViewModel, a9, string2, string3, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CommentViewModel$getSubCommentList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$getSubCommentList$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            a a9 = this.$info;
            String string2 = this.$topicType;
            String string3 = this.$page;
            int n10 = this.$perPage;
            Object object4 = object;
            object = new CommentViewModel$getSubCommentList$1$1((CommentViewModel)object3, a9, string2, string3, n10, null);
            object = d.s((Function2)object);
            Object object5 = y0.b();
            object = d.u((b)object, (CoroutineContext)object5);
            object5 = new CommentViewModel$getSubCommentList$1$2(null);
            object = d.f((b)object, (Function3)object5);
            object4 = this.this$0;
            object3 = this.$info;
            object5 = new CommentViewModel$getSubCommentList$1$a((CommentViewModel)object4, (a)object3);
            this.label = n9;
            object = object.a((c)object5, this);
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

