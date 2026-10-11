/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.p0;
import com.transsion.home.adapter.suboperate.provider.q0;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;

public final class r0
extends BaseItemProvider {
    private static final void B(View view) {
    }

    private static final void C(OperateItem object, View view) {
        if ((object = ((OperateItem)object).getDeepLink()) != null) {
            int n8 = 1;
            k.h((String)object, null, n8, null);
        }
    }

    public static /* synthetic */ void y(OperateItem operateItem, View view) {
        r0.C(operateItem, view);
    }

    public static /* synthetic */ void z(View view) {
        r0.B(view);
    }

    public void A(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        ((RecyclerView$b0)object).itemView.setTag("TrendingTitle");
        int n8 = R$id.sub_operation_title_text;
        String string2 = operateItem.getTitle();
        ((BaseViewHolder)object).setText(n8, string2);
        n8 = R$id.sub_operation_title_more;
        boolean bl = true;
        ((BaseViewHolder)object).setGone(n8, bl);
        Object object2 = ((RecyclerView$b0)object).itemView;
        p0 p02 = new p0();
        ((View)object2).setOnClickListener(p02);
        object2 = operateItem.getDeepLink();
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = R$id.sub_operation_title_more;
            ((BaseViewHolder)object).setVisible(n8, bl);
            object = ((RecyclerView$b0)object).itemView;
            object2 = new q0(operateItem);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public int l() {
        return PostItemType.FEEDS_TITLE.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_title;
    }
}

