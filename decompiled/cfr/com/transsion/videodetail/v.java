/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ v(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (ResourcesSeasonList)object;
        return StreamDetailFragment.G0(streamDetailFragment, (ResourcesSeasonList)object);
    }
}

