/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ ShortTVDiscoverFragment a;

    public /* synthetic */ i(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public final Object invoke(Object object) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTVDiscoverFragment.k0(shortTVDiscoverFragment, (ShortTVRespData)object);
    }
}

