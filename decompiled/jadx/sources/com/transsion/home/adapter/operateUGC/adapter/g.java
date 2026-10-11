package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f53418a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCOptFeedsListAdapter f53419b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53420c;

    public /* synthetic */ g(UGCVideo uGCVideo, UGCOptFeedsListAdapter uGCOptFeedsListAdapter, int i11) {
        this.f53418a = uGCVideo;
        this.f53419b = uGCOptFeedsListAdapter;
        this.f53420c = i11;
    }

    public final void onClick(View view) {
        UGCOptFeedsListAdapter.E1(this.f53418a, this.f53419b, this.f53420c, view);
    }
}
