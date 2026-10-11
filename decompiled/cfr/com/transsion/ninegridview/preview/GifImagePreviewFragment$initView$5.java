/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewFragment;
import com.transsion.ninegridview.preview.GifImagePreviewFragment$initView$5$1$1$1;
import com.transsion.photoview.PhotoView;
import java.io.InputStream;
import kotlin.Result;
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

final class GifImagePreviewFragment$initView$5
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PhotoView $pv;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GifImagePreviewFragment this$0;

    GifImagePreviewFragment$initView$5(GifImagePreviewFragment gifImagePreviewFragment, PhotoView photoView, Continuation continuation) {
        this.this$0 = gifImagePreviewFragment;
        this.$pv = photoView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        GifImagePreviewFragment gifImagePreviewFragment = this.this$0;
        PhotoView photoView = this.$pv;
        GifImagePreviewFragment$initView$5 gifImagePreviewFragment$initView$5 = new GifImagePreviewFragment$initView$5(gifImagePreviewFragment, photoView, continuation);
        gifImagePreviewFragment$initView$5.L$0 = object;
        return gifImagePreviewFragment$initView$5;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GifImagePreviewFragment$initView$5)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GifImagePreviewFragment$initView$5)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block6: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = GifImagePreviewFragment.c0(this.this$0);
            if (object == null) return Unit.a;
            if ((object = ((Image)object).getUrl()) == null) return Unit.a;
            PhotoView photoView = this.$pv;
            try {
                Object object3 = Result.Companion;
                object3 = photoView.getContext();
                object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
                object = BitmapFactory.decodeStream((InputStream)object);
                object3 = y0.c();
                GifImagePreviewFragment$initView$5$1$1$1 gifImagePreviewFragment$initView$5$1$1$1 = new GifImagePreviewFragment$initView$5$1$1$1(photoView, (Bitmap)object, null);
                this.label = n9;
                object = i.g((CoroutineContext)object3, gifImagePreviewFragment$initView$5$1$1$1, this);
                if (object != object2) break block6;
                return object2;
            }
            catch (Throwable throwable2) {}
        }
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return Unit.a;
    }
}

