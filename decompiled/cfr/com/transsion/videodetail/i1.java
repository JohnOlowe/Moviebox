/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.videodetail.VideoEpisodeFragment;
import com.transsion.videodetail.adapter.b;
import p6.d;

public final class i1
implements d {
    public final /* synthetic */ VideoEpisodeFragment a;
    public final /* synthetic */ b b;

    public /* synthetic */ i1(VideoEpisodeFragment videoEpisodeFragment, b b9) {
        this.a = videoEpisodeFragment;
        this.b = b9;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoEpisodeFragment videoEpisodeFragment = this.a;
        b b9 = this.b;
        VideoEpisodeFragment.o0(videoEpisodeFragment, b9, baseQuickAdapter, view, n8);
    }
}

