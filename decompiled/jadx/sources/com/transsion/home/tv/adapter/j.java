package com.transsion.home.tv.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.tv.bean.TvChannelItem;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f54678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TvChannelItem f54679b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f54680c;

    public /* synthetic */ j(k kVar, TvChannelItem tvChannelItem, BaseViewHolder baseViewHolder) {
        this.f54678a = kVar;
        this.f54679b = tvChannelItem;
        this.f54680c = baseViewHolder;
    }

    public final void onClick(View view) {
        k.A(this.f54678a, this.f54679b, this.f54680c, view);
    }
}
