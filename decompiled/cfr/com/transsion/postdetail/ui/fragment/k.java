/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ CommentFragment a;

    public /* synthetic */ k(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public final Object invoke(Object object) {
        CommentFragment commentFragment = this.a;
        object = (CommentListBean)object;
        return CommentFragment.a0(commentFragment, (CommentListBean)object);
    }
}

