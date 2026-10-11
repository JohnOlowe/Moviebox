/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

public final class a2
implements Function1 {
    public final /* synthetic */ PostDetailCommonFragment a;

    public /* synthetic */ a2(PostDetailCommonFragment postDetailCommonFragment) {
        this.a = postDetailCommonFragment;
    }

    public final Object invoke(Object object) {
        PostDetailCommonFragment postDetailCommonFragment = this.a;
        object = (LikeEvent)object;
        return PostDetailCommonFragment.w0(postDetailCommonFragment, (LikeEvent)object);
    }
}

