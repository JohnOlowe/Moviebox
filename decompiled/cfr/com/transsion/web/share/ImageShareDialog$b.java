/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.share.ImageShareDialog$c;
import kotlin.jvm.internal.Intrinsics;

public final class ImageShareDialog$b
extends BaseQuickAdapter {
    public ImageShareDialog$b() {
        int n8 = R$layout.item_share;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder object, ImageShareDialog$c imageShareDialog$c) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(imageShareDialog$c, "item");
        int n8 = R$id.tv_share;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        n8 = imageShareDialog$c.a();
        ((TextView)object).setText(n8);
        int n9 = imageShareDialog$c.c();
        ((TextView)object).setCompoundDrawablesWithIntrinsicBounds(0, n9, 0, 0);
    }
}

