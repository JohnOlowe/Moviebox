/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class VerticalContentUGCAdapter$convert$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShapeableImageView $this_apply;
    final /* synthetic */ UGCVideo $ugcVideo;
    private /* synthetic */ Object L$0;
    int label;

    VerticalContentUGCAdapter$convert$1$1$1(UGCVideo uGCVideo, ShapeableImageView shapeableImageView, Continuation continuation) {
        this.$ugcVideo = uGCVideo;
        this.$this_apply = shapeableImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideo uGCVideo = this.$ugcVideo;
        ShapeableImageView shapeableImageView = this.$this_apply;
        VerticalContentUGCAdapter$convert$1$1$1 verticalContentUGCAdapter$convert$1$1$1 = new VerticalContentUGCAdapter$convert$1$1$1(uGCVideo, shapeableImageView, continuation);
        verticalContentUGCAdapter$convert$1$1$1.L$0 = object;
        return verticalContentUGCAdapter$convert$1$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (VerticalContentUGCAdapter$convert$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VerticalContentUGCAdapter$convert$1$1$1)object).invokeSuspend(object2);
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
                object2 = (InputStream)this.L$0;
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = (c)this.L$0;
        Object object3 = this.$ugcVideo.getCoverVertical();
        InputStream inputStream = null;
        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = this.$ugcVideo.getCover();
            if (object3 != null) {
                object3 = ((Cover)object3).getUrl();
            } else {
                n8 = 0;
                object3 = null;
            }
        }
        if (object3 == null) return Unit.a;
        Object object4 = this.$this_apply.getContext();
        if (object4 != null && (object4 = ((Context)object4).getAssets()) != null) {
            inputStream = ((AssetManager)object4).open((String)object3);
        }
        object3 = BitmapFactory.decodeStream(inputStream);
        this.L$0 = inputStream;
        this.label = n9;
        if ((object = object.emit(object3, this)) != object2) return Unit.a;
        return object2;
    }
}

