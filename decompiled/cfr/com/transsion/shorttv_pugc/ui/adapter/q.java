/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager$LayoutParams;
import com.transsion.shorttv.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class q
extends BaseQuickAdapter {
    public q(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.short_tv_item_download_tag;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, String string2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(string2, "item");
        object = ((RecyclerView$b0)object).itemView;
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView)object).setText(string2);
    }

    protected BaseViewHolder I(View view) {
        Intrinsics.h(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        boolean bl = layoutParams instanceof FlexboxLayoutManager$LayoutParams;
        if (bl) {
            ViewGroup.LayoutParams layoutParams2 = layoutParams;
            layoutParams2 = (FlexboxLayoutManager$LayoutParams)layoutParams;
            ((FlexboxLayoutManager$LayoutParams)layoutParams2).setFlexShrink(0.0f);
            int n8 = 2;
            ((FlexboxLayoutManager$LayoutParams)layoutParams2).setAlignSelf(n8);
            view.setLayoutParams(layoutParams);
        }
        return super.I(view);
    }
}

