/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment;
import p6.d;

public final class f1
implements d {
    public final /* synthetic */ UGCVideo a;
    public final /* synthetic */ UGCVideoDialogInfoDialogFragment b;

    public /* synthetic */ f1(UGCVideo uGCVideo, UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment) {
        this.a = uGCVideo;
        this.b = uGCVideoDialogInfoDialogFragment;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideo uGCVideo = this.a;
        UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment = this.b;
        UGCVideoDialogInfoDialogFragment.u0(uGCVideo, uGCVideoDialogInfoDialogFragment, baseQuickAdapter, view, n8);
    }
}

