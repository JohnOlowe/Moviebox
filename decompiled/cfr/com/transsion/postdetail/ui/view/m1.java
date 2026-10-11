/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.postdetail.ui.view.PostDetailSubjectView;

public final class m1
implements View.OnClickListener {
    public final /* synthetic */ PostDetailSubjectView a;

    public /* synthetic */ m1(PostDetailSubjectView postDetailSubjectView) {
        this.a = postDetailSubjectView;
    }

    public final void onClick(View view) {
        PostDetailSubjectView.i(this.a, view);
    }
}

