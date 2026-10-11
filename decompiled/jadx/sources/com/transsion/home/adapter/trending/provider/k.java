package com.transsion.home.adapter.trending.provider;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.NoNetworkSmallView;
import com.tn.lib.view.r;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends BaseItemProvider {
    /* access modifiers changed from: private */
    public static final Unit B(k kVar) {
        Function0<Unit> R1;
        BaseProviderMultiAdapter g11 = kVar.g();
        if ((g11 instanceof b) && (R1 = ((b) g11).R1()) != null) {
            R1.invoke();
        }
        r.b(SubTabFragment.f54435u.a(HomeTabId.Companion.g()));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C() {
        r.c(SubTabFragment.f54435u.a(HomeTabId.Companion.g()));
        return Unit.f74408a;
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        NoNetworkSmallView noNetworkSmallView = (NoNetworkSmallView) baseViewHolder.getViewOrNull(R$id.no_network);
        if (noNetworkSmallView != null) {
            noNetworkSmallView.retry(new i(this));
            noNetworkSmallView.goToSetting(new j());
        }
        r.a(SubTabFragment.f54435u.a(HomeTabId.Companion.g()));
    }

    public int l() {
        return PostItemType.NO_NETWORK.ordinal();
    }

    public int m() {
        return R$layout.item_no_network;
    }
}
