/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostDetailFragment;
import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

public final class r2
implements Function1 {
    public final /* synthetic */ PostDetailFragment a;

    public /* synthetic */ r2(PostDetailFragment postDetailFragment) {
        this.a = postDetailFragment;
    }

    public final Object invoke(Object object) {
        PostDetailFragment postDetailFragment = this.a;
        object = (LikeEvent)object;
        return PostDetailFragment.j0(postDetailFragment, (LikeEvent)object);
    }
}

