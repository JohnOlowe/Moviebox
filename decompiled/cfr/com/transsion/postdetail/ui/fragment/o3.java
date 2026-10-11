/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class o3
implements Function1 {
    public final /* synthetic */ PostRecommendFragment a;

    public /* synthetic */ o3(PostRecommendFragment postRecommendFragment) {
        this.a = postRecommendFragment;
    }

    public final Object invoke(Object object) {
        PostRecommendFragment postRecommendFragment = this.a;
        object = (AddToDownloadEvent)object;
        return PostRecommendFragment.P0(postRecommendFragment, (AddToDownloadEvent)object);
    }
}

