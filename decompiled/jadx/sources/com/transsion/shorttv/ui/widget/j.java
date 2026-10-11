package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.bean.ShortTVItem;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTVItem f65790a;

    public /* synthetic */ j(ShortTVItem shortTVItem) {
        this.f65790a = shortTVItem;
    }

    public final void onClick(View view) {
        ShortTvAdView.b(this.f65790a, view);
    }
}
