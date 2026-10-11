package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.k;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpCustomAdapter;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.web.api.WebConstants;
import ds.c;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f66293e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f66294f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f66295g = LazyKt.b(new l());

    /* compiled from: source */
    public static final class a extends RecyclerView.s {
        a() {
            m(0, 16);
        }

        public void k(RecyclerView.b0 b0Var) {
            super.k(b0Var);
        }
    }

    public m(String str, boolean z10) {
        Intrinsics.h(str, "pageName");
        this.f66293e = str;
        this.f66294f = z10;
    }

    /* access modifiers changed from: private */
    public static final void B(OperateItem operateItem, m mVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<BannerData> items;
        BannerData bannerData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CustomData customData = operateItem.getCustomData();
        if (customData != null && (items = customData.getItems()) != null && (bannerData = items.get(i11)) != null) {
            mVar.G(bannerData);
            mVar.F(bannerData, i11, operateItem);
        }
    }

    /* access modifiers changed from: private */
    public static final a C() {
        return new a();
    }

    private final a D() {
        return (a) this.f66295g.getValue();
    }

    private final void E(OperateItem operateItem) {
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
        if (operateItem != null) {
            ShortTvExtKt.a(operateItem, hashMap);
        }
        i.f61672a.D(this.f66293e, hashMap);
    }

    private final void F(BannerData bannerData, int i11, OperateItem operateItem) {
        Integer num;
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
        if (bannerData != null) {
            ShortTvExtKt.b(bannerData, hashMap);
        }
        ShortTvExtKt.a(operateItem, hashMap);
        i.f61672a.p(this.f66293e, hashMap);
    }

    private final void G(BannerData bannerData) {
        String deepLink = bannerData.getDeepLink();
        if (deepLink != null) {
            dt.a aVar = dt.a.f72919a;
            String ops = bannerData.getOps();
            Uri a11 = aVar.a(Uri.parse(deepLink + "&module_name=opt_custom&ops=" + ops));
            if (a11 != null) {
                c.j(a11);
            }
        }
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        BannerData bannerData;
        Collection collection;
        List<BannerData> items;
        List<BannerData> items2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.sub_operation_variable_title)).setText(operateItem.getTitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_variable_recycle);
        String str = this.f66293e;
        CustomData customData = operateItem.getCustomData();
        CustomData customData2 = operateItem.getCustomData();
        if (customData2 == null || (items2 = customData2.getItems()) == null) {
            bannerData = null;
        } else {
            bannerData = items2.get(0);
        }
        ShortTvOpCustomAdapter shortTvOpCustomAdapter = new ShortTvOpCustomAdapter(0, str, customData, bannerData, this.f66294f, 1, (DefaultConstructorMarker) null);
        recyclerView.setAdapter(shortTvOpCustomAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(k(), 0, false));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new k(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        if (!Intrinsics.c(recyclerView.getRecycledViewPool(), D())) {
            recyclerView.setRecycledViewPool(D());
        }
        CustomData customData3 = operateItem.getCustomData();
        if (customData3 == null || (items = customData3.getItems()) == null) {
            collection = new ArrayList();
        } else {
            collection = items;
        }
        shortTvOpCustomAdapter.n1(collection);
        shortTvOpCustomAdapter.w1(new k(operateItem, this));
        E(operateItem);
    }

    public int l() {
        return ShortTvItemType.CUSTOM_DATA.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_op_custom;
    }
}
