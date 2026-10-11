/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseQuickAdapter {
    private int F;

    public d() {
        this(null, 1, null);
    }

    public d(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = R$layout.item_ugc_imm_video_quality;
        super(n8, list2);
        this.F = -1;
    }

    public /* synthetic */ d(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
        }
        this(list2);
    }

    protected void B1(BaseViewHolder baseViewHolder, String object) {
        int n8;
        Intrinsics.h(baseViewHolder, "holder");
        String string2 = "item";
        Intrinsics.h(object, string2);
        int n9 = baseViewHolder.getAdapterPosition();
        int n10 = this.F;
        int n11 = 0;
        int n12 = 1;
        n10 = n9 == n10 ? n12 : 0;
        int n13 = R$id.tvQuality;
        GradientTextView gradientTextView = (GradientTextView)baseViewHolder.getView(n13);
        gradientTextView.setText((CharSequence)object);
        object = gradientTextView.getContext();
        if (n10 != 0) {
            n10 = R$color.brand_new_gradient_start;
            n10 = b.getColor((Context)object, n10);
            int n14 = R$color.brand_new_gradient_center;
            n14 = b.getColor((Context)object, n14);
            int n15 = R$color.brand_new_gradient_end;
            n8 = b.getColor((Context)object, n15);
            gradientTextView.setGradientColors(n10, n14, n8);
        } else {
            n10 = R$color.white_80;
            n8 = b.getColor((Context)object, n10);
            gradientTextView.setGradientColors(n8, n8, n8);
        }
        n8 = R$id.vQualityLine;
        n10 = this.getItemCount() - n12;
        if (n9 != n10) {
            n11 = n12;
        }
        baseViewHolder.setVisible(n8, n11 != 0);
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

