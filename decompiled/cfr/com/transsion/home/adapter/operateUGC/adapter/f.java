/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.widget.GradientBorderTagView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends BaseQuickAdapter {
    public static final int F = 8;

    public f(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_ugc_feeds_list_tag;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, UGCVideoHashTag object2) {
        Intrinsics.h(object, "holder");
        String string2 = "item";
        Intrinsics.h(object2, string2);
        int n8 = R$id.feedsListTagText;
        object = (GradientBorderTagView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            if ((object2 = ((UGCVideoHashTag)object2).getTitle()) == null) {
                object2 = "";
            }
            ((GradientBorderTagView)object).setText((String)object2);
        }
    }
}

