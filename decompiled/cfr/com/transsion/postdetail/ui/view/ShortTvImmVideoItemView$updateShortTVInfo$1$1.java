/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class ShortTvImmVideoItemView$updateShortTVInfo$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvImmVideoItemView this$0;

    ShortTvImmVideoItemView$updateShortTVInfo$1$1(ShortTvImmVideoItemView shortTvImmVideoItemView, Continuation continuation) {
        this.this$0 = shortTvImmVideoItemView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvImmVideoItemView shortTvImmVideoItemView = this.this$0;
        ShortTvImmVideoItemView$updateShortTVInfo$1$1 shortTvImmVideoItemView$updateShortTVInfo$1$1 = new ShortTvImmVideoItemView$updateShortTVInfo$1$1(shortTvImmVideoItemView, continuation);
        shortTvImmVideoItemView$updateShortTVInfo$1$1.L$0 = object;
        return shortTvImmVideoItemView$updateShortTVInfo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvImmVideoItemView$updateShortTVInfo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvImmVideoItemView$updateShortTVInfo$1$1)object).invokeSuspend(object2);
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
        Object object3 = ShortTvImmVideoItemView.access$getData$p(this.this$0);
        if (object3 == null) return Unit.a;
        if ((object3 = ((Subject)object3).getCover()) == null) return Unit.a;
        if ((object3 = ((Cover)object3).getUrl()) == null) return Unit.a;
        Object object4 = ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.this$0).f.getContext();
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

