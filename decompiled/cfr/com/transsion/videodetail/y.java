/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ y(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (VideoDetailPlayBean)object;
        return StreamDetailFragment.A0(streamDetailFragment, (VideoDetailPlayBean)object);
    }
}

