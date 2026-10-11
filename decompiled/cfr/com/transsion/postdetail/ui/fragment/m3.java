/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.PostDetailFragment;
import kotlin.jvm.functions.Function1;

public final class m3
implements Function1 {
    public final /* synthetic */ PostDetailFragment a;

    public /* synthetic */ m3(PostDetailFragment postDetailFragment) {
        this.a = postDetailFragment;
    }

    public final Object invoke(Object object) {
        PostDetailFragment postDetailFragment = this.a;
        object = (PostSubjectItem)object;
        return PostDetailFragment.p0(postDetailFragment, (PostSubjectItem)object);
    }
}

