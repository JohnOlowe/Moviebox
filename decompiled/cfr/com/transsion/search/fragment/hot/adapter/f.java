/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.HotSearchKeyWord;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class f
extends BaseQuickAdapter
implements i {
    public f() {
        this(0, 1, null);
    }

    public f(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ f(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_search_keyword_group;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, HotSearchKeyWord object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.tv_keyword;
        object = ((HotSearchKeyWord)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

