/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.preload.b;
import com.transsion.home.view.OpRankingView;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class q
extends BaseItemProvider {
    private final b e;

    public q(b b9) {
        this.e = b9;
    }

    public int l() {
        return PostItemType.OP_RANKING.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_ranking;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        boolean bl;
        Intrinsics.h(object, "parent");
        Object object2 = this.e;
        if (object2 != null && !(bl = object2.b()) && (object2 = this.e.d()) != null) {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string2 = "MainXMLPreload";
            String string3 = "ranking";
            a$a.f(a$a, string2, string3, false, n9, null);
            object2 = this.e.d();
            if (object2 == null) {
                object = super.r((ViewGroup)object, n8);
            } else {
                n8 = -1;
                int n10 = -2;
                object = new ViewGroup.LayoutParams(n8, n10);
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
                object = new BaseViewHolder((View)object2);
            }
        } else {
            object = super.r((ViewGroup)object, n8);
        }
        return object;
    }

    public void y(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Object object2 = "item";
        Intrinsics.h(operateItem, (String)object2);
        int n8 = R$id.ranking_view;
        object = (OpRankingView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null && (object2 = operateItem.getRankings()) != null) {
            ((OpRankingView)object).setDatas(operateItem);
        }
    }
}

