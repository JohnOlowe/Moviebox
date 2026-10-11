package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.bean.FilterItem;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilterItem f53608a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubFilterAdapter f53609b;

    public /* synthetic */ k(FilterItem filterItem, SubFilterAdapter subFilterAdapter) {
        this.f53608a = filterItem;
        this.f53609b = subFilterAdapter;
    }

    public final void onClick(View view) {
        SubFilterAdapter.D1(this.f53608a, this.f53609b, view);
    }
}
