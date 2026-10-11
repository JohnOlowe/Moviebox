package com.transsion.home.adapter.preferences;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.HomePreferencesContentItem;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f53534a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesContentItem f53535b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53536c;

    public /* synthetic */ a(b bVar, HomePreferencesContentItem homePreferencesContentItem, BaseViewHolder baseViewHolder) {
        this.f53534a = bVar;
        this.f53535b = homePreferencesContentItem;
        this.f53536c = baseViewHolder;
    }

    public final void onClick(View view) {
        b.E1(this.f53534a, this.f53535b, this.f53536c, view);
    }
}
