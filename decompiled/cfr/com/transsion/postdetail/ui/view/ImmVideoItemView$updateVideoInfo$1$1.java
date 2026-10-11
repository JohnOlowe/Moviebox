/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class ImmVideoItemView$updateVideoInfo$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PostSubjectItem $item;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ImmVideoItemView this$0;

    ImmVideoItemView$updateVideoInfo$1$1(PostSubjectItem postSubjectItem, ImmVideoItemView immVideoItemView, Continuation continuation) {
        this.$item = postSubjectItem;
        this.this$0 = immVideoItemView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostSubjectItem postSubjectItem = this.$item;
        ImmVideoItemView immVideoItemView = this.this$0;
        ImmVideoItemView$updateVideoInfo$1$1 immVideoItemView$updateVideoInfo$1$1 = new ImmVideoItemView$updateVideoInfo$1$1(postSubjectItem, immVideoItemView, continuation);
        immVideoItemView$updateVideoInfo$1$1.L$0 = object;
        return immVideoItemView$updateVideoInfo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ImmVideoItemView$updateVideoInfo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ImmVideoItemView$updateVideoInfo$1$1)object).invokeSuspend(object2);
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
        Object object3 = this.$item.getMedia();
        if (object3 == null) return Unit.a;
        if ((object3 = ((Media)object3).getFirstFrame()) == null) return Unit.a;
        if ((object3 = ((FirstFrame)object3).getUrl()) == null) return Unit.a;
        Object object4 = ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.this$0).i.getContext();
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

