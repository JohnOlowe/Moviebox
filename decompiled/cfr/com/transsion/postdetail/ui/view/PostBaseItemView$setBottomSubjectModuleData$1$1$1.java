/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PostBaseItemView$setBottomSubjectModuleData$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ PostBaseItemView this$0;

    PostBaseItemView$setBottomSubjectModuleData$1$1$1(PostBaseItemView postBaseItemView, Bitmap bitmap2, Continuation continuation) {
        this.this$0 = postBaseItemView;
        this.$bitmap = bitmap2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostBaseItemView postBaseItemView = this.this$0;
        Bitmap bitmap2 = this.$bitmap;
        object = new PostBaseItemView$setBottomSubjectModuleData$1$1$1(postBaseItemView, bitmap2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostBaseItemView$setBottomSubjectModuleData$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostBaseItemView$setBottomSubjectModuleData$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.getViewBinding().o.d;
            Bitmap bitmap2 = this.$bitmap;
            ((AppCompatImageView)object).setImageBitmap(bitmap2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

