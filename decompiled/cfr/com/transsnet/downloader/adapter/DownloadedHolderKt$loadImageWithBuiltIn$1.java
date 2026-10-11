/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import com.transsion.baseui.R$mipmap;
import com.transsnet.downloader.adapter.i0;
import com.transsnet.downloader.adapter.j0;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadedHolderKt$loadImageWithBuiltIn$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ String $url;
    int label;

    DownloadedHolderKt$loadImageWithBuiltIn$1(Context context, String string2, ImageView imageView, Continuation continuation) {
        this.$context = context;
        this.$url = string2;
        this.$imageView = imageView;
        super(2, continuation);
    }

    public static /* synthetic */ void a(ImageView imageView) {
        DownloadedHolderKt$loadImageWithBuiltIn$1.h(imageView);
    }

    public static /* synthetic */ void d(ImageView imageView, Bitmap bitmap2) {
        DownloadedHolderKt$loadImageWithBuiltIn$1.g(imageView, bitmap2);
    }

    private static final void g(ImageView imageView, Bitmap bitmap2) {
        imageView.setImageBitmap(bitmap2);
    }

    private static final void h(ImageView imageView) {
        int n8 = R$mipmap.ic_default_video;
        imageView.setImageResource(n8);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$url;
        ImageView imageView = this.$imageView;
        object = new DownloadedHolderKt$loadImageWithBuiltIn$1(context, string2, imageView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadedHolderKt$loadImageWithBuiltIn$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadedHolderKt$loadImageWithBuiltIn$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$context;
            object = ((Context)object).getAssets();
            Object object2 = this.$url;
            object = ((AssetManager)object).open((String)object2);
            object2 = this.$imageView;
            Bitmap bitmap2 = BitmapFactory.decodeStream((InputStream)object);
            i0 i02 = new i0((ImageView)object2, bitmap2);
            try {
                ((View)object2).post(i02);
                Intrinsics.e(object);
            }
            catch (Exception exception) {
                object = this.$imageView;
                object2 = new j0((ImageView)object);
                ((View)object).post((Runnable)object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

