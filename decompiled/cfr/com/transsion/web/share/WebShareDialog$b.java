/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.share.WebShareDialog$c;
import kotlin.jvm.internal.Intrinsics;

public final class WebShareDialog$b
extends BaseQuickAdapter {
    public WebShareDialog$b() {
        int n8 = R$layout.item_share;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder object, WebShareDialog$c webShareDialog$c) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(webShareDialog$c, "item");
        int n8 = R$id.tv_share;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        n8 = webShareDialog$c.a();
        ((TextView)object).setText(n8);
        int n9 = webShareDialog$c.c();
        ((TextView)object).setCompoundDrawablesWithIntrinsicBounds(0, n9, 0, 0);
    }
}

