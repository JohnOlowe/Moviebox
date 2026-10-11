/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;

public final class d1
implements AppBarLayout$g {
    public final /* synthetic */ float a;
    public final /* synthetic */ PostAudioDetailFragment b;

    public /* synthetic */ d1(float f9, PostAudioDetailFragment postAudioDetailFragment) {
        this.a = f9;
        this.b = postAudioDetailFragment;
    }

    public final void onOffsetChanged(AppBarLayout appBarLayout, int n8) {
        float f9 = this.a;
        PostAudioDetailFragment postAudioDetailFragment = this.b;
        PostAudioDetailFragment.f1(f9, postAudioDetailFragment, appBarLayout, n8);
    }
}

