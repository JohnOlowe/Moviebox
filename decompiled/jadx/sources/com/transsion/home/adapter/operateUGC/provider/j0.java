package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.web.api.WebConstants;
import hj.i;
import il.b;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j0 extends BaseItemProvider {

    /* renamed from: f  reason: collision with root package name */
    public static final a f53490f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f53491g = 8;

    /* renamed from: e  reason: collision with root package name */
    private final int f53492e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j0(int i11) {
        this.f53492e = i11;
    }

    /* access modifiers changed from: private */
    public static final Unit C(OperateItem operateItem, j0 j0Var) {
        String deepLink = operateItem.getDeepLink();
        if (!(deepLink == null || deepLink.length() == 0)) {
            j0Var.G(operateItem);
            String deepLink2 = operateItem.getDeepLink();
            if (deepLink2 != null) {
                k.h(deepLink2, (String) null, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    private final void F(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Pair a11 = TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        Map m11 = MapsKt.m(a11, a12, TuplesKt.a(CampaignEx.JSON_KEY_TITLE, title), TuplesKt.a("tabId", String.valueOf(this.f53492e)));
        b.a(operateItem, m11);
        i.f61672a.D(SubTabFragment.f54435u.a(this.f53492e), m11);
    }

    private final void G(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Pair a11 = TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(num));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        Map m11 = MapsKt.m(a11, a12, TuplesKt.a(CampaignEx.JSON_KEY_TITLE, title), TuplesKt.a("tabId", String.valueOf(this.f53492e)));
        b.a(operateItem, m11);
        i.f61672a.p(SubTabFragment.f54435u.a(this.f53492e), m11);
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        List list;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        g0 g0Var = new g0(operateItem, this);
        ((TextView) baseViewHolder.getView(R$id.tvProviderVerticalTitle)).setOnClickListener(new h0(g0Var));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tvProviderVerticalMore);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            c.g(textView);
        } else {
            c.k(textView);
        }
        textView.setOnClickListener(new i0(g0Var));
        F(operateItem);
        String title = operateItem.getTitle();
        if (!(title == null || title.length() == 0)) {
            ((TextView) baseViewHolder.getView(R$id.tvProviderVerticalTitle)).setText(operateItem.getTitle());
        }
        VerticalContentUGCAdapter verticalContentUGCAdapter = new VerticalContentUGCAdapter(operateItem, this.f53492e, 0, 4, (DefaultConstructorMarker) null);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rvProviderVerticalPost);
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ig.a(dk.a.b(8), 0, 0, 0));
        }
        recyclerView.setAdapter(verticalContentUGCAdapter);
        List<UGCContent> contentList = operateItem.getContentList();
        if (contentList == null || (list = CollectionsKt.K0(contentList, (contentList.size() / 3) * 3)) == null) {
            list = CollectionsKt.l();
        }
        verticalContentUGCAdapter.n1(list);
    }

    public int l() {
        return PostItemType.UGC_PORTRAIT_GRID.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_vertical_content;
    }
}
