/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment;
import kotlin.jvm.functions.Function1;

public final class s
implements Function1 {
    public final /* synthetic */ ShortTVFavoriteFragment a;

    public /* synthetic */ s(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        this.a = shortTVFavoriteFragment;
    }

    public final Object invoke(Object object) {
        ShortTVFavoriteFragment shortTVFavoriteFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTVFavoriteFragment.F0(shortTVFavoriteFragment, (ShortTVRespData)object);
    }
}

