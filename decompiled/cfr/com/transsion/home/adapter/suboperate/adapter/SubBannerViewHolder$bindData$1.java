/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder$bindData$1$1$1;
import com.transsion.home.bean.BannerData;
import com.transsion.moviedetailapi.bean.Image;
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

final class SubBannerViewHolder$bindData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BannerData $bannerData;
    int label;
    final /* synthetic */ SubBannerViewHolder this$0;

    SubBannerViewHolder$bindData$1(BannerData bannerData, SubBannerViewHolder subBannerViewHolder, Continuation continuation) {
        this.$bannerData = bannerData;
        this.this$0 = subBannerViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BannerData bannerData = this.$bannerData;
        SubBannerViewHolder subBannerViewHolder = this.this$0;
        object = new SubBannerViewHolder$bindData$1(bannerData, subBannerViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubBannerViewHolder$bindData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubBannerViewHolder$bindData$1)object).invokeSuspend(object2);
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
        object = this.$bannerData.getImage();
        if (object == null) return Unit.a;
        if ((object = ((Image)object).getUrl()) == null) return Unit.a;
        SubBannerViewHolder subBannerViewHolder = this.this$0;
        Object object3 = subBannerViewHolder.getImageView().getContext();
        object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
        object = BitmapFactory.decodeStream((InputStream)object);
        object3 = y0.c();
        SubBannerViewHolder$bindData$1$1$1 subBannerViewHolder$bindData$1$1$1 = new SubBannerViewHolder$bindData$1$1$1(subBannerViewHolder, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object3, subBannerViewHolder$bindData$1$1$1, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

