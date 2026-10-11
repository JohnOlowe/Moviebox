/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubFilterAdapter;
import com.transsion.home.bean.FilterItem;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ FilterItem a;
    public final /* synthetic */ SubFilterAdapter b;

    public /* synthetic */ k(FilterItem filterItem, SubFilterAdapter subFilterAdapter) {
        this.a = filterItem;
        this.b = subFilterAdapter;
    }

    public final void onClick(View view) {
        FilterItem filterItem = this.a;
        SubFilterAdapter subFilterAdapter = this.b;
        SubFilterAdapter.B1(filterItem, subFilterAdapter, view);
    }
}

