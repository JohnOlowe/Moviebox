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
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class q extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final b f53941e;

    public q(b bVar) {
        this.f53941e = bVar;
    }

    public int l() {
        return PostItemType.OP_RANKING.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_ranking;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        b bVar = this.f53941e;
        if (bVar == null || bVar.b() || this.f53941e.d() == null) {
            return super.r(viewGroup, i11);
        }
        a.C0299a.f(a.f27369a, "MainXMLPreload", "ranking", false, 4, (Object) null);
        View d11 = this.f53941e.d();
        if (d11 == null) {
            return super.r(viewGroup, i11);
        }
        d11.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new BaseViewHolder(d11);
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        OpRankingView opRankingView = (OpRankingView) baseViewHolder.getViewOrNull(R$id.ranking_view);
        if (opRankingView != null && operateItem.getRankings() != null) {
            opRankingView.setDatas(operateItem);
        }
    }
}
