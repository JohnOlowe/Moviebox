/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ PostDetailVideoActivity a;

    public /* synthetic */ d(PostDetailVideoActivity postDetailVideoActivity) {
        this.a = postDetailVideoActivity;
    }

    public final Object invoke(Object object) {
        PostDetailVideoActivity postDetailVideoActivity = this.a;
        object = (PostSubjectItem)object;
        return PostDetailVideoActivity.F0(postDetailVideoActivity, (PostSubjectItem)object);
    }
}

