package com.transsion.shorttv.subtitle.manager;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoSubtitleManagerImp f65300a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f65301b;

    public /* synthetic */ e(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Function1 function1) {
        this.f65300a = shortTvVideoSubtitleManagerImp;
        this.f65301b = function1;
    }

    public final Object invoke(Object obj) {
        return ShortTvVideoSubtitleManagerImp.o(this.f65300a, this.f65301b, ((Boolean) obj).booleanValue());
    }
}
