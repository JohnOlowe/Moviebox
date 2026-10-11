package com.transsion.shorttv.ui.adapter.provider;

import com.transsion.shorttv.bean.ShortTVRespData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvFavoriteProvider f65382a;

    public /* synthetic */ d(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        this.f65382a = shortTvFavoriteProvider;
    }

    public final Object invoke(Object obj) {
        return ShortTvFavoriteProvider.I(this.f65382a, (ShortTVRespData) obj);
    }
}
