package com.transsion.usercenter.profile.see.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.see.adapter.a;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileSeeSubjectItem f69383a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a.b f69384b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69385c;

    public /* synthetic */ b(ProfileSeeSubjectItem profileSeeSubjectItem, a.b bVar, BaseViewHolder baseViewHolder) {
        this.f69383a = profileSeeSubjectItem;
        this.f69384b = bVar;
        this.f69385c = baseViewHolder;
    }

    public final void onClick(View view) {
        a.b.B(this.f69383a, this.f69384b, this.f69385c, view);
    }
}
