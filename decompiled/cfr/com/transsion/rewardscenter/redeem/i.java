/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.redeem.e$c;
import kotlin.jvm.internal.Intrinsics;

public final class i
extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.redeem_title_item;
    }

    public void y(BaseViewHolder baseViewHolder, e object) {
        Intrinsics.h(baseViewHolder, "helper");
        String string2 = "item";
        Intrinsics.h(object, string2);
        int n8 = object instanceof e$c;
        if (n8 != 0) {
            n8 = R$id.tv_title;
            object = ((e$c)object).a();
            baseViewHolder.setText(n8, (CharSequence)object);
        }
    }
}

