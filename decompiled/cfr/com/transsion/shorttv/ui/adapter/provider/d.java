/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.ui.adapter.provider.ShortTvFavoriteProvider;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ShortTvFavoriteProvider a;

    public /* synthetic */ d(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        this.a = shortTvFavoriteProvider;
    }

    public final Object invoke(Object object) {
        ShortTvFavoriteProvider shortTvFavoriteProvider = this.a;
        object = (ShortTVRespData)object;
        return ShortTvFavoriteProvider.y(shortTvFavoriteProvider, (ShortTVRespData)object);
    }
}

