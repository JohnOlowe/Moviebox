/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment;
import kotlin.jvm.functions.Function1;

public final class p1
implements Function1 {
    public final /* synthetic */ PostDetailCommentsFragment a;

    public /* synthetic */ p1(PostDetailCommentsFragment postDetailCommentsFragment) {
        this.a = postDetailCommentsFragment;
    }

    public final Object invoke(Object object) {
        PostDetailCommentsFragment postDetailCommentsFragment = this.a;
        object = (CommentListBean)object;
        return PostDetailCommentsFragment.r0(postDetailCommentsFragment, (CommentListBean)object);
    }
}

