/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import com.transsion.postdetail.ui.view.PostBaseItemView$setBottomSubjectModuleData$1$1$1;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class PostBaseItemView$setBottomSubjectModuleData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PostSubjectItem $item;
    int label;
    final /* synthetic */ PostBaseItemView this$0;

    PostBaseItemView$setBottomSubjectModuleData$1(PostSubjectItem postSubjectItem, PostBaseItemView postBaseItemView, Continuation continuation) {
        this.$item = postSubjectItem;
        this.this$0 = postBaseItemView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostSubjectItem postSubjectItem = this.$item;
        PostBaseItemView postBaseItemView = this.this$0;
        object = new PostBaseItemView$setBottomSubjectModuleData$1(postSubjectItem, postBaseItemView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostBaseItemView$setBottomSubjectModuleData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostBaseItemView$setBottomSubjectModuleData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$item.getSubject();
        if (object == null) return Unit.a;
        if ((object = ((Subject)object).getCover()) == null) return Unit.a;
        if ((object = ((Cover)object).getUrl()) == null) return Unit.a;
        PostBaseItemView postBaseItemView = this.this$0;
        Object object3 = postBaseItemView.getContext();
        object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
        object = BitmapFactory.decodeStream((InputStream)object);
        object3 = y0.c();
        PostBaseItemView$setBottomSubjectModuleData$1$1$1 postBaseItemView$setBottomSubjectModuleData$1$1$1 = new PostBaseItemView$setBottomSubjectModuleData$1$1$1(postBaseItemView, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object3, postBaseItemView$setBottomSubjectModuleData$1$1$1, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

