/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ ShortTVFavoriteFragment a;

    public /* synthetic */ e(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        this.a = shortTVFavoriteFragment;
    }

    public final Object invoke(Object object) {
        ShortTVFavoriteFragment shortTVFavoriteFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTVFavoriteFragment.S0(shortTVFavoriteFragment, (ShortTVRespData)object);
    }
}

