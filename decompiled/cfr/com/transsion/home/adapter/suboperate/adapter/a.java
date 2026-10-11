/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.RankingListItem;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public static final int H = 8;
    private final int F;
    private int G;

    public a(int n8) {
        int n9 = R$layout.home_item_new_style_rank_tab;
        super(n9, null, 2, null);
        this.F = n8;
    }

    protected void B1(BaseViewHolder object, RankingListItem object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tvTabName;
        TextView textView = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((RankingListItem)object2).getTitle();
        textView.setText((CharSequence)object2);
        int n9 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        int n10 = this.G;
        if (n9 == n10) {
            object = textView.getBackground();
            n10 = object instanceof GradientDrawable;
            if (n10 != 0) {
                object = (GradientDrawable)object;
                object2 = this.getContext();
                int n11 = R$color.white_10;
                n10 = b.getColor((Context)object2, n11);
                ((GradientDrawable)object).setColor(n10);
            }
            object = Typeface.DEFAULT_BOLD;
            textView.setTypeface((Typeface)object);
            object = this.getContext();
            n10 = R$color.white;
            n9 = b.getColor((Context)object, n10);
            textView.setTextColor(n9);
        } else {
            object = textView.getBackground();
            n10 = object instanceof GradientDrawable;
            if (n10 != 0) {
                object = (GradientDrawable)object;
                n10 = 0;
                object2 = null;
                ((GradientDrawable)object).setColor(0);
            }
            object = Typeface.DEFAULT;
            textView.setTypeface((Typeface)object);
            object = this.getContext();
            n10 = R$color.white_80;
            n9 = b.getColor((Context)object, n10);
            textView.setTextColor(n9);
        }
    }

    public final int C1() {
        return this.G;
    }

    public final void D1(int n8) {
        int n9 = this.G;
        this.G = n8;
        this.notifyItemChanged(n9);
        n8 = this.G;
        this.notifyItemChanged(n8);
    }
}

