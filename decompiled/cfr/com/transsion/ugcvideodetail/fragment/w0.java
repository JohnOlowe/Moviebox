/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;

public final class w0
implements c0 {
    public final /* synthetic */ UGCVideoDetailFragment a;

    public /* synthetic */ w0(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        object = (UGCVideoDetailPlayBean)object;
        UGCVideoDetailFragment.Z0(uGCVideoDetailFragment, (UGCVideoDetailPlayBean)object);
    }
}

