package com.transsion.home.tv.adapter;

import ak.k;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.a;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class n extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f54685e;

    public n(int i11) {
        this.f54685e = i11;
    }

    /* access modifiers changed from: private */
    public static final void A(OperateItem operateItem, n nVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<BannerData> items;
        BannerData bannerData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CustomData customData = operateItem.getCustomData();
        if (customData != null && (items = customData.getItems()) != null && (bannerData = (BannerData) CollectionsKt.l0(items, i11)) != null) {
            nVar.D(bannerData, operateItem.getOpId());
            nVar.C(bannerData, i11, operateItem);
        }
    }

    private final void B(OperateItem operateItem) {
        String str;
        String opId;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_custom");
        String str2 = "";
        if (operateItem == null || (str = operateItem.getTitle()) == null) {
            str = str2;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        if (!(operateItem == null || (opId = operateItem.getOpId()) == null)) {
            str2 = opId;
        }
        hashMap.put("opId", str2);
        hashMap.put("tabId", String.valueOf(this.f54685e));
        if (operateItem != null) {
            b.b(operateItem, hashMap);
        }
        i.f61672a.E(TVChannelHomeFragment.f54692k.b(this.f54685e), hashMap, BrowseType.CONTENT);
    }

    private final void C(BannerData bannerData, int i11, OperateItem operateItem) {
        Integer num;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_custom_item");
        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        CustomData customData = operateItem.getCustomData();
        if (customData != null) {
            num = Integer.valueOf(customData.getRowCount());
        } else {
            num = null;
        }
        hashMap.put("rowCount", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.f54685e));
        if (bannerData == null || (str = bannerData.getDeepLink()) == null) {
            str = "";
        }
        hashMap.put("content_id", str);
        if (bannerData != null) {
            b.g(bannerData, hashMap);
        }
        b.b(operateItem, hashMap);
        i.f61672a.q(TVChannelHomeFragment.f54692k.b(this.f54685e), hashMap, ClickType.CONTENT);
    }

    private final void D(BannerData bannerData, String str) {
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            String ops = bannerData.getOps();
            int i11 = this.f54685e;
            k.g(deepLink, "&module_name=opt_custom&from_opt_id=" + str + "&ops=" + ops + "&tab_id=" + i11);
        }
    }

    public int l() {
        return PostItemType.MULTILINE_SUBJECTS_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_tv_multiline_subjects;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        List<BannerData> list;
        Integer showLine;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        int i12 = R$id.tvMultilineTitle;
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        baseViewHolder.setText(i12, (CharSequence) title);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.tvMultilineRecycler);
        CustomData customData = operateItem.getCustomData();
        if (customData == null || (showLine = customData.getShowLine()) == null) {
            i11 = 1;
        } else {
            i11 = showLine.intValue();
        }
        int f11 = RangesKt.f(i11, 1);
        TvMultilineSubjectsCardAdapter tvMultilineSubjectsCardAdapter = new TvMultilineSubjectsCardAdapter(operateItem, this.f54685e);
        recyclerView.setAdapter(tvMultilineSubjectsCardAdapter);
        NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(k(), f11, 0, false);
        npaGridLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(npaGridLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new a(dk.a.b(8), dk.a.b(8), dk.a.b(12), dk.a.b(12)));
        }
        CustomData customData2 = operateItem.getCustomData();
        if (customData2 != null) {
            list = customData2.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            list = CollectionsKt.l();
        }
        tvMultilineSubjectsCardAdapter.n1(list);
        tvMultilineSubjectsCardAdapter.w1(new m(operateItem, this));
        B(operateItem);
    }
}
