package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.adapter.p;
import java.util.List;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class y implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f66639a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f66640b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f66641c;

    public /* synthetic */ y(p pVar, List list, ShortTvVideoItemView shortTvVideoItemView) {
        this.f66639a = pVar;
        this.f66640b = list;
        this.f66641c = shortTvVideoItemView;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ShortTvVideoItemView.F(this.f66639a, this.f66640b, this.f66641c, baseQuickAdapter, view, i11);
    }
}
