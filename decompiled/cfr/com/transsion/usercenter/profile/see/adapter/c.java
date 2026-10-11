/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.see.adapter.a$c;
import com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ ProfileSeeStaffItem a;
    public final /* synthetic */ BaseViewHolder b;

    public /* synthetic */ c(ProfileSeeStaffItem profileSeeStaffItem, BaseViewHolder baseViewHolder) {
        this.a = profileSeeStaffItem;
        this.b = baseViewHolder;
    }

    public final void onClick(View view) {
        ProfileSeeStaffItem profileSeeStaffItem = this.a;
        BaseViewHolder baseViewHolder = this.b;
        a$c.y(profileSeeStaffItem, baseViewHolder, view);
    }
}

