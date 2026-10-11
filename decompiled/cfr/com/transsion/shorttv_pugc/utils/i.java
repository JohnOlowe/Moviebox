/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.utils.ShortTvVideoCtrBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class i
extends BaseQuickAdapter {
    public i(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.pugc_short_tv_item_video_pop;
        super(n8, list2);
    }

    private final void C1(BaseViewHolder object, boolean bl) {
        ((RecyclerView$b0)object).itemView.setSelected(bl);
        int n8 = R$id.tvName;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = 8;
        int n10 = !bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tvNameSelected;
        object = ((BaseViewHolder)object).getView(n8);
        if (bl) {
            n9 = 0;
        }
        ((View)object).setVisibility(n9);
    }

    protected void B1(BaseViewHolder baseViewHolder, ShortTvVideoCtrBean object) {
        Intrinsics.h(baseViewHolder, "holder");
        String string2 = "item";
        Intrinsics.h(object, string2);
        boolean n8 = ((ShortTvVideoCtrBean)object).isSelect();
        this.C1(baseViewHolder, n8);
        int n9 = R$id.tvName;
        String string3 = ((ShortTvVideoCtrBean)object).getName();
        Object object2 = "";
        if (string3 == null) {
            string3 = object2;
        }
        baseViewHolder.setText(n9, string3);
        int n10 = R$id.tvNameSelected;
        object = ((ShortTvVideoCtrBean)object).getName();
        if (object != null) {
            object2 = object;
        }
        baseViewHolder.setText(n10, (CharSequence)object2);
    }
}

