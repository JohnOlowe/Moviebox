package com.transsion.search_pugc.fragment.hot.adapter;

import android.view.View;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;

/* compiled from: source */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f64587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideo f64588b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f64589c;

    public /* synthetic */ f(g gVar, UGCVideo uGCVideo, int i11) {
        this.f64587a = gVar;
        this.f64588b = uGCVideo;
        this.f64589c = i11;
    }

    public final void onClick(View view) {
        g.D1(this.f64587a, this.f64588b, this.f64589c, view);
    }
}
