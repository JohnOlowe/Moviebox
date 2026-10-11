/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter$convert$1$1$1;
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

final class ShortTvOpCustomAdapter$convert$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ BannerData $item;
    int label;

    ShortTvOpCustomAdapter$convert$1(BannerData bannerData, ImageView imageView, Continuation continuation) {
        this.$item = bannerData;
        this.$imageView = imageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BannerData bannerData = this.$item;
        ImageView imageView = this.$imageView;
        object = new ShortTvOpCustomAdapter$convert$1(bannerData, imageView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvOpCustomAdapter$convert$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvOpCustomAdapter$convert$1)object).invokeSuspend(object2);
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
        object = this.$item.getImage();
        if (object == null) return Unit.a;
        if ((object = ((Image)object).getUrl()) == null) return Unit.a;
        ImageView imageView = this.$imageView;
        Object object3 = imageView.getContext();
        object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
        object = BitmapFactory.decodeStream((InputStream)object);
        object3 = y0.c();
        ShortTvOpCustomAdapter$convert$1$1$1 shortTvOpCustomAdapter$convert$1$1$1 = new ShortTvOpCustomAdapter$convert$1$1$1(imageView, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object3, shortTvOpCustomAdapter$convert$1$1$1, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

