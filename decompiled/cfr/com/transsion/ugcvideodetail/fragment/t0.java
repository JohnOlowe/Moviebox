/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import kotlin.jvm.functions.Function1;

public final class t0
implements Function1 {
    public final /* synthetic */ UGCVideoDetailFragment a;

    public /* synthetic */ t0(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        object = (UGCVideoList)object;
        return UGCVideoDetailFragment.Y0(uGCVideoDetailFragment, (UGCVideoList)object);
    }
}

