/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubHorizontalViewPagerAdapter$onBindViewHolder$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ SubHorizontalViewPagerAdapter$a $holder;
    int label;

    SubHorizontalViewPagerAdapter$onBindViewHolder$1$1$1(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, Bitmap bitmap2, Continuation continuation) {
        this.$holder = subHorizontalViewPagerAdapter$a;
        this.$bitmap = bitmap2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a = this.$holder;
        Bitmap bitmap2 = this.$bitmap;
        object = new SubHorizontalViewPagerAdapter$onBindViewHolder$1$1$1(subHorizontalViewPagerAdapter$a, bitmap2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubHorizontalViewPagerAdapter$onBindViewHolder$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubHorizontalViewPagerAdapter$onBindViewHolder$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$holder.getImageView();
            Bitmap bitmap2 = this.$bitmap;
            ((ImageView)object).setImageBitmap(bitmap2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

