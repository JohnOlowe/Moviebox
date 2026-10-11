package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f53411a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MovieRankUGCAdapter f53412b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53413c;

    public /* synthetic */ b(UGCVideo uGCVideo, MovieRankUGCAdapter movieRankUGCAdapter, int i11) {
        this.f53411a = uGCVideo;
        this.f53412b = movieRankUGCAdapter;
        this.f53413c = i11;
    }

    public final void onClick(View view) {
        MovieRankUGCAdapter.D1(this.f53411a, this.f53412b, this.f53413c, view);
    }
}
