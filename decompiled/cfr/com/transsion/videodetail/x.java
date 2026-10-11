/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ x(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (VideoDetailMediaSource)object;
        return StreamDetailFragment.q0(streamDetailFragment, (VideoDetailMediaSource)object);
    }
}

