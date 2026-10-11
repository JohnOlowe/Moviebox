/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import java.io.Serializable;

public final class ImmVideoItemView$f
implements CommentFragment$b {
    final /* synthetic */ ImmVideoItemView a;

    ImmVideoItemView$f(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public void a(long l8) {
        Serializable serializable = ImmVideoItemView.access$getData$p(this.a);
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null) {
            Long l9 = l8;
            ((Stat)serializable).setCommentCount(l9);
        }
        ImmVideoItemView.access$updateCommentCount(this.a, l8);
    }
}

