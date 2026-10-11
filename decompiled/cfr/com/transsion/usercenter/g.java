/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$color;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class g
extends BaseQuickAdapter
implements i {
    private final int F;

    public g(int n8) {
        int n9 = R$layout.adapter_item_follow;
        super(n9, null, 2, null);
        this.F = n8;
    }

    protected void B1(BaseViewHolder object, String object2) {
        Intrinsics.h(object, "holder");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = this.F;
        int n9 = 1;
        if (n8 == n9) {
            n8 = R$id.btnFollow;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            object3 = ((RecyclerView$b0)object).itemView.getContext();
            int n10 = R$string.user_center_follow_following;
            object3 = ((Context)object3).getString(n10);
            ((TextView)object2).setText((CharSequence)object3);
            object = ((RecyclerView$b0)object).itemView.getContext();
            n9 = R$color.base_color_white;
            int n11 = b.getColor((Context)object, n9);
            ((TextView)object2).setTextColor(n11);
            n11 = R$drawable.btn_bg_following;
            ((View)object2).setBackgroundResource(n11);
        } else {
            n8 = R$id.btnFollow;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            object3 = ((RecyclerView$b0)object).itemView.getContext();
            int n12 = R$string.user_center_follow_followers;
            object3 = ((Context)object3).getString(n12);
            ((TextView)object2).setText((CharSequence)object3);
            object = ((RecyclerView$b0)object).itemView.getContext();
            n9 = R$color.base_color_333333;
            int n13 = b.getColor((Context)object, n9);
            ((TextView)object2).setTextColor(n13);
            n13 = R$drawable.btn_bg_followers;
            ((View)object2).setBackgroundResource(n13);
        }
    }
}

