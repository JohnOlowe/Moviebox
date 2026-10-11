/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.NoNetworkSmallView;
import com.tn.lib.view.r;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.b;
import com.transsion.home.adapter.trending.provider.i;
import com.transsion.home.adapter.trending.provider.j;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends BaseItemProvider {
    private static final Unit B(k object) {
        int n8 = (object = ((BaseItemProvider)object).g()) instanceof b;
        if (n8 != 0 && (object = ((b)object).R1()) != null) {
            object.invoke();
        }
        object = SubTabFragment.u;
        n8 = HomeTabId.Companion.g();
        r.b(((SubTabFragment$a)object).a(n8));
        return Unit.a;
    }

    private static final Unit C() {
        SubTabFragment$a subTabFragment$a = SubTabFragment.u;
        int n8 = HomeTabId.Companion.g();
        r.c(subTabFragment$a.a(n8));
        return Unit.a;
    }

    public static /* synthetic */ Unit y(k k8) {
        return k.B(k8);
    }

    public static /* synthetic */ Unit z() {
        return k.C();
    }

    public void A(BaseViewHolder object, OperateItem object2) {
        Intrinsics.h(object, "helper");
        String string2 = "item";
        Intrinsics.h(object2, string2);
        int n8 = R$id.no_network;
        object = (NoNetworkSmallView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object2 = new i(this);
            ((NoNetworkSmallView)object).retry((Function0)object2);
            object2 = new j();
            ((NoNetworkSmallView)object).goToSetting((Function0)object2);
        }
        object = SubTabFragment.u;
        n8 = HomeTabId.Companion.g();
        r.a(((SubTabFragment$a)object).a(n8));
    }

    public int l() {
        return PostItemType.NO_NETWORK.ordinal();
    }

    public int m() {
        return R$layout.item_no_network;
    }
}

