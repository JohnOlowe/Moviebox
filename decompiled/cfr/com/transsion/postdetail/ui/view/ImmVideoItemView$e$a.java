/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog$a;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;

public final class ImmVideoItemView$e$a
implements PostConfirmDialog$a {
    final /* synthetic */ ImmVideoItemView a;

    ImmVideoItemView$e$a(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public void a() {
        PostDetailViewModel postDetailViewModel;
        Object object = ImmVideoItemView.access$getData$p(this.a);
        if (object != null && (object = ((PostSubjectItem)object).getPostId()) != null && (postDetailViewModel = ImmVideoItemView.access$getVideoDetailModel$p(this.a)) != null) {
            postDetailViewModel.r((String)object);
        }
    }
}

