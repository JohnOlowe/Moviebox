/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.PostDetailHeaderView;

public final class b1
implements View.OnClickListener {
    public final /* synthetic */ PostDetailHeaderView a;

    public /* synthetic */ b1(PostDetailHeaderView postDetailHeaderView) {
        this.a = postDetailHeaderView;
    }

    public final void onClick(View view) {
        PostDetailHeaderView.i(this.a, view);
    }
}

