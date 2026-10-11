/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class NewStyleRankContentAdapter$convert$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $item;
    final /* synthetic */ ShapeableImageView $this_apply;
    private /* synthetic */ Object L$0;
    int label;

    NewStyleRankContentAdapter$convert$1$1$1(Subject subject, ShapeableImageView shapeableImageView, Continuation continuation) {
        this.$item = subject;
        this.$this_apply = shapeableImageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$item;
        ShapeableImageView shapeableImageView = this.$this_apply;
        NewStyleRankContentAdapter$convert$1$1$1 newStyleRankContentAdapter$convert$1$1$1 = new NewStyleRankContentAdapter$convert$1$1$1(subject, shapeableImageView, continuation);
        newStyleRankContentAdapter$convert$1$1$1.L$0 = object;
        return newStyleRankContentAdapter$convert$1$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (NewStyleRankContentAdapter$convert$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NewStyleRankContentAdapter$convert$1$1$1)object).invokeSuspend(object2);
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
        Object object3 = this.$item.getCover();
        if (object3 == null) return Unit.a;
        if ((object3 = ((Cover)object3).getUrl()) == null) return Unit.a;
        Object object4 = this.$this_apply.getContext();
        if (object4 != null && (object4 = ((Context)object4).getAssets()) != null) {
            object3 = ((AssetManager)object4).open((String)object3);
        } else {
            n8 = 0;
            object3 = null;
        }
        object4 = BitmapFactory.decodeStream((InputStream)object3);
        this.L$0 = object3;
        this.label = n9;
        object = object.emit(object4, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

