/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import kotlin.jvm.functions.Function1;

public final class h5
implements Function1 {
    public final /* synthetic */ ShortTvVideoFragment a;

    public /* synthetic */ h5(ShortTvVideoFragment shortTvVideoFragment) {
        this.a = shortTvVideoFragment;
    }

    public final Object invoke(Object object) {
        ShortTvVideoFragment shortTvVideoFragment = this.a;
        object = (ShortTVRespData)object;
        return ShortTvVideoFragment.b0(shortTvVideoFragment, (ShortTVRespData)object);
    }
}

