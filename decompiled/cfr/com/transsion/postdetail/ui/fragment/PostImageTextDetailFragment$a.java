/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.PostImageTextDetailFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PostImageTextDetailFragment$a {
    private PostImageTextDetailFragment$a() {
    }

    public /* synthetic */ PostImageTextDetailFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostImageTextDetailFragment a(String string2, boolean bl, String string3, PostSubjectItem object, String object2) {
        object = new PostImageTextDetailFragment();
        object2 = new Bundle();
        ((BaseBundle)object2).putString("id", string2);
        ((BaseBundle)object2).putBoolean("from_comment", bl);
        ((BaseBundle)object2).putString("rec_ops", string3);
        ((Fragment)object).setArguments((Bundle)object2);
        return object;
    }
}

