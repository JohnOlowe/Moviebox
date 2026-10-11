/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.i;

public final class p
extends BaseQuickAdapter
implements i {
    public p() {
        this(0, 1, null);
    }

    public p(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ p(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.short_tv_tag_item;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, ShorttvModel$UGCVideoHasTag object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.tv_tag;
        object = ((ShorttvModel$UGCVideoHasTag)object).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        baseViewHolder.setText(n8, (CharSequence)object);
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        f f9 = new f(baseQuickAdapter);
        return f9;
    }
}

