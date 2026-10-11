/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import java.io.Serializable;

public final class PostDetailCommonFragment$d
implements CommentFragment$b {
    final /* synthetic */ PostDetailCommonFragment a;

    PostDetailCommonFragment$d(PostDetailCommonFragment postDetailCommonFragment) {
        this.a = postDetailCommonFragment;
    }

    public void a(long l8) {
        long l9;
        long l10;
        long l11;
        Serializable serializable = this.a.getMPostDetailBean();
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null && (serializable = ((Stat)serializable).getCommentCount()) != null && (l11 = (l10 = (l9 = ((Long)serializable).longValue()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) == false) {
            return;
        }
        serializable = this.a.getMPostDetailBean();
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null) {
            Long l12 = l8;
            ((Stat)serializable).setCommentCount(l12);
        }
        PostDetailCommonFragment.B0(this.a);
    }
}

