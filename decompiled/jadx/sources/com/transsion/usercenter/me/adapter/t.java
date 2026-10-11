package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.profile.bean.MineNovelItem;

/* compiled from: source */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MineNovelItem f69103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f69104b;

    public /* synthetic */ t(MineNovelItem mineNovelItem, int i11) {
        this.f69103a = mineNovelItem;
        this.f69104b = i11;
    }

    public final void onClick(View view) {
        u.D(this.f69103a, this.f69104b, view);
    }
}
