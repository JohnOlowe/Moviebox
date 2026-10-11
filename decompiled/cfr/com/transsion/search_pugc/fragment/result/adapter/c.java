/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.adapter;

import android.content.Context;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SecondTab;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseQuickAdapter {
    private SecondTab F;

    public c(SecondTab secondTab) {
        int n8 = R$layout.item_search_result_tab_ugc;
        super(n8, null, 2, null);
        this.F = secondTab;
    }

    protected void B1(BaseViewHolder object, SecondTab object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tab_text;
        Object object3 = ((SecondTab)object2).getTagValue();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        n8 = R$id.tab_text;
        GradientTextView gradientTextView = (GradientTextView)((BaseViewHolder)object).getView(n8);
        object3 = this.F;
        int n9 = Intrinsics.c(object2, object3);
        if (n9 != 0) {
            n9 = R$id.tab_root;
            int n10 = R$drawable.bg_search_secondtab_seleted;
            ((BaseViewHolder)object).setBackgroundResource(n9, n10);
            object = this.getContext();
            n9 = R$color.brand_new_gradient_start;
            int n11 = b.getColor((Context)object, n9);
            object2 = this.getContext();
            n10 = R$color.brand_new_gradient_center;
            n9 = b.getColor((Context)object2, n10);
            object3 = this.getContext();
            int n12 = R$color.brand_new_gradient_end;
            n10 = b.getColor((Context)object3, n12);
            gradientTextView.setGradientColors(n11, n9, n10);
        } else {
            n9 = R$id.tab_root;
            int n13 = R$drawable.bg_search_secondtab_unseleted;
            ((BaseViewHolder)object).setBackgroundResource(n9, n13);
            object = this.getContext();
            n9 = R$color.white_80;
            int n14 = b.getColor((Context)object, n9);
            object2 = this.getContext();
            n13 = R$color.white_80;
            n9 = b.getColor((Context)object2, n13);
            object3 = this.getContext();
            int n15 = R$color.white_80;
            n13 = b.getColor((Context)object3, n15);
            gradientTextView.setGradientColors(n14, n9, n13);
        }
    }

    public final SecondTab C1() {
        return this.F;
    }

    public final void D1(SecondTab secondTab) {
        this.F = secondTab;
    }

    public final void E1(SecondTab secondTab) {
        this.F = secondTab;
        this.notifyDataSetChanged();
    }
}

