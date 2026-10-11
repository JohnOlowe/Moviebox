/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.postdetail.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.adapter_comment;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder baseViewHolder, String string2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(string2, "item");
    }
}

