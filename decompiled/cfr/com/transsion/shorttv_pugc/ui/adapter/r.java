/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

public final class r
extends BaseQuickAdapter {
    private IntRange F;

    public r(IntRange intRange) {
        Intrinsics.h(intRange, "range");
        int n8 = R$layout.short_tv_tab_list_item;
        super(n8, null, 2, null);
        this.F = intRange;
    }

    protected void B1(BaseViewHolder object, IntRange object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tab_text;
        ShortTvGradientTextView shortTvGradientTextView = (ShortTvGradientTextView)((BaseViewHolder)object).getView(n8);
        int n9 = ((IntProgression)object2).f();
        int n10 = ((IntProgression)object2).h();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n9);
        stringBuilder.append("-");
        stringBuilder.append(n10);
        Object object3 = stringBuilder.toString();
        shortTvGradientTextView.setText((CharSequence)object3);
        int n11 = ((IntProgression)object2).f();
        object3 = this.F;
        n9 = ((IntProgression)object3).f();
        if (n11 == n9) {
            n11 = R$id.tab_root;
            n9 = R$drawable.short_tv_bg_video_list_tab_seleted;
            ((BaseViewHolder)object).setBackgroundResource(n11, n9);
            object = this.getContext();
            n11 = R$color.short_tv_main_gradient_start;
            int n12 = b.getColor((Context)object, n11);
            object2 = this.getContext();
            n9 = R$color.short_tv_main_gradient_center;
            n11 = b.getColor((Context)object2, n9);
            object3 = this.getContext();
            n10 = R$color.short_tv_main_gradient_end;
            n9 = b.getColor((Context)object3, n10);
            shortTvGradientTextView.setGradientColors(n12, n11, n9);
        } else {
            n11 = R$id.tab_root;
            n9 = R$drawable.shott_tv_bg_video_list_tab_unseleted;
            ((BaseViewHolder)object).setBackgroundResource(n11, n9);
            object = this.getContext();
            n11 = R$color.short_tv_white_80;
            int n13 = b.getColor((Context)object, n11);
            object2 = this.getContext();
            n9 = R$color.short_tv_white_80;
            n11 = b.getColor((Context)object2, n9);
            object3 = this.getContext();
            n10 = R$color.short_tv_white_80;
            n9 = b.getColor((Context)object3, n10);
            shortTvGradientTextView.setGradientColors(n13, n11, n9);
        }
    }

    public final IntRange C1() {
        return this.F;
    }

    public final void D1(IntRange intRange) {
        Intrinsics.h(intRange, "<set-?>");
        this.F = intRange;
    }

    public final void E1(IntRange intRange) {
        Intrinsics.h(intRange, "range");
        this.F = intRange;
        this.notifyDataSetChanged();
    }
}

