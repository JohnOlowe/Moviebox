/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ ShortTVFavoriteFragment a;

    public /* synthetic */ p(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        this.a = shortTVFavoriteFragment;
    }

    public final Object invoke(Object object) {
        ShortTVFavoriteFragment shortTVFavoriteFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTVFavoriteFragment.I0(shortTVFavoriteFragment, (ShortTVRespData)object);
    }
}

