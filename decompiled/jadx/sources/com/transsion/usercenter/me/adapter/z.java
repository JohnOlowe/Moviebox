package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.loginapi.bean.UserInfo;

/* compiled from: source */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserInfo f69120a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69121b;

    public /* synthetic */ z(UserInfo userInfo, BaseViewHolder baseViewHolder) {
        this.f69120a = userInfo;
        this.f69121b = baseViewHolder;
    }

    public final void onClick(View view) {
        b0.G(this.f69120a, this.f69121b, view);
    }
}
