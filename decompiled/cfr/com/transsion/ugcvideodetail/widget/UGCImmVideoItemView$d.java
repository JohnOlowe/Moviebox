/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.hepler.a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import qv.r;
import tv.h$a;
import tv.n;

public final class UGCImmVideoItemView$d
implements h$a {
    private final r a;
    final /* synthetic */ UGCImmVideoItemView b;

    UGCImmVideoItemView$d(UGCImmVideoItemView object) {
        this.b = object;
        this.a = object = UGCImmVideoItemView.access$getViewBinding$p((UGCImmVideoItemView)object);
    }

    public r a() {
        return this.a;
    }

    public UGCImmVideoDetailViewModel b() {
        return UGCImmVideoItemView.access$getDetailViewModel$p(this.b);
    }

    public void c(boolean bl) {
        this.b.setKeepScreenOn(bl);
    }

    public void d() {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = UGCImmVideoItemView.access$getFragment$p(this.b);
        if (uGCImmVideoDetailFragment != null) {
            uGCImmVideoDetailFragment.hideLoading();
        }
    }

    public n e() {
        return UGCImmVideoItemView.access$getSubtitleDelegate(this.b);
    }

    public a f() {
        return UGCImmVideoItemView.access$getDotLayer$p(this.b);
    }

    public UGCImmVideo getData() {
        return UGCImmVideoItemView.access$getData$p(this.b);
    }

    public String getLogTag() {
        return UGCImmVideoItemView.access$getTAG$p(this.b);
    }

    public g getOrPlayer() {
        return UGCImmVideoItemView.access$getOrPlayer$p(this.b);
    }

    public void showLoading() {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = UGCImmVideoItemView.access$getFragment$p(this.b);
        if (uGCImmVideoDetailFragment != null) {
            uGCImmVideoDetailFragment.startLoading();
        }
    }
}

