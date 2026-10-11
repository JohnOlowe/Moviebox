/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import tv.e$b;

public final class UGCImmVideoItemView$b
implements e$b {
    final /* synthetic */ UGCImmVideoItemView a;

    UGCImmVideoItemView$b(UGCImmVideoItemView uGCImmVideoItemView) {
        this.a = uGCImmVideoItemView;
    }

    public void a(boolean bl) {
        UGCImmVideoItemView.access$setDownloadLoadingIconVisibility(this.a, bl);
    }

    public UGCImmVideoDetailViewModel b() {
        return UGCImmVideoItemView.access$getDetailViewModel$p(this.a);
    }

    public UGCImmVideoDetailFragment c() {
        return UGCImmVideoItemView.access$getFragment$p(this.a);
    }

    public String d() {
        return UGCImmVideoItemView.access$getTrackId$p(this.a);
    }

    public String e() {
        return UGCImmVideoItemView.access$getPreviousTrackId$p(this.a);
    }

    public UGCDownloadViewModel f() {
        return UGCImmVideoItemView.access$getDownloadViewModel$p(this.a);
    }

    public String g() {
        return UGCImmVideoItemView.access$getPreviousPageVideoId$p(this.a);
    }

    public UGCImmVideo getData() {
        return UGCImmVideoItemView.access$getData$p(this.a);
    }
}

