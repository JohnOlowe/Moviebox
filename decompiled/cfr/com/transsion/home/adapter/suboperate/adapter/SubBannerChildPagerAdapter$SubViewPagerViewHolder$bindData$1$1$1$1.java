/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ SubBannerChildPagerAdapter$SubViewPagerViewHolder this$0;

    SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1(SubBannerChildPagerAdapter$SubViewPagerViewHolder subViewPagerViewHolder, Bitmap bitmap2, Continuation continuation) {
        this.this$0 = subViewPagerViewHolder;
        this.$bitmap = bitmap2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubBannerChildPagerAdapter$SubViewPagerViewHolder subViewPagerViewHolder = this.this$0;
        Bitmap bitmap2 = this.$bitmap;
        object = new SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1(subViewPagerViewHolder, bitmap2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.getImageView();
            Bitmap bitmap2 = this.$bitmap;
            ((ImageView)object).setImageBitmap(bitmap2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

