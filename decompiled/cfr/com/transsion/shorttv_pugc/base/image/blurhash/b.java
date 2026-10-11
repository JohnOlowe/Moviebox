/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.RequestBuilder;
import com.transsion.shorttv_pugc.base.image.blurhash.c;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ RequestBuilder a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(RequestBuilder requestBuilder, Function1 function1) {
        this.a = requestBuilder;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        RequestBuilder requestBuilder = this.a;
        Function1 function1 = this.b;
        object = (BitmapDrawable)object;
        return c.a(requestBuilder, function1, (BitmapDrawable)object);
    }
}

