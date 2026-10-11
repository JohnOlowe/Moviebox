/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.activity.PostDetailActivity;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ PostDetailActivity a;

    public /* synthetic */ b(PostDetailActivity postDetailActivity) {
        this.a = postDetailActivity;
    }

    public final Object invoke(Object object) {
        PostDetailActivity postDetailActivity = this.a;
        object = (PostSubjectItem)object;
        return PostDetailActivity.F0(postDetailActivity, (PostSubjectItem)object);
    }
}

