/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import retrofit2.HttpException;
import vg.a;
import vg.a$a;

final class PostDetailViewModel$getPostDetail$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    Object L$0;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$getPostDetail$1(PostDetailViewModel postDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = postDetailViewModel;
        this.$postId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostDetailViewModel postDetailViewModel = this.this$0;
        String string2 = this.$postId;
        object = new PostDetailViewModel$getPostDetail$1(postDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostDetailViewModel$getPostDetail$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailViewModel$getPostDetail$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        int n8;
        int n9;
        Object object3;
        block10: {
            block9: {
                block11: {
                    object3 = IntrinsicsKt.f();
                    n9 = this.label;
                    n8 = 1;
                    if (n9 != 0) {
                        if (n9 != n8) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object3 = (PostDetailViewModel)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block9;
                        }
                        finally {
                            break block10;
                        }
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    object2 = this.$postId;
                    try {
                        Object object4 = Result.Companion;
                        object4 = PostDetailViewModel.m((PostDetailViewModel)object);
                        Object object5 = a.a;
                        object5 = ((a$a)object5).a();
                        this.L$0 = object;
                        this.label = n8;
                        object2 = object4.a((String)object5, (String)object2, this);
                        if (object2 != object3) break block11;
                        return object3;
                    }
                    catch (Throwable throwable2) {}
                }
                object3 = object;
                object = object2;
            }
            object = (BaseDto)object;
            object3 = PostDetailViewModel.l((PostDetailViewModel)object3);
            object = ((BaseDto)object).getData();
            ((b0)object3).q(object);
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object3 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        n9 = object instanceof HttpException;
        if (n9 != 0 && (n9 = ((HttpException)(object = (HttpException)object)).code()) == (n8 = 404)) {
            object2 = ((PostDetailViewModel)object3).y();
            int n10 = ((HttpException)object).code();
            object = String.valueOf(n10);
            ((b0)object2).q(object);
        }
        object = PostDetailViewModel.l((PostDetailViewModel)object3);
        object3 = null;
        ((b0)object).q(null);
        return Unit.a;
    }
}

