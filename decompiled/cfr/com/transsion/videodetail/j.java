/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import androidx.lifecycle.c0;
import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videodetail.bean.VideoDetailStreamList;

public final class j
implements c0 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ j(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final void onChanged(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (VideoDetailStreamList)object;
        StreamDetailFragment.u0(streamDetailFragment, (VideoDetailStreamList)object);
    }
}

