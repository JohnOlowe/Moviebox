/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$b;
import kotlin.jvm.functions.Function1;

public final class s0
implements Function1 {
    public final /* synthetic */ UGCVideoDetailFragment a;

    public /* synthetic */ s0(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.a;
        object = (UGCVideoDetailViewModel$b)object;
        return UGCVideoDetailFragment.d1(uGCVideoDetailFragment, (UGCVideoDetailViewModel$b)object);
    }
}

