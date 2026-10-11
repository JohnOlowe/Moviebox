/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ShortTVDiscoverFragment a;

    public /* synthetic */ b(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public final Object invoke(Object object) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTVDiscoverFragment.m0(shortTVDiscoverFragment, (ShortTVRespData)object);
    }
}

