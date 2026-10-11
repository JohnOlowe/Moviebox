/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;

public final class x0
implements c0 {
    public final /* synthetic */ UGCVideoDetailFragment a;

    public /* synthetic */ x0(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        object = (UGCVideo)object;
        UGCVideoDetailFragment.b1(uGCVideoDetailFragment, (UGCVideo)object);
    }
}

