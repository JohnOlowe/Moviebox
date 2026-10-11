package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.MovieRankUGCAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.f;
import il.b;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class p extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53503e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53504f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53505g = LazyKt.b(new m());

    /* compiled from: source */
    public static final class a extends RecyclerView.s {
        a() {
            m(0, 16);
        }
    }

    public p(int i11, boolean z10) {
        this.f53503e = i11;
        this.f53504f = z10;
    }

    /* access modifiers changed from: private */
    public static final void C(p pVar, OperateItem operateItem, View view) {
        pVar.G(operateItem);
    }

    /* access modifiers changed from: private */
    public static final void D(p pVar, OperateItem operateItem, View view) {
        pVar.G(operateItem);
    }

    /* access modifiers changed from: private */
    public static final a E() {
        return new a();
    }

    private final a F() {
        return (a) this.f53505g.getValue();
    }

    private final void G(OperateItem operateItem) {
        List<Object> data;
        String deepLink = operateItem.getDeepLink();
        Integer num = null;
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
        BaseProviderMultiAdapter g11 = g();
        if (!(g11 == null || (data = g11.getData()) == null)) {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        hashMap.put(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        hashMap.put("tabId", String.valueOf(this.f53503e));
        b.a(operateItem, hashMap);
        i.f61672a.p(SubTabFragment.f54435u.a(this.f53503e), hashMap);
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.provider_ugc_common_title);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.provider_ugc_common_more_text);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            c.h(textView2);
        } else {
            c.k(textView2);
            textView.setOnClickListener(new n(this, operateItem));
            textView2.setOnClickListener(new o(this, operateItem));
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.provider_ugc_common_recycler);
        MovieRankUGCAdapter movieRankUGCAdapter = new MovieRankUGCAdapter(0, operateItem, this.f53503e, this.f53504f, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(movieRankUGCAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        Intrinsics.c(recyclerView.getRecycledViewPool(), F());
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        movieRankUGCAdapter.n1(operateItem.getContentList());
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
        hashMap.put("tabId", String.valueOf(this.f53503e));
        b.a(operateItem, hashMap);
        i.f61672a.D(SubTabFragment.f54435u.a(this.f53503e), hashMap);
    }

    public int l() {
        return PostItemType.UGC_MOVIE_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
    }
}
