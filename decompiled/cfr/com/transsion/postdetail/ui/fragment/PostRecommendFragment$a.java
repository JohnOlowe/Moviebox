/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PostRecommendFragment$a {
    private PostRecommendFragment$a() {
    }

    public /* synthetic */ PostRecommendFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostRecommendFragment a(String string2) {
        PostRecommendFragment postRecommendFragment = new PostRecommendFragment();
        Bundle bundle = new Bundle();
        bundle.putString("post_subject_id", string2);
        postRecommendFragment.setArguments(bundle);
        return postRecommendFragment;
    }
}

