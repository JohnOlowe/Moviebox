/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager$LayoutParams;
import com.transsion.mb.config.download.UserPreferOption;
import com.transsion.subroom.R$id;
import com.transsion.subroom.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_user_prefer;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, UserPreferOption object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tv_perfer;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((UserPreferOption)object2).getName();
        ((TextView)object).setText((CharSequence)object2);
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

