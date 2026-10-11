/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ ShortTVDiscoverFragment a;

    public /* synthetic */ q(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public final Object invoke(Object object) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        object = (OperatingResp)object;
        return ShortTVDiscoverFragment.q0(shortTVDiscoverFragment, (OperatingResp)object);
    }
}

