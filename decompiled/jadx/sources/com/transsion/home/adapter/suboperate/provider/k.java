package com.transsion.home.adapter.suboperate.provider;

import ak.g;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubCustomAdapter;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import hj.i;
import hl.d;
import ig.f;
import il.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53733e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53734f;

    public k(int i11, boolean z10) {
        this.f53733e = i11;
        this.f53734f = z10;
    }

    /* access modifiers changed from: private */
    public static final void A(OperateItem operateItem, k kVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<BannerData> items;
        BannerData bannerData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CustomData customData = operateItem.getCustomData();
        if (customData != null && (items = customData.getItems()) != null && (bannerData = items.get(i11)) != null) {
            kVar.D(bannerData, operateItem.getOpId());
            kVar.C(bannerData, i11, operateItem);
        }
    }

    private final void B(OperateItem operateItem) {
        String str;
        String opId;
        Integer num;
        String title;
        List<Object> data;
        String str2 = "";
        if (g.f50097a.b()) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (data = g11.getData()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(CollectionsKt.n0(data, operateItem));
            }
            hashMap.put(RequestParameters.POSITION, String.valueOf(num));
            if (!(operateItem == null || (title = operateItem.getTitle()) == null)) {
                str2 = title;
            }
            hashMap.put(CampaignEx.JSON_KEY_TITLE, str2);
            hashMap.put("tabId", String.valueOf(this.f53733e));
            if (operateItem != null) {
                b.a(operateItem, hashMap);
            }
            i.f61672a.D(SubTabFragment.f54435u.a(this.f53733e), hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("event_type", "browse_custom");
        if (operateItem == null || (str = operateItem.getTitle()) == null) {
            str = str2;
        }
        hashMap2.put(CampaignEx.JSON_KEY_TITLE, str);
        if (!(operateItem == null || (opId = operateItem.getOpId()) == null)) {
            str2 = opId;
        }
        hashMap2.put("opId", str2);
        hashMap2.put("tabId", String.valueOf(this.f53733e));
        if (operateItem != null) {
            b.a(operateItem, hashMap2);
        }
        a.f52514a.e(SubTabFragment.f54435u.a(this.f53733e), hashMap2);
    }

    private final void C(BannerData bannerData, int i11, OperateItem operateItem) {
        Integer num;
        if (g.f50097a.b()) {
            d.f61692c.b(this.f53733e, i11, operateItem, bannerData);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_custom_item");
        hashMap.put("sequence", String.valueOf(i11));
        CustomData customData = operateItem.getCustomData();
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.f53733e));
        if (bannerData != null) {
            b.c(bannerData, hashMap);
        }
        b.a(operateItem, hashMap);
        a.f52514a.f(SubTabFragment.f54435u.a(this.f53733e), hashMap);
    }

    private final void D(BannerData bannerData, String str) {
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            String ops = bannerData.getOps();
            int i11 = this.f53733e;
            ak.k.g(deepLink, "&module_name=opt_custom&from_opt_id=" + str + "&ops=" + ops + "&tab_id=" + i11);
        }
    }

    public int l() {
        return PostItemType.CUSTOM_DATA.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_variable;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        BannerData bannerData;
        Collection collection;
        List<BannerData> items;
        List<BannerData> items2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.sub_operation_variable_title)).setText(operateItem.getTitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_variable_recycle);
        CustomData customData = operateItem.getCustomData();
        CustomData customData2 = operateItem.getCustomData();
        if (customData2 == null || (items2 = customData2.getItems()) == null) {
            bannerData = null;
        } else {
            bannerData = items2.get(0);
        }
        SubCustomAdapter subCustomAdapter = new SubCustomAdapter(0, operateItem, customData, bannerData, this.f53733e, this.f53734f, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(subCustomAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        CustomData customData3 = operateItem.getCustomData();
        if (customData3 == null || (items = customData3.getItems()) == null) {
            collection = new ArrayList();
        } else {
            collection = items;
        }
        subCustomAdapter.n1(collection);
        subCustomAdapter.w1(new j(operateItem, this));
        B(operateItem);
    }
}
