/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import kotlin.jvm.functions.Function0;

public final class z5
implements Function0 {
    public final /* synthetic */ ImmVideoNoNetworkView a;
    public final /* synthetic */ VideoFragment b;

    public /* synthetic */ z5(ImmVideoNoNetworkView immVideoNoNetworkView, VideoFragment videoFragment) {
        this.a = immVideoNoNetworkView;
        this.b = videoFragment;
    }

    public final Object invoke() {
        ImmVideoNoNetworkView immVideoNoNetworkView = this.a;
        VideoFragment videoFragment = this.b;
        return VideoFragment.c0(immVideoNoNetworkView, videoFragment);
    }
}

