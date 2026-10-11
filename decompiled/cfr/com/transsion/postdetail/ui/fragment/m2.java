/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import kotlin.jvm.functions.Function1;

public final class m2
implements Function1 {
    public final /* synthetic */ PostDetailCommonFragment a;

    public /* synthetic */ m2(PostDetailCommonFragment postDetailCommonFragment) {
        this.a = postDetailCommonFragment;
    }

    public final Object invoke(Object object) {
        PostDetailCommonFragment postDetailCommonFragment = this.a;
        object = (PostSubjectItem)object;
        return PostDetailCommonFragment.v0(postDetailCommonFragment, (PostSubjectItem)object);
    }
}

