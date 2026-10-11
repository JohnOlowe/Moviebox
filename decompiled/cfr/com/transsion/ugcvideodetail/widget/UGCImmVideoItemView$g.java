/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import qv.r;
import tv.n$a;

public final class UGCImmVideoItemView$g
implements n$a {
    private final r a;
    final /* synthetic */ UGCImmVideoItemView b;

    UGCImmVideoItemView$g(UGCImmVideoItemView object) {
        this.b = object;
        this.a = object = UGCImmVideoItemView.access$getViewBinding$p((UGCImmVideoItemView)object);
    }

    public r a() {
        return this.a;
    }

    public a b() {
        return UGCImmVideoItemView.access$getSubtitleViewModel$p(this.b);
    }

    public UGCImmVideoDetailFragment c() {
        return UGCImmVideoItemView.access$getFragment$p(this.b);
    }

    public UGCImmVideo getData() {
        return UGCImmVideoItemView.access$getData$p(this.b);
    }

    public String getLogTag() {
        return UGCImmVideoItemView.access$getTAG$p(this.b);
    }
}

