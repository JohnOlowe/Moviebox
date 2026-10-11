/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment;
import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

public final class o1
implements Function1 {
    public final /* synthetic */ PostDetailCommentsFragment a;

    public /* synthetic */ o1(PostDetailCommentsFragment postDetailCommentsFragment) {
        this.a = postDetailCommentsFragment;
    }

    public final Object invoke(Object object) {
        PostDetailCommentsFragment postDetailCommentsFragment = this.a;
        object = (LikeEvent)object;
        return PostDetailCommentsFragment.v0(postDetailCommentsFragment, (LikeEvent)object);
    }
}

