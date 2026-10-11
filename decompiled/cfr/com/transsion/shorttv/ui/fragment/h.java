/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.functions.Function3;

public final class h
implements Function3 {
    public final /* synthetic */ ShortTVDiscoverFragment a;

    public /* synthetic */ h(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        object = (View)object;
        int n8 = (Integer)object2;
        object3 = (BannerData)object3;
        return ShortTVDiscoverFragment.s0(shortTVDiscoverFragment, (View)object, n8, (BannerData)object3);
    }
}

