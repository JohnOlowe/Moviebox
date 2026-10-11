/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.me.adapter.b0;
import com.transsnet.loginapi.bean.UserInfo;

public final class z
implements View.OnClickListener {
    public final /* synthetic */ UserInfo a;
    public final /* synthetic */ BaseViewHolder b;

    public /* synthetic */ z(UserInfo userInfo, BaseViewHolder baseViewHolder) {
        this.a = userInfo;
        this.b = baseViewHolder;
    }

    public final void onClick(View view) {
        UserInfo userInfo = this.a;
        BaseViewHolder baseViewHolder = this.b;
        b0.z(userInfo, baseViewHolder, view);
    }
}

