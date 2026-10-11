/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;

public final class e1
implements View.OnClickListener {
    public final /* synthetic */ PostAudioDetailFragment a;
    public final /* synthetic */ AppCompatImageView b;

    public /* synthetic */ e1(PostAudioDetailFragment postAudioDetailFragment, AppCompatImageView appCompatImageView) {
        this.a = postAudioDetailFragment;
        this.b = appCompatImageView;
    }

    public final void onClick(View view) {
        PostAudioDetailFragment postAudioDetailFragment = this.a;
        AppCompatImageView appCompatImageView = this.b;
        PostAudioDetailFragment.d1(postAudioDetailFragment, appCompatImageView, view);
    }
}

