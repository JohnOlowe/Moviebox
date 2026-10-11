package com.transsion.ugcvideodetail.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class f1 implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f68350a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideoDialogInfoDialogFragment f68351b;

    public /* synthetic */ f1(UGCVideo uGCVideo, UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment) {
        this.f68350a = uGCVideo;
        this.f68351b = uGCVideoDialogInfoDialogFragment;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideoDialogInfoDialogFragment.H0(this.f68350a, this.f68351b, baseQuickAdapter, view, i11);
    }
}
