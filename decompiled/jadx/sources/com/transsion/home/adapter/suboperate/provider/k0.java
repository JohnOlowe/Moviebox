package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.n;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ig.f;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class k0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53735e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53736f;

    /* renamed from: g  reason: collision with root package name */
    private final int f53737g;

    public k0(int i11, boolean z10) {
        int i12;
        this.f53735e = i11;
        this.f53736f = z10;
        if (z10) {
            i12 = 4;
        } else {
            i12 = 3;
        }
        this.f53737g = ((int) (((float) a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i12 * 8)) - 12)) * 1.0f) / ((float) i12))) * 1.39f)) + a0.a(26.0f);
    }

    /* access modifiers changed from: private */
    public static final void A(List list, k0 k0Var, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        BffCommonOpData bffCommonOpData = (BffCommonOpData) CollectionsKt.l0(list, i11);
        if (bffCommonOpData != null) {
            if (i11 == list.size() - 1) {
                k0Var.B(operateItem, bffCommonOpData);
                k0Var.D(bffCommonOpData, i11, operateItem);
                return;
            }
            k0Var.B(operateItem, bffCommonOpData);
            k0Var.D(bffCommonOpData, i11, operateItem);
        }
    }

    private final void B(OperateItem operateItem, BffCommonOpData bffCommonOpData) {
        String deepLink = bffCommonOpData.getDeepLink();
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
    }

    private final void C(OperateItem operateItem) {
        String str;
        String opId;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_post_list");
        String str2 = "";
        if (operateItem == null || (str = operateItem.getTitle()) == null) {
            str = str2;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        if (!(operateItem == null || (opId = operateItem.getOpId()) == null)) {
            str2 = opId;
        }
        hashMap.put("opId", str2);
        hashMap.put("tabId", String.valueOf(this.f53735e));
        if (operateItem != null) {
            b.a(operateItem, hashMap);
        }
        a.f52514a.e(SubTabFragment.f54435u.a(this.f53735e), hashMap);
    }

    private final void D(BffCommonOpData bffCommonOpData, int i11, OperateItem operateItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_post_list_item");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.f53735e));
        b.d(bffCommonOpData, hashMap);
        b.a(operateItem, hashMap);
        a.f52514a.f(SubTabFragment.f54435u.a(this.f53735e), hashMap);
    }

    public int l() {
        return PostItemType.POST_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_variable;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        n nVar;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        List<BffCommonOpData> postData = operateItem.getPostData();
        if (postData == null) {
            postData = CollectionsKt.l();
        }
        View view = baseViewHolder.itemView;
        if (postData.isEmpty()) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        view.setVisibility(i11);
        if (!postData.isEmpty()) {
            ((TextView) baseViewHolder.getView(R$id.sub_operation_variable_title)).setText(operateItem.getTitle());
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_variable_recycle);
            List K0 = CollectionsKt.K0(postData, 10);
            if (this.f53737g > 0) {
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                layoutParams.height = this.f53737g;
                recyclerView.setLayoutParams(layoutParams);
            }
            Object tag = recyclerView.getTag();
            if (tag instanceof n) {
                nVar = (n) tag;
            } else {
                nVar = null;
            }
            if (nVar == null) {
                nVar = new n(0, operateItem, this.f53735e, this.f53736f, 1, (DefaultConstructorMarker) null);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
                linearLayoutManager.setItemPrefetchEnabled(true);
                recyclerView.setLayoutManager(linearLayoutManager);
                recyclerView.setAdapter(nVar);
                recyclerView.setTag(nVar);
                if (recyclerView.getItemDecorationCount() == 0) {
                    recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
                }
            } else {
                nVar.E1(operateItem);
            }
            nVar.n1(K0);
            nVar.w1(new j0(K0, this, operateItem));
            C(operateItem);
        }
    }
}
