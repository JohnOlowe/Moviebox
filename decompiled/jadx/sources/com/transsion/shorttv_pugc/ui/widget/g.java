package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.bean.ShortTVItem;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTVItem f66599a;

    public /* synthetic */ g(ShortTVItem shortTVItem) {
        this.f66599a = shortTVItem;
    }

    public final void onClick(View view) {
        ShortTvAdView.b(this.f66599a, view);
    }
}
