/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import qv.r;
import tv.g$a;

public final class UGCImmVideoItemView$c
implements g$a {
    private final r a;
    private final int b;
    final /* synthetic */ UGCImmVideoItemView c;

    UGCImmVideoItemView$c(UGCImmVideoItemView uGCImmVideoItemView) {
        int n8;
        r r8;
        this.c = uGCImmVideoItemView;
        this.a = r8 = UGCImmVideoItemView.access$getViewBinding$p(uGCImmVideoItemView);
        this.b = n8 = UGCImmVideoItemView.access$getScreenWidth$p(uGCImmVideoItemView);
    }

    public r a() {
        return this.a;
    }

    public UGCImmVideoDetailViewModel b() {
        return UGCImmVideoItemView.access$getDetailViewModel$p(this.c);
    }

    public PagerLayoutManager c() {
        return UGCImmVideoItemView.access$getPagerLayoutManager$p(this.c);
    }

    public void d() {
        UGCImmVideoItemView.access$showSettingDialog(this.c);
    }

    public void e(boolean bl) {
        UGCImmVideoItemView.access$setControlVisible(this.c, bl);
    }

    public void f(long l8) {
        UGCImmVideoItemView.access$updateProgress(this.c, l8);
    }

    public void g() {
        UGCImmVideoItemView.access$playVideo(this.c);
    }

    public UGCImmVideo getData() {
        return UGCImmVideoItemView.access$getData$p(this.c);
    }

    public String getLogTag() {
        return UGCImmVideoItemView.access$getTAG$p(this.c);
    }

    public g getOrPlayer() {
        return UGCImmVideoItemView.access$getOrPlayer$p(this.c);
    }

    public void h(boolean bl) {
        UGCImmVideoItemView.access$setClickPause$p(this.c, bl);
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = UGCImmVideoItemView.access$getFragment$p(this.c);
        if (uGCImmVideoDetailFragment != null) {
            uGCImmVideoDetailFragment.b1(bl);
        }
    }

    public int i() {
        return this.b;
    }

    public boolean isLoading() {
        return UGCImmVideoItemView.access$isLoading$p(this.c);
    }
}

