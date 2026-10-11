/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.adapter.TvMultilineSubjectsCardAdapter;
import com.transsion.home.tv.adapter.m;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import ig.a;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p6.d;

public final class n
extends BaseItemProvider {
    private final int e;

    public n(int n8) {
        this.e = n8;
    }

    private static final void A(OperateItem operateItem, n n8, BaseQuickAdapter object, View object2, int n9) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = operateItem.getCustomData();
        if (object != null && (object = ((CustomData)object).getItems()) != null && (object = (BannerData)CollectionsKt.l0((List)object, n9)) != null) {
            object2 = operateItem.getOpId();
            n8.D((BannerData)object, (String)object2);
            n8.C((BannerData)object, n9, operateItem);
        }
    }

    private final void B(OperateItem object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object2 = "browse_custom";
        hashMap.put("event_type", (String)object2);
        Object object3 = "";
        if (object == null || (object2 = ((OperateItem)object).getTitle()) == null) {
            object2 = object3;
        }
        String string2 = "title";
        hashMap.put(string2, (String)object2);
        if (object != null && (object2 = ((OperateItem)object).getOpId()) != null) {
            object3 = object2;
        }
        hashMap.put("opId", (String)object3);
        int n8 = this.e;
        object3 = String.valueOf(n8);
        object2 = "tabId";
        hashMap.put((String)object2, (String)object3);
        if (object != null) {
            b.b((OperateItem)object, hashMap);
        }
        object = i.a;
        object3 = TVChannelHomeFragment.k;
        int n9 = this.e;
        object3 = ((TVChannelHomeFragment$a)object3).b(n9);
        object2 = BrowseType.CONTENT;
        ((i)object).E((String)object3, hashMap, (BrowseType)((Object)object2));
    }

    private final void C(BannerData object, int n8, OperateItem object2) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "click_custom_item";
        hashMap.put("event_type", string2);
        String string3 = "position";
        Object object3 = String.valueOf(n8);
        hashMap.put(string3, object3);
        object3 = object2.getCustomData();
        if (object3 != null) {
            n8 = ((CustomData)object3).getRowCount();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        hashMap.put("rowCount", object3);
        n8 = this.e;
        object3 = String.valueOf(n8);
        string3 = "tabId";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((BannerData)object).getDeepLink()) == null) {
            object3 = "";
        }
        string3 = "content_id";
        hashMap.put(string3, object3);
        if (object != null) {
            b.g((BannerData)object, hashMap);
        }
        b.b(object2, hashMap);
        object = i.a;
        object3 = TVChannelHomeFragment.k;
        int n9 = this.e;
        object3 = ((TVChannelHomeFragment$a)object3).b(n9);
        object2 = ClickType.CONTENT;
        ((i)object).q((String)object3, hashMap, (ClickType)((Object)object2));
    }

    private final void D(BannerData object, String string2) {
        String string3 = ((BannerData)object).getDeepLink();
        if (string3 != null) {
            object = ((BannerData)object).getOps();
            int n8 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "&module_name=opt_custom&from_opt_id=";
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            string2 = "&ops=";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            stringBuilder.append("&tab_id=");
            stringBuilder.append(n8);
            object = stringBuilder.toString();
            k.g(string3, (String)object);
        }
    }

    public static /* synthetic */ void y(OperateItem operateItem, n n8, BaseQuickAdapter baseQuickAdapter, View view, int n9) {
        n.A(operateItem, n8, baseQuickAdapter, view, n9);
    }

    public int l() {
        return PostItemType.MULTILINE_SUBJECTS_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_tv_multiline_subjects;
    }

    public void z(BaseViewHolder list2, OperateItem operateItem) {
        Intrinsics.h(list2, "helper");
        Object object = "item";
        Intrinsics.h(operateItem, (String)object);
        int n8 = R$id.tvMultilineTitle;
        String string2 = operateItem.getTitle();
        if (string2 == null) {
            string2 = "";
        }
        ((BaseViewHolder)((Object)list2)).setText(n8, string2);
        n8 = R$id.tvMultilineRecycler;
        list2 = (RecyclerView)((BaseViewHolder)((Object)list2)).getView(n8);
        object = operateItem.getCustomData();
        int n9 = 1;
        n8 = object != null && (object = ((CustomData)object).getShowLine()) != null ? (Integer)object : n9;
        n8 = RangesKt.f(n8, n9);
        int n10 = this.e;
        TvMultilineSubjectsCardAdapter tvMultilineSubjectsCardAdapter = new TvMultilineSubjectsCardAdapter(operateItem, n10);
        ((RecyclerView)((Object)list2)).setAdapter(tvMultilineSubjectsCardAdapter);
        Context context = this.k();
        int n11 = 0;
        NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(context, n8, 0, false);
        npaGridLayoutManager.setItemPrefetchEnabled(n9 != 0);
        ((RecyclerView)((Object)list2)).setLayoutManager(npaGridLayoutManager);
        n8 = ((RecyclerView)((Object)list2)).getItemDecorationCount();
        if (n8 == 0) {
            n9 = 8;
            n10 = dk.a.b(n9);
            n9 = dk.a.b(n9);
            int n12 = 12;
            n11 = dk.a.b(n12);
            n12 = dk.a.b(n12);
            object = new a(n10, n9, n11, n12);
            ((RecyclerView)((Object)list2)).addItemDecoration((RecyclerView$l)object);
        }
        if ((list2 = (list2 = operateItem.getCustomData()) != null ? ((CustomData)((Object)list2)).getItems() : null) == null) {
            list2 = CollectionsKt.l();
        }
        list2 = list2;
        tvMultilineSubjectsCardAdapter.n1(list2);
        list2 = new m(operateItem, this);
        tvMultilineSubjectsCardAdapter.w1((d)((Object)list2));
        this.B(operateItem);
    }
}

