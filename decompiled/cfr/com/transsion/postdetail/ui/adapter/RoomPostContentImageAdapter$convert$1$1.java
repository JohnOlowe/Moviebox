/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter$convert$1$1$1$1;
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

final class RoomPostContentImageAdapter$convert$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Image $item;
    final /* synthetic */ ShapeableImageView $ivCover;
    int label;

    RoomPostContentImageAdapter$convert$1$1(Image image, ShapeableImageView shapeableImageView, Continuation continuation) {
        this.$item = image;
        this.$ivCover = shapeableImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Image image = this.$item;
        ShapeableImageView shapeableImageView = this.$ivCover;
        object = new RoomPostContentImageAdapter$convert$1$1(image, shapeableImageView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostContentImageAdapter$convert$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostContentImageAdapter$convert$1$1)object).invokeSuspend(object2);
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
        object = this.$item.getUrl();
        if (object == null) return Unit.a;
        ShapeableImageView shapeableImageView = this.$ivCover;
        Object object3 = shapeableImageView.getContext();
        object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
        object = BitmapFactory.decodeStream((InputStream)object);
        object3 = y0.c();
        RoomPostContentImageAdapter$convert$1$1$1$1 roomPostContentImageAdapter$convert$1$1$1$1 = new RoomPostContentImageAdapter$convert$1$1$1$1(shapeableImageView, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object3, roomPostContentImageAdapter$convert$1$1$1$1, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

