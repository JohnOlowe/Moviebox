/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ CommentFragment a;

    public /* synthetic */ m(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public final Object invoke(Object object) {
        CommentFragment commentFragment = this.a;
        object = (CommentBean)object;
        return CommentFragment.g0(commentFragment, (CommentBean)object);
    }
}

