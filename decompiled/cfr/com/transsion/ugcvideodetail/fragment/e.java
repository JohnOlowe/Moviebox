/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;

public final class e
implements c0 {
    public final /* synthetic */ UGCImmVideoDetailFragment a;

    public /* synthetic */ e(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        this.a = uGCImmVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.a;
        object = (UGCImmVideo)object;
        UGCImmVideoDetailFragment.o0(uGCImmVideoDetailFragment, (UGCImmVideo)object);
    }
}

