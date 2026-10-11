package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.RequestBuilder;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestBuilder f65981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f65982b;

    public /* synthetic */ b(RequestBuilder requestBuilder, Function1 function1) {
        this.f65981a = requestBuilder;
        this.f65982b = function1;
    }

    public final Object invoke(Object obj) {
        return c.c(this.f65981a, this.f65982b, (BitmapDrawable) obj);
    }
}
