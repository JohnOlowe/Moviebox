/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.RequestBuilder;
import com.transsion.shorttv_pugc.base.image.blurhash.BlurHash;
import com.transsion.shorttv_pugc.base.image.blurhash.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public abstract class c {
    public static /* synthetic */ Unit a(RequestBuilder requestBuilder, Function1 function1, BitmapDrawable bitmapDrawable) {
        return c.c(requestBuilder, function1, bitmapDrawable);
    }

    public static final void b(RequestBuilder requestBuilder, String string2, int n8, int n9, BlurHash blurHash, Function1 function1) {
        Intrinsics.h(requestBuilder, "<this>");
        Intrinsics.h(string2, "blurString");
        Intrinsics.h(blurHash, "blurHash");
        Object object = "response";
        Intrinsics.h(function1, (String)object);
        if (n8 != 0 && n9 != 0) {
            object = new b(requestBuilder, function1);
            blurHash.f(string2, n8, n9, (Function1)object);
        }
    }

    private static final Unit c(RequestBuilder requestBuilder, Function1 function1, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "drawable");
        requestBuilder.placeholder(bitmapDrawable);
        function1.invoke(requestBuilder);
        return Unit.a;
    }
}

