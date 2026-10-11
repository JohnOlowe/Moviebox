package com.transsion.usercenter.profile.see.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.see.adapter.a;
import com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileSeeStaffItem f69386a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69387b;

    public /* synthetic */ c(ProfileSeeStaffItem profileSeeStaffItem, BaseViewHolder baseViewHolder) {
        this.f69386a = profileSeeStaffItem;
        this.f69387b = baseViewHolder;
    }

    public final void onClick(View view) {
        a.c.B(this.f69386a, this.f69387b, view);
    }
}
