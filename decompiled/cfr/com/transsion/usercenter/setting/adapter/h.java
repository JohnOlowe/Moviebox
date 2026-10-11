/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.TnTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

public final class h
extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.user_item_title_setting;
    }

    public void y(BaseViewHolder object, b b9) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(b9, "item");
        int n8 = R$id.tvTitle;
        object = (TnTextView)((BaseViewHolder)object).getView(n8);
        int n9 = b9.i();
        ((TnTextView)object).setTextById(n9);
    }
}

