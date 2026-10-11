/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dev;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class d
extends BaseQuickAdapter
implements i {
    public d() {
        int n8 = R$layout.dev_item_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, String string2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(string2, "item");
        int n8 = R$id.btn;
        baseViewHolder.setText(n8, string2);
    }
}

