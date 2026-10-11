package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.d;
import com.transsion.home.adapter.operateUGC.adapter.e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.f;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class w extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53522e;

    /* renamed from: f  reason: collision with root package name */
    private OperateItem f53523f;

    /* renamed from: g  reason: collision with root package name */
    private d f53524g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public e f53525h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f53526i;

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.transsion.home.view.d f53527a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w f53528b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ RecyclerView f53529c;

        a(com.transsion.home.view.d dVar, w wVar, RecyclerView recyclerView) {
            this.f53527a = dVar;
            this.f53528b = wVar;
            this.f53529c = recyclerView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            View findSnapView;
            int i12;
            int i13;
            List<Object> data;
            Intrinsics.h(recyclerView, "recyclerView");
            if (i11 == 0 && (findSnapView = this.f53527a.findSnapView(recyclerView.getLayoutManager())) != null) {
                RecyclerView.m layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    i12 = layoutManager.getPosition(findSnapView);
                } else {
                    i12 = 0;
                }
                e A = this.f53528b.f53525h;
                if (A != null) {
                    A.C1(i12);
                }
                this.f53528b.f53526i = i12;
                if (i12 != 0) {
                    e A2 = this.f53528b.f53525h;
                    if (A2 == null || (data = A2.getData()) == null) {
                        i13 = -1;
                    } else {
                        i13 = data.size();
                    }
                    if (i12 != i13 - 1) {
                        this.f53528b.K(this.f53529c, i12);
                        return;
                    }
                }
                this.f53529c.scrollToPosition(i12);
            }
        }
    }

    public w(int i11) {
        this.f53522e = i11;
    }

    /* access modifiers changed from: private */
    public static final void E(OperateItem operateItem, w wVar, View view) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
        wVar.J(operateItem);
    }

    private final void F(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        List<RankingListItem> list;
        RecyclerView recyclerView3 = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView3.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView3.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        d dVar = new d(0, operateItem, this.f53522e, 1, (DefaultConstructorMarker) null);
        this.f53524g = dVar;
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData != null) {
            list = rankingListData.getItems();
        } else {
            list = null;
        }
        dVar.n1(list);
        recyclerView3.setAdapter(this.f53524g);
        recyclerView3.scrollToPosition(this.f53526i);
        recyclerView3.setOnFlingListener((RecyclerView.p) null);
        com.transsion.home.view.d dVar2 = new com.transsion.home.view.d(a0.a(12.0f));
        dVar2.attachToRecyclerView(recyclerView3);
        recyclerView3.addOnScrollListener(new a(dVar2, this, recyclerView2));
    }

    private final void G(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List<RankingListItem> list = null;
        e eVar = new e(0, 1, (DefaultConstructorMarker) null);
        this.f53525h = eVar;
        eVar.C1(this.f53526i);
        e eVar2 = this.f53525h;
        if (eVar2 != null) {
            RankingListData rankingListData = operateItem.getRankingListData();
            if (rankingListData != null) {
                list = rankingListData.getItems();
            }
            eVar2.n1(list);
        }
        e eVar3 = this.f53525h;
        if (eVar3 != null) {
            eVar3.w1(new v(this, recyclerView2, recyclerView));
        }
        recyclerView.setAdapter(this.f53525h);
        recyclerView.scrollToPosition(this.f53526i);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void H(com.transsion.home.adapter.operateUGC.provider.w r1, androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView r3, com.chad.library.adapter.base.BaseQuickAdapter r4, android.view.View r5, int r6) {
        /*
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.h(r4, r0)
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            r1.f53526i = r6
            if (r6 == 0) goto L_0x0025
            com.transsion.home.adapter.operateUGC.adapter.d r4 = r1.f53524g
            if (r4 == 0) goto L_0x001b
            java.util.List r4 = r4.getData()
            if (r4 == 0) goto L_0x001b
            int r4 = r4.size()
            goto L_0x001c
        L_0x001b:
            r4 = -1
        L_0x001c:
            int r4 = r4 + -1
            if (r6 != r4) goto L_0x0021
            goto L_0x0025
        L_0x0021:
            r1.K(r2, r6)
            goto L_0x0028
        L_0x0025:
            r2.scrollToPosition(r6)
        L_0x0028:
            com.transsion.home.adapter.operateUGC.adapter.e r2 = r1.f53525h
            if (r2 == 0) goto L_0x0031
            int r1 = r1.f53526i
            r2.C1(r1)
        L_0x0031:
            r3.scrollToPosition(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.operateUGC.provider.w.H(com.transsion.home.adapter.operateUGC.provider.w, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    private final void I(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        hashMap.put("tabId", String.valueOf(this.f53522e));
        b.a(operateItem, hashMap);
        i.f61672a.D(SubTabFragment.f54435u.a(this.f53522e), hashMap);
    }

    private final void J(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        hashMap.put(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        hashMap.put("tabId", String.valueOf(this.f53522e));
        b.a(operateItem, hashMap);
        i.f61672a.p(SubTabFragment.f54435u.a(this.f53522e), hashMap);
    }

    /* access modifiers changed from: private */
    public final void K(RecyclerView recyclerView, int i11) {
        View view;
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            view = layoutManager.findViewByPosition(i11);
        } else {
            view = null;
        }
        if (view == null) {
            recyclerView.scrollToPosition(i11);
            return;
        }
        recyclerView.scrollBy(view.getLeft() - ((recyclerView.getWidth() / 2) - (view.getWidth() / 2)), 0);
    }

    /* renamed from: D */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.f53523f = operateItem;
        baseViewHolder.setText(R$id.sub_operation_ranklist_title_text, (CharSequence) operateItem.getTitle());
        baseViewHolder.getView(R$id.sub_operation_ranklist_title_linear).setOnClickListener(new u(operateItem, this));
        View view = baseViewHolder.getView(R$id.sub_operation_ranklist_all);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            i11 = 4;
        } else {
            i11 = 0;
        }
        view.setVisibility(i11);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_ranklist_recycler);
        RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_ranklist_title_tab_recycler);
        F(recyclerView, recyclerView2, operateItem);
        G(recyclerView2, recyclerView, operateItem);
        I(operateItem);
    }

    public int l() {
        return PostItemType.UGC_RANKING_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_rank_list;
    }
}
