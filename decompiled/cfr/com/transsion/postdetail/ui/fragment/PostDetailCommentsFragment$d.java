/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment;
import java.io.Serializable;

public final class PostDetailCommentsFragment$d
implements CommentFragment$b {
    final /* synthetic */ PostDetailCommentsFragment a;

    PostDetailCommentsFragment$d(PostDetailCommentsFragment postDetailCommentsFragment) {
        this.a = postDetailCommentsFragment;
    }

    public void a(long l8) {
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        Serializable serializable = PostDetailCommentsFragment.A0(this.a);
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null && (serializable = ((Stat)serializable).getCommentCount()) != null && (l13 = (l12 = (l11 = ((Long)serializable).longValue()) - l8) == 0L ? 0 : (l12 < 0L ? -1 : 1)) == false) {
            return;
        }
        serializable = PostDetailCommentsFragment.A0(this.a);
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null) {
            Long l14 = l8;
            ((Stat)serializable).setCommentCount(l14);
        }
        if ((l10 = (l9 = l8 - (l11 = 0L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) == false) {
            PostDetailCommentsFragment.C0(this.a);
            PostDetailCommentsFragment postDetailCommentsFragment = this.a;
            PostDetailCommentsFragment.D0(postDetailCommentsFragment);
        } else {
            PostDetailCommentsFragment postDetailCommentsFragment = this.a;
            postDetailCommentsFragment.loadDefaultData();
        }
    }
}

