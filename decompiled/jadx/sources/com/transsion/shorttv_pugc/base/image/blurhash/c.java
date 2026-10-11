package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.RequestBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class c {
    public static final void b(RequestBuilder requestBuilder, String str, int i11, int i12, BlurHash blurHash, Function1 function1) {
        Intrinsics.h(requestBuilder, "<this>");
        Intrinsics.h(str, "blurString");
        Intrinsics.h(blurHash, "blurHash");
        Intrinsics.h(function1, "response");
        if (i11 != 0 && i12 != 0) {
            blurHash.f(str, i11, i12, new b(requestBuilder, function1));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c(RequestBuilder requestBuilder, Function1 function1, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "drawable");
        requestBuilder.placeholder((Drawable) bitmapDrawable);
        function1.invoke(requestBuilder);
        return Unit.f74408a;
    }
}
