/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;

public final class f
implements c0 {
    public final /* synthetic */ UGCImmVideoDetailFragment a;

    public /* synthetic */ f(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        this.a = uGCImmVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.a;
        object = (UGCImmVideoContent)object;
        UGCImmVideoDetailFragment.n0(uGCImmVideoDetailFragment, (UGCImmVideoContent)object);
    }
}

