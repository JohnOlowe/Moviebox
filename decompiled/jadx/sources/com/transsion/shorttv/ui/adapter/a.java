package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.transsion.shorttv.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f65324a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTVBannerAdapter f65325b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f65326c;

    public /* synthetic */ a(BannerData bannerData, ShortTVBannerAdapter shortTVBannerAdapter, int i11) {
        this.f65324a = bannerData;
        this.f65325b = shortTVBannerAdapter;
        this.f65326c = i11;
    }

    public final void onClick(View view) {
        ShortTVBannerAdapter.i(this.f65324a, this.f65325b, this.f65326c, view);
    }
}
