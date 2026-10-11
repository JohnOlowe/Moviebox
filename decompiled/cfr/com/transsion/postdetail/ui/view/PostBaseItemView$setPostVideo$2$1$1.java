/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import com.transsion.postdetail.ui.view.PostBaseItemView$setPostVideo$2$1$1$1;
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

final class PostBaseItemView$setPostVideo$2$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $coverUrl;
    int label;
    final /* synthetic */ PostBaseItemView this$0;

    PostBaseItemView$setPostVideo$2$1$1(PostBaseItemView postBaseItemView, String string2, Continuation continuation) {
        this.this$0 = postBaseItemView;
        this.$coverUrl = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostBaseItemView postBaseItemView = this.this$0;
        String string2 = this.$coverUrl;
        object = new PostBaseItemView$setPostVideo$2$1$1(postBaseItemView, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostBaseItemView$setPostVideo$2$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostBaseItemView$setPostVideo$2$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
        object = this.this$0.getContext();
        n8 = 0;
        if (object != null && (object = ((Context)object).getAssets()) != null) {
            object2 = this.$coverUrl;
            object = ((AssetManager)object).open((String)object2);
        } else {
            object = null;
        }
        object = BitmapFactory.decodeStream((InputStream)object);
        object2 = y0.c();
        PostBaseItemView postBaseItemView = this.this$0;
        PostBaseItemView$setPostVideo$2$1$1$1 postBaseItemView$setPostVideo$2$1$1$1 = new PostBaseItemView$setPostVideo$2$1$1$1(postBaseItemView, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object2, postBaseItemView$setPostVideo$2$1$1$1, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

