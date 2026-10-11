/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BitmapUtils$loadImageWithRetry$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    BitmapUtils$loadImageWithRetry$2(Context context, String string2, Continuation continuation) {
        this.$context = context;
        this.$url = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$url;
        object = new BitmapUtils$loadImageWithRetry$2(context, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BitmapUtils$loadImageWithRetry$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BitmapUtils$loadImageWithRetry$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = Glide.with(this.$context).asBitmap();
            Object object2 = this.$url;
            object = ((RequestBuilder)object).load((String)object2);
            object2 = DiskCacheStrategy.ALL;
            return ((RequestBuilder)((BaseRequestOptions)object).diskCacheStrategy((DiskCacheStrategy)object2)).submit().get();
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

