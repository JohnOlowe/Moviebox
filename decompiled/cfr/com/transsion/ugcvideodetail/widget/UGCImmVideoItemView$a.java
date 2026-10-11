/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import com.transsnet.loginapi.ILoginApi;
import qv.r;
import tv.a$b;

public final class UGCImmVideoItemView$a
implements a$b {
    private final r a;
    final /* synthetic */ UGCImmVideoItemView b;

    UGCImmVideoItemView$a(UGCImmVideoItemView object) {
        this.b = object;
        this.a = object = UGCImmVideoItemView.access$getViewBinding$p((UGCImmVideoItemView)object);
    }

    public r a() {
        return this.a;
    }

    public UGCImmVideoDetailViewModel b() {
        return UGCImmVideoItemView.access$getDetailViewModel$p(this.b);
    }

    public UGCImmVideoDetailFragment c() {
        return UGCImmVideoItemView.access$getFragment$p(this.b);
    }

    public String d() {
        return UGCImmVideoItemView.access$getTrackId$p(this.b);
    }

    public String e() {
        return UGCImmVideoItemView.access$getPreviousPageVideoId$p(this.b);
    }

    public String f() {
        return UGCImmVideoItemView.access$getPreviousTrackId$p(this.b);
    }

    public boolean g() {
        return UGCImmVideoItemView.access$isDownloadImmediately$p(this.b);
    }

    public UGCImmVideo getData() {
        return UGCImmVideoItemView.access$getData$p(this.b);
    }

    public ILoginApi h() {
        return UGCImmVideoItemView.access$getLoginApi(this.b);
    }

    public void i(boolean bl) {
        UGCImmVideoItemView.access$setSubscriptionInitiatedByThisView$p(this.b, bl);
    }
}

