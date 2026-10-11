/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import oh.a;

final class SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $resource;
    int label;
    final /* synthetic */ SubBannerADViewHolder this$0;

    SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1(Bitmap bitmap2, SubBannerADViewHolder subBannerADViewHolder, Continuation continuation) {
        this.$resource = bitmap2;
        this.this$0 = subBannerADViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Bitmap bitmap2 = this.$resource;
        SubBannerADViewHolder subBannerADViewHolder = this.this$0;
        object = new SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1(bitmap2, subBannerADViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$resource;
            n8 = 6;
            int n10 = a.b((Bitmap)object, 0, 0, n8, null);
            a2 a22 = y0.c();
            SubBannerADViewHolder subBannerADViewHolder = this.this$0;
            SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1 subBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1 = new SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1(subBannerADViewHolder, n10, null);
            this.label = n9;
            object = i.g(a22, subBannerADViewHolder$renderHiADMask$1$onResourceReady$1$1, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

