/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.photoview.PhotoView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class GifImagePreviewFragment$initView$5$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ PhotoView $pv;
    int label;

    GifImagePreviewFragment$initView$5$1$1$1(PhotoView photoView, Bitmap bitmap2, Continuation continuation) {
        this.$pv = photoView;
        this.$bitmap = bitmap2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PhotoView photoView = this.$pv;
        Bitmap bitmap2 = this.$bitmap;
        object = new GifImagePreviewFragment$initView$5$1$1$1(photoView, bitmap2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GifImagePreviewFragment$initView$5$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GifImagePreviewFragment$initView$5$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$pv;
            Bitmap bitmap2 = this.$bitmap;
            ((AppCompatImageView)object).setImageBitmap(bitmap2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

