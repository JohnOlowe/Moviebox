/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.see.adapter.a$b;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ ProfileSeeSubjectItem a;
    public final /* synthetic */ a$b b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ b(ProfileSeeSubjectItem profileSeeSubjectItem, a$b a$b, BaseViewHolder baseViewHolder) {
        this.a = profileSeeSubjectItem;
        this.b = a$b;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        ProfileSeeSubjectItem profileSeeSubjectItem = this.a;
        a$b a$b = this.b;
        BaseViewHolder baseViewHolder = this.c;
        a$b.y(profileSeeSubjectItem, a$b, baseViewHolder, view);
    }
}

