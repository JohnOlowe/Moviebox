/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class CommentViewModel$likeComment$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CommentLikeBody $commentBody;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CommentViewModel this$0;

    CommentViewModel$likeComment$1$1(CommentLikeBody commentLikeBody, CommentViewModel commentViewModel, Continuation continuation) {
        this.$commentBody = commentLikeBody;
        this.this$0 = commentViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CommentLikeBody commentLikeBody = this.$commentBody;
        CommentViewModel commentViewModel = this.this$0;
        CommentViewModel$likeComment$1$1 commentViewModel$likeComment$1$1 = new CommentViewModel$likeComment$1$1(commentLikeBody, commentViewModel, continuation);
        commentViewModel$likeComment$1$1.L$0 = object;
        return commentViewModel$likeComment$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (CommentViewModel$likeComment$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommentViewModel$likeComment$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            Object object3;
            int n8;
            int n9;
            Object object4;
            block9: {
                int n10;
                block5: {
                    block6: {
                        block7: {
                            object4 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 2;
                            n10 = 1;
                            if (n9 == 0) break block5;
                            if (n9 == n10) break block6;
                            if (n9 != n8) break block7;
                            object4 = (RequestBody)this.L$0;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object3 = (RequestBody)this.L$1;
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = (c)this.L$0;
                object3 = b.a;
                Object object5 = o.j(this.$commentBody);
                String string2 = "toJson(...)";
                Intrinsics.g(object5, string2);
                object3 = ((b$a)object3).a(object5);
                if (object3 == null) break block8;
                object5 = CommentViewModel.d(this.this$0);
                string2 = a.a.a();
                this.L$0 = object;
                this.L$1 = object3;
                this.label = n10;
                object2 = object5.f(string2, (RequestBody)object3, this);
                if (object2 == object4) {
                    return object4;
                }
                Object object6 = object2;
                object2 = object;
                object = object6;
            }
            object = ((BaseDto)object).getData();
            this.L$0 = object3;
            n9 = 0;
            object3 = null;
            this.L$1 = null;
            this.label = n8;
            object = object2.emit(object, this);
            if (object == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

