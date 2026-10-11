/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.lifecycle.c0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment;

public final class f0
implements c0 {
    public final /* synthetic */ UGCLocalVideoDetailFragment a;

    public /* synthetic */ f0(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        this.a = uGCLocalVideoDetailFragment;
    }

    public final void onChanged(Object object) {
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment = this.a;
        object = (DownloadBean)object;
        UGCLocalVideoDetailFragment.W0(uGCLocalVideoDetailFragment, (DownloadBean)object);
    }
}

