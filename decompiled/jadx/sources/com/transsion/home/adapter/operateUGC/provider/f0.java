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
import com.transsion.home.adapter.operateUGC.adapter.UGCOptFeedsListAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import hj.i;
import il.b;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53476e;

    public f0(int i11) {
        this.f53476e = i11;
    }

    /* access modifiers changed from: private */
    public static final void B(f0 f0Var, OperateItem operateItem, View view) {
        f0Var.D(operateItem);
    }

    /* access modifiers changed from: private */
    public static final void C(f0 f0Var, OperateItem operateItem, View view) {
        f0Var.D(operateItem);
    }

    private final void D(OperateItem operateItem) {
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
        hashMap.put("tabId", String.valueOf(this.f53476e));
        b.a(operateItem, hashMap);
        i.f61672a.p(SubTabFragment.f54435u.a(this.f53476e), hashMap);
    }

    /* renamed from: A */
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
            textView.setOnClickListener(new d0(this, operateItem));
            textView2.setOnClickListener(new e0(this, operateItem));
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.provider_ugc_common_recycler);
        UGCOptFeedsListAdapter uGCOptFeedsListAdapter = new UGCOptFeedsListAdapter(operateItem, this.f53476e);
        recyclerView.setAdapter(uGCOptFeedsListAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(k(), 1, false));
        recyclerView.setNestedScrollingEnabled(false);
        uGCOptFeedsListAdapter.n1(operateItem.getContentList());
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
        hashMap.put("tabId", String.valueOf(this.f53476e));
        b.a(operateItem, hashMap);
        i.f61672a.D(SubTabFragment.f54435u.a(this.f53476e), hashMap);
    }

    public int l() {
        return PostItemType.UGC_VERTICAL_OPT_LIST.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }
}
