/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class h
extends BaseQuickAdapter {
    private int F;

    public h() {
        this(null, 1, null);
    }

    public h(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = R$layout.item_ugc_video_detail_play_list_tab;
        super(n8, list2);
    }

    public /* synthetic */ h(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
        }
        this(list2);
    }

    protected void B1(BaseViewHolder object, String string2) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(string2, (String)object2);
        int n8 = ((RecyclerView$b0)object).getAdapterPosition();
        int n9 = R$id.tvLabel;
        ((TextView)((BaseViewHolder)object).getView(n9)).setText(string2);
        n9 = R$id.tvLabelSelected;
        ((TextView)((BaseViewHolder)object).getView(n9)).setText(string2);
        int n10 = this.F;
        n9 = 0;
        if (n8 == n10) {
            n10 = 1;
        } else {
            n10 = 0;
            string2 = null;
        }
        ((RecyclerView$b0)object).itemView.setSelected(n10 != 0);
        n8 = R$id.tvLabel;
        object2 = (TextView)((BaseViewHolder)object).getView(n8);
        int n11 = 8;
        int n12 = n10 != 0 ? n11 : 0;
        ((View)object2).setVisibility(n12);
        n8 = R$id.tvLabelSelected;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        if (!n10) {
            n9 = n11;
        }
        ((View)object).setVisibility(n9);
    }

    public final int C1() {
        return this.F;
    }

    public final void D1(int n8) {
        int n9;
        int n10 = this.F;
        if (n10 == n8) {
            return;
        }
        this.F = n8;
        if (n10 >= 0 && n10 < (n9 = this.getItemCount())) {
            this.notifyItemChanged(n10);
        }
        if (n8 >= 0 && n8 < (n10 = this.getItemCount())) {
            this.notifyItemChanged(n8);
        }
    }
}

