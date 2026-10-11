package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ig.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53885e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53886f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53887g = LazyKt.b(new g0());

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(LiveListItem liveListItem, LiveListItem liveListItem2) {
            Intrinsics.h(liveListItem, "oldItem");
            Intrinsics.h(liveListItem2, "newItem");
            if (!Intrinsics.c(liveListItem.getMatchId(), liveListItem2.getMatchId()) || !Intrinsics.c(liveListItem.getStatus(), liveListItem2.getStatus())) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(LiveListItem liveListItem, LiveListItem liveListItem2) {
            Intrinsics.h(liveListItem, "oldItem");
            Intrinsics.h(liveListItem2, "newItem");
            return Intrinsics.c(liveListItem.getMatchId(), liveListItem2.getMatchId());
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.s {
        b() {
            m(0, 8);
        }

        public void k(RecyclerView.b0 b0Var) {
            super.k(b0Var);
        }
    }

    public h0(int i11, boolean z10) {
        this.f53885e = i11;
        this.f53886f = z10;
    }

    /* access modifiers changed from: private */
    public static final void E(h0 h0Var, OperateItem operateItem, View view) {
        h0Var.L(operateItem);
    }

    /* access modifiers changed from: private */
    public static final void F(h0 h0Var, OperateItem operateItem, View view) {
        h0Var.L(operateItem);
    }

    /* access modifiers changed from: private */
    public static final void G(SportLiveAdapter sportLiveAdapter, List list) {
        sportLiveAdapter.n1(list);
    }

    /* access modifiers changed from: private */
    public static final void H(List list, h0 h0Var, OperateItem operateItem, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        LiveListItem liveListItem;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (list != null && (liveListItem = (LiveListItem) list.get(i11)) != null) {
            h0Var.K(liveListItem, operateItem, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final b I() {
        return new b();
    }

    private final b J() {
        return (b) this.f53887g.getValue();
    }

    private final void K(LiveListItem liveListItem, OperateItem operateItem, int i11) {
        String deepLink = liveListItem.getDeepLink();
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_sport_live_item");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.f53885e));
        il.b.a(operateItem, hashMap);
        String type = operateItem.getType();
        String str = "";
        if (type == null) {
            type = str;
        }
        hashMap.put("opt_type", type);
        String matchId = liveListItem.getMatchId();
        if (matchId == null) {
            matchId = str;
        }
        hashMap.put("match_id", matchId);
        String status = liveListItem.getStatus();
        if (status == null) {
            status = str;
        }
        hashMap.put("match_status", status);
        String ops = liveListItem.getOps();
        if (ops != null) {
            str = ops;
        }
        hashMap.put("ops", str);
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53885e), hashMap);
    }

    private final void L(OperateItem operateItem) {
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
        hashMap.put("event_type", "click_sport_live_more");
        hashMap.put("sequence", String.valueOf(num));
        String deepLink2 = operateItem.getDeepLink();
        if (deepLink2 == null) {
            deepLink2 = "";
        }
        hashMap.put("deepLink", deepLink2);
        hashMap.put("tabId", String.valueOf(this.f53885e));
        il.b.a(operateItem, hashMap);
        String type = operateItem.getType();
        hashMap.put("opt_type", type + "_MORE");
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53885e), hashMap);
    }

    /* renamed from: D */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        ArrayList arrayList;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.main_operation_sport_live_title);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.main_operation_sport_more_text);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            c.h(textView2);
        } else {
            c.k(textView2);
            textView.setOnClickListener(new c0(this, operateItem));
            textView2.setOnClickListener(new d0(this, operateItem));
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.main_operation_sport_live_recycler);
        SportLiveAdapter sportLiveAdapter = new SportLiveAdapter(0, operateItem, this.f53885e, this.f53886f, 1, (DefaultConstructorMarker) null);
        sportLiveAdapter.R0(new a());
        recyclerView.setAdapter(sportLiveAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        if (!Intrinsics.c(recyclerView.getRecycledViewPool(), J())) {
            recyclerView.setRecycledViewPool(J());
        }
        List<LiveListItem> liveList = operateItem.getLiveList();
        if (liveList != null) {
            arrayList = new ArrayList();
            for (Object next : liveList) {
                if (!Intrinsics.c(((LiveListItem) next).getStatus(), SportLiveAdapter.P)) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        recyclerView.post(new e0(sportLiveAdapter, arrayList));
        sportLiveAdapter.w1(new f0(arrayList, this, operateItem));
    }

    public int l() {
        return PostItemType.SPORT_LIVE.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_sport_live;
    }
}
