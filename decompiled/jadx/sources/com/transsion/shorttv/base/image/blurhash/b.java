package com.transsion.shorttv.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.RequestBuilder;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestBuilder f64996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f64997b;

    public /* synthetic */ b(RequestBuilder requestBuilder, Function1 function1) {
        this.f64996a = requestBuilder;
        this.f64997b = function1;
    }

    public final Object invoke(Object obj) {
        return c.c(this.f64996a, this.f64997b, (BitmapDrawable) obj);
    }
}
