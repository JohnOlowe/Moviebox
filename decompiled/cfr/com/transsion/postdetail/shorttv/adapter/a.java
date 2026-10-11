/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager$LayoutParams;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_short_tv_tag;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder baseViewHolder, String string2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(string2, "item");
        int n8 = R$id.tv_tag;
        ((TextView)baseViewHolder.getView(n8)).setText(string2);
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

