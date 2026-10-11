/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class a$d
extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.profile_item_see_time;
    }

    public void y(BaseViewHolder object, a object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tv_time;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((ProfileSeeTimeItem)object2).getDate();
        ((TextView)object).setText((CharSequence)object2);
    }
}

