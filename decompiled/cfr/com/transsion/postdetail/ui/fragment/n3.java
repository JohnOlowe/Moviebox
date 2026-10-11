/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import kotlin.jvm.functions.Function1;

public final class n3
implements Function1 {
    public final /* synthetic */ PostRecommendFragment a;

    public /* synthetic */ n3(PostRecommendFragment postRecommendFragment) {
        this.a = postRecommendFragment;
    }

    public final Object invoke(Object object) {
        PostRecommendFragment postRecommendFragment = this.a;
        object = (PostSubjectBean)object;
        return PostRecommendFragment.R0(postRecommendFragment, (PostSubjectBean)object);
    }
}

