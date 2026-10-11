/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import eu.a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class e
extends BaseQuickAdapter {
    private int F;

    public e() {
        this(null, 1, null);
    }

    public e(List list2) {
        Intrinsics.h(list2, "data");
        int n8 = R$layout.item_ugc_imm_video_setting_language;
        super(n8, list2);
        this.F = -1;
    }

    public /* synthetic */ e(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
        }
        this(list2);
    }

    protected void B1(BaseViewHolder object, a object2) {
        Intrinsics.h(object, "holder");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = ((RecyclerView$b0)object).getAdapterPosition();
        int n9 = this.F;
        int n10 = 0;
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            object3 = null;
        }
        n9 = R$id.tvLanguage;
        GradientTextView gradientTextView = (GradientTextView)((BaseViewHolder)object).getView(n9);
        object = ((RecyclerView$b0)object).itemView;
        String string2 = "itemView";
        Intrinsics.g(object, string2);
        object2 = ((a)object2).b().getLanName();
        gradientTextView.setText((CharSequence)object2);
        object2 = gradientTextView.getContext();
        int n11 = 0x40800000;
        float f9 = 4.0f;
        if (n8 != 0) {
            n8 = R$color.brand_new_gradient_start;
            n8 = b.getColor((Context)object2, n8);
            int n12 = R$color.brand_new_gradient_center;
            n12 = b.getColor((Context)object2, n12);
            int n13 = R$color.brand_new_gradient_end;
            n13 = b.getColor((Context)object2, n13);
            gradientTextView.setGradientColors(n8, n12, n13);
            object3 = new DrawableCreator$Builder();
            float f10 = a0.a(f9);
            object3 = ((DrawableCreator$Builder)object3).setCornersRadius(f10).setGradientAngle(0);
            n9 = R$color.brand_new_gradient_start_20;
            n9 = b.getColor((Context)object2, n9);
            n10 = R$color.brand_new_gradient_center_20;
            n10 = b.getColor((Context)object2, n10);
            n11 = R$color.brand_new_gradient_end_20;
            int n14 = b.getColor((Context)object2, n11);
            object2 = ((DrawableCreator$Builder)object3).setGradientColor(n9, n10, n14).build();
            ((View)object).setBackground((Drawable)object2);
        } else {
            n8 = R$color.white_80;
            n8 = b.getColor((Context)object2, n8);
            n10 = R$color.white_80;
            n10 = b.getColor((Context)object2, n10);
            int n15 = R$color.white_80;
            n15 = b.getColor((Context)object2, n15);
            gradientTextView.setGradientColors(n8, n10, n15);
            object3 = new DrawableCreator$Builder();
            float f11 = a0.a(f9);
            object3 = ((DrawableCreator$Builder)object3).setCornersRadius(f11);
            n9 = R$color.white_6;
            int n16 = b.getColor((Context)object2, n9);
            object2 = ((DrawableCreator$Builder)object3).setSolidColor(n16).build();
            ((View)object).setBackground((Drawable)object2);
        }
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

