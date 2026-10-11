package com.transsion.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.RequestBuilder;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestBuilder f52290a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f52291b;

    public /* synthetic */ b(RequestBuilder requestBuilder, Function1 function1) {
        this.f52290a = requestBuilder;
        this.f52291b = function1;
    }

    public final Object invoke(Object obj) {
        return c.c(this.f52290a, this.f52291b, (BitmapDrawable) obj);
    }
}
