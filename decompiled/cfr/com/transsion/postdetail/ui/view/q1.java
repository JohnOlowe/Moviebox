/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.PostListLoadMoreView;

public final class q1
implements View.OnClickListener {
    public final /* synthetic */ PostListLoadMoreView a;

    public /* synthetic */ q1(PostListLoadMoreView postListLoadMoreView) {
        this.a = postListLoadMoreView;
    }

    public final void onClick(View view) {
        PostListLoadMoreView.b(this.a, view);
    }
}

