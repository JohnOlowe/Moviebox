/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment;
import kotlin.jvm.functions.Function1;

public final class n0
implements Function1 {
    public final /* synthetic */ UGCVideoDetailForYouFragment a;

    public /* synthetic */ n0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        this.a = uGCVideoDetailForYouFragment;
    }

    public final Object invoke(Object object) {
        UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment = this.a;
        object = (UGCContentList)object;
        return UGCVideoDetailForYouFragment.k0(uGCVideoDetailForYouFragment, (UGCContentList)object);
    }
}

