/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ z(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (DubsInfo)object;
        return StreamDetailFragment.v0(streamDetailFragment, (DubsInfo)object);
    }
}

