/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;

public final class y0
implements c0 {
    public final /* synthetic */ UGCVideoDetailFragment a;

    public /* synthetic */ y0(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        object = (UGCVideoPlayInfo)object;
        UGCVideoDetailFragment.X0(uGCVideoDetailFragment, (UGCVideoPlayInfo)object);
    }
}

