/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;

public final class d
implements c0 {
    public final /* synthetic */ UGCImmVideoDetailFragment a;

    public /* synthetic */ d(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        this.a = uGCImmVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.a;
        object = (UGCVideoDetailPlayBean)object;
        UGCImmVideoDetailFragment.u0(uGCImmVideoDetailFragment, (UGCVideoDetailPlayBean)object);
    }
}

