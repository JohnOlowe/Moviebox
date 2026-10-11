package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f53408a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BannerUGCAdapter f53409b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53410c;

    public /* synthetic */ a(BannerData bannerData, BannerUGCAdapter bannerUGCAdapter, int i11) {
        this.f53408a = bannerData;
        this.f53409b = bannerUGCAdapter;
        this.f53410c = i11;
    }

    public final void onClick(View view) {
        BannerUGCAdapter.i(this.f53408a, this.f53409b, this.f53410c, view);
    }
}
