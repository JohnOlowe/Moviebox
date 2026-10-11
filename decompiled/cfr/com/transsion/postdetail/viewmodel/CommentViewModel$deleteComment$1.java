/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.CommentViewModel$deleteComment$1$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$deleteComment$1$2;
import com.transsion.postdetail.viewmodel.CommentViewModel$deleteComment$1$a;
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

final class CommentViewModel$deleteComment$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $commentId;
    final /* synthetic */ String $topicType;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$deleteComment$1(String string2, CommentViewModel commentViewModel, String string3, Continuation continuation) {
        this.$topicType = string2;
        this.this$0 = commentViewModel;
        this.$commentId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$topicType;
        CommentViewModel commentViewModel = this.this$0;
        String string3 = this.$commentId;
        object = new CommentViewModel$deleteComment$1(string2, commentViewModel, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CommentViewModel$deleteComment$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$deleteComment$1)object).invokeSuspend(object2);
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
            Object object3 = this.$topicType;
            CommentViewModel commentViewModel = this.this$0;
            String string2 = this.$commentId;
            object = new CommentViewModel$deleteComment$1$1((String)object3, commentViewModel, string2, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            commentViewModel = this.this$0;
            object3 = new CommentViewModel$deleteComment$1$2(commentViewModel, null);
            object = d.f((b)object, (Function3)object3);
            commentViewModel = this.this$0;
            object3 = new CommentViewModel$deleteComment$1$a(commentViewModel);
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

