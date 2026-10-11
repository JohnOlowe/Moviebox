/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PostAudioDetailFragment$a {
    private PostAudioDetailFragment$a() {
    }

    public /* synthetic */ PostAudioDetailFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PostAudioDetailFragment a(String string2, boolean bl, String string3, PostSubjectItem object) {
        object = new PostAudioDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", string2);
        bundle.putBoolean("from_comment", bl);
        bundle.putString("rec_ops", string3);
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

