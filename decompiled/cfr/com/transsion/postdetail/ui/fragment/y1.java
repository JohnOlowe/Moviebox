/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class y1
implements Function1 {
    public final /* synthetic */ PostDetailCommonFragment a;

    public /* synthetic */ y1(PostDetailCommonFragment postDetailCommonFragment) {
        this.a = postDetailCommonFragment;
    }

    public final Object invoke(Object object) {
        PostDetailCommonFragment postDetailCommonFragment = this.a;
        object = (AddToDownloadEvent)object;
        return PostDetailCommonFragment.r0(postDetailCommonFragment, (AddToDownloadEvent)object);
    }
}

