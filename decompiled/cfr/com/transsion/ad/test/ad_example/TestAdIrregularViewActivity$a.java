/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdIrregularViewActivity$a
extends BaseQuickAdapter {
    public TestAdIrregularViewActivity$a(List list2) {
        Intrinsics.h(list2, "strList");
        int n8 = R$layout.item_test_irregular_layout;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder baseViewHolder, String string2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(string2, "item");
        int n8 = R$id.btn;
        baseViewHolder.setText(n8, string2);
    }
}

