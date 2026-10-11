/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import android.content.Context;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.CategoryType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class f
extends BaseQuickAdapter {
    public static final int G = 8;
    private int F;

    public f() {
        int n8 = R$layout.item_ranking_category;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, CategoryType object) {
        Object object2;
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        String string2 = "item";
        Intrinsics.h(object, string2);
        int n10 = baseViewHolder.getLayoutPosition();
        int n11 = this.F;
        int n12 = 0;
        int n13 = 1;
        n11 = n10 == n11 ? n13 : 0;
        int n14 = R$id.ranking_category_name;
        GradientTextView gradientTextView = (GradientTextView)baseViewHolder.getView(n14);
        object = ((CategoryType)object).getName();
        if (object == null) {
            object = "";
        }
        gradientTextView.setText((CharSequence)object);
        if (n11 != 0) {
            object = this.getContext();
            n9 = R$color.brand_new_gradient_start;
            n8 = b.getColor((Context)object, n9);
            object2 = this.getContext();
            int n15 = R$color.brand_new_gradient_center;
            n9 = b.getColor((Context)object2, n15);
            Context context = this.getContext();
            int n16 = R$color.brand_new_gradient_end;
            n15 = b.getColor(context, n16);
            gradientTextView.setGradientColors(n8, n9, n15);
        } else {
            object = this.getContext();
            n9 = R$color.white_60;
            n8 = b.getColor((Context)object, n9);
            object2 = this.getContext();
            int n17 = R$color.white_60;
            n9 = b.getColor((Context)object2, n17);
            Context context = this.getContext();
            int n18 = R$color.white_60;
            n17 = b.getColor(context, n18);
            gradientTextView.setGradientColors(n8, n9, n17);
        }
        n8 = this.F;
        n14 = n8 + -1;
        if (n10 == n14) {
            n14 = n13;
        } else {
            n14 = 0;
            gradientTextView = null;
        }
        n9 = n8 + 1;
        if (n10 == n9) {
            n12 = n13;
        }
        n11 = n11 != 0 ? R$drawable.bg_ranking_category_selected : (n14 != 0 ? R$drawable.bg_ranking_category_above_selected : (n12 != 0 ? R$drawable.bg_ranking_category_below_selected : R$drawable.bg_ranking_category_normal));
        object2 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("position=");
        stringBuilder.append(n10);
        stringBuilder.append(", selected=");
        stringBuilder.append(n8);
        stringBuilder.append(", isAbove=");
        stringBuilder.append(n14 != 0);
        stringBuilder.append(", isBelow=");
        stringBuilder.append(n12 != 0);
        stringBuilder.append(", bg=");
        stringBuilder.append(n11);
        String string3 = stringBuilder.toString();
        a$a.f((a$a)object2, "RankingCategory", string3, false, 4, null);
        baseViewHolder.itemView.setBackgroundResource(n11);
    }

    public final CategoryType C1() {
        List list2 = this.getData();
        int n8 = this.F;
        return (CategoryType)CollectionsKt.l0(list2, n8);
    }

    public final int D1() {
        return this.F;
    }

    public final void E1(int n8) {
        List list2;
        List list3;
        int n9 = this.F;
        if (n8 == n9) {
            return;
        }
        this.F = n8;
        this.notifyItemChanged(n9);
        if (n9 > 0) {
            n8 = n9 + -1;
            this.notifyItemChanged(n8);
        }
        if (n9 < (n8 = (list3 = this.getData()).size() + -1)) {
            this.notifyItemChanged(++n9);
        }
        n8 = this.F;
        this.notifyItemChanged(n8);
        n8 = this.F;
        if (n8 > 0) {
            this.notifyItemChanged(n8 += -1);
        }
        if ((n8 = this.F) < (n9 = (list2 = this.getData()).size() + -1)) {
            n8 = this.F + 1;
            this.notifyItemChanged(n8);
        }
    }
}

