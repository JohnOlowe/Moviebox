package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f53421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VerticalContentUGCAdapter f53422b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53423c;

    public /* synthetic */ h(UGCVideo uGCVideo, VerticalContentUGCAdapter verticalContentUGCAdapter, int i11) {
        this.f53421a = uGCVideo;
        this.f53422b = verticalContentUGCAdapter;
        this.f53423c = i11;
    }

    public final void onClick(View view) {
        VerticalContentUGCAdapter.D1(this.f53421a, this.f53422b, this.f53423c, view);
    }
}
