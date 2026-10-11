/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.PostDetailFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PostDetailFragment$a {
    private PostDetailFragment$a() {
    }

    public /* synthetic */ PostDetailFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostDetailFragment a(String string2, boolean bl, String string3, PostSubjectItem postSubjectItem, String string4, String string5) {
        PostDetailFragment postDetailFragment = new PostDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", string2);
        bundle.putString("comment_id", string4);
        bundle.putBoolean("from_comment", bl);
        bundle.putString("rec_ops", string3);
        bundle.putString("page_from", string5);
        bundle.putSerializable("item_object", postSubjectItem);
        postDetailFragment.setArguments(bundle);
        return postDetailFragment;
    }
}

