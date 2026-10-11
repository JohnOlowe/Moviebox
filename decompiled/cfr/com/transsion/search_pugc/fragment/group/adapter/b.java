/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.group.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseQuickAdapter
implements i {
    public b() {
        this(0, 1, null);
    }

    public b(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ b(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_search_keyword_group;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, String string2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(string2, "item");
        int n8 = R$id.tv_keyword;
        baseViewHolder.setText(n8, string2);
    }
}

