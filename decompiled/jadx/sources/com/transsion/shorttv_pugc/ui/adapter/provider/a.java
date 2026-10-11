package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvFavoriteProvider f66269a;

    public /* synthetic */ a(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        this.f66269a = shortTvFavoriteProvider;
    }

    public final Object invoke(Object obj) {
        return ShortTvFavoriteProvider.I(this.f66269a, (ShortTVRespData) obj);
    }
}
