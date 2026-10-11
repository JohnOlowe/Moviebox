/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1;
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

final class SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $coverUrl;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubBannerChildPagerAdapter$SubViewPagerViewHolder this$0;

    SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1(String string2, SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder, Continuation continuation) {
        this.$coverUrl = string2;
        this.this$0 = subBannerChildPagerAdapter$SubViewPagerViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$coverUrl;
        SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder = this.this$0;
        SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1 subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1 = new SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1(string2, subBannerChildPagerAdapter$SubViewPagerViewHolder, continuation);
        subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1.L$0 = object;
        return subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block7: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block7;
            }
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.$coverUrl;
            if (object == null) return Unit.a;
            SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder = this.this$0;
            try {
                Object object3 = Result.Companion;
                object3 = subBannerChildPagerAdapter$SubViewPagerViewHolder.getImageView();
                object3 = ((View)object3).getContext();
                object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
                object3 = BitmapFactory.decodeStream((InputStream)object);
                if (object != null) {
                    ((InputStream)object).close();
                }
                object = y0.c();
                SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1 subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1 = new SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1(subBannerChildPagerAdapter$SubViewPagerViewHolder, (Bitmap)object3, null);
                this.label = n9;
                if ((object = i.g((CoroutineContext)object, subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1$1$1$1, this)) != object2) break block7;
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

