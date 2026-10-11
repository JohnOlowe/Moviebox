/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.TabItem;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseQuickAdapter {
    private String F;

    public b(String string2) {
        int n8 = R$layout.item_search_result_tab;
        super(n8, null, 2, null);
        this.F = string2;
    }

    protected void B1(BaseViewHolder baseViewHolder, TabItem object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int bl = R$id.search_result_tab_select_text;
        String string2 = ((TabItem)object).getName();
        baseViewHolder.setText(bl, string2);
        int n8 = R$id.search_result_tab_default_text;
        string2 = ((TabItem)object).getName();
        baseViewHolder.setText(n8, string2);
        object = ((TabItem)object).getTabId();
        String string3 = this.F;
        int n9 = Intrinsics.c(object, string3);
        boolean bl2 = true;
        if (n9 != 0) {
            n9 = R$id.search_result_tab_select_text;
            baseViewHolder.setVisible(n9, bl2);
            n9 = R$id.search_result_tab_default_text;
            baseViewHolder.setGone(n9, bl2);
        } else {
            n9 = R$id.search_result_tab_select_text;
            baseViewHolder.setGone(n9, bl2);
            n9 = R$id.search_result_tab_default_text;
            baseViewHolder.setVisible(n9, bl2);
        }
    }

    public final void C1(String string2) {
        Intrinsics.h(string2, "selectId");
        this.F = string2;
        this.notifyDataSetChanged();
    }
}

