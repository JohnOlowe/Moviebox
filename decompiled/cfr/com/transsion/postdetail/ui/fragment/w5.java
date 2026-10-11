/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.postdetail.ui.fragment.VideoFragment;

public final class w5
implements View.OnClickListener {
    public final /* synthetic */ VideoFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ w5(VideoFragment videoFragment, DefaultView defaultView) {
        this.a = videoFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        VideoFragment videoFragment = this.a;
        DefaultView defaultView = this.b;
        VideoFragment.f0(videoFragment, defaultView, view);
    }
}

