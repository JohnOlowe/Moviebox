/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class PostRecommendFragmentViewModel$getImmVideoList$1$1$a
implements c {
    final /* synthetic */ PostRecommendFragmentViewModel a;

    PostRecommendFragmentViewModel$getImmVideoList$1$1$a(PostRecommendFragmentViewModel postRecommendFragmentViewModel) {
        this.a = postRecommendFragmentViewModel;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation continuation) {
        PostRecommendFragmentViewModel.d(this.a).n(postSubjectBean);
        return Unit.a;
    }
}

