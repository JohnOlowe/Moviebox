package com.transsion.home.adapter.suboperate.provider;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.t;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.view.RankingAdapter;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import rl.h;

/* compiled from: source */
public final class SubRankingProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53673e;

    /* renamed from: f  reason: collision with root package name */
    private t1 f53674f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public OperateItem f53675g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public BaseQuickAdapter f53676h;

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f53677a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f53678b;

        a(int i11, int i12) {
            this.f53677a = i11;
            this.f53678b = i12;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int i11 = this.f53677a;
            rect.left = i11;
            rect.right = i11;
            rect.top = this.f53678b;
        }
    }

    public SubRankingProvider(int i11) {
        this.f53673e = i11;
    }

    private final void D() {
        if (HomeTabId.Companion.h(Integer.valueOf(this.f53673e), true)) {
            this.f53674f = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubRankingProvider$registerCourse$1(this, (Continuation<? super SubRankingProvider$registerCourse$1>) null), 3, (Object) null);
        }
    }

    private final void E(Subject subject, int i11, OperateItem operateItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_ranking");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.f53673e));
        if (subject != null) {
            b.e(subject, hashMap);
        }
        b.a(operateItem, hashMap);
        com.transsion.baselib.helper.a.f52514a.a(SubTabFragment.f54435u.a(this.f53673e), hashMap);
    }

    private final void F(Subject subject, int i11, OperateItem operateItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_ranking");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.f53673e));
        if (subject != null) {
            b.e(subject, hashMap);
        }
        b.a(operateItem, hashMap);
        com.transsion.baselib.helper.a.f52514a.f(SubTabFragment.f54435u.a(this.f53673e), hashMap);
    }

    private final void G(BaseQuickAdapter baseQuickAdapter, OperateItem operateItem) {
        baseQuickAdapter.w1(new n0(operateItem, this));
        if (baseQuickAdapter instanceof t) {
            ((t) baseQuickAdapter).F1(new o0(this, operateItem));
        }
        this.f53676h = baseQuickAdapter;
        this.f53675g = operateItem;
    }

    /* access modifiers changed from: private */
    public static final void H(OperateItem operateItem, SubRankingProvider subRankingProvider, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<Subject> rankings = operateItem.getRankings();
        if (rankings != null) {
            subject = rankings.get(i11);
        } else {
            subject = null;
        }
        h.f(subject, "op_ranking");
        subRankingProvider.F(subject, i11, operateItem);
    }

    /* access modifiers changed from: private */
    public static final Unit I(SubRankingProvider subRankingProvider, OperateItem operateItem, int i11, Subject subject) {
        Intrinsics.h(subject, "subject");
        subRankingProvider.E(subject, i11, operateItem);
        return Unit.f74408a;
    }

    private final void J() {
        t1 t1Var = this.f53674f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f53674f = null;
    }

    /* renamed from: C */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        BaseQuickAdapter baseQuickAdapter;
        List list;
        RankingData rankingData;
        Integer perRow;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.sub_operation_ranking_title, (CharSequence) operateItem.getTitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.sub_operation_ranking_recycler);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new a(a0.a(4.0f), a0.a(12.0f)));
        }
        List<Subject> rankings = operateItem.getRankings();
        if (rankings != null) {
            i11 = rankings.size();
        } else {
            i11 = 0;
        }
        List<Subject> list2 = null;
        if (!HomeTabId.Companion.h(Integer.valueOf(this.f53673e), true) || (rankingData = operateItem.getRankingData()) == null || (perRow = rankingData.getPerRow()) == null || perRow.intValue() != 2) {
            recyclerView.setLayoutManager(new NpaGridLayoutManager(k(), 3));
            List<Subject> rankings2 = operateItem.getRankings();
            if (rankings2 != null) {
                list2 = rankings2.subList(0, i11 - (i11 % 3));
            }
            if (list2 == null || (list = CollectionsKt.U0(list2)) == null) {
                list = new ArrayList();
            }
            baseQuickAdapter = new RankingAdapter(list);
        } else {
            recyclerView.setLayoutManager(new NpaGridLayoutManager(k(), 2));
            baseQuickAdapter = new t(0, this.f53673e, 1, (DefaultConstructorMarker) null);
            List<Subject> rankings3 = operateItem.getRankings();
            if (rankings3 != null) {
                list2 = rankings3.subList(0, i11 - (i11 % 2));
            }
            baseQuickAdapter.n1(list2);
        }
        G(baseQuickAdapter, operateItem);
        recyclerView.setAdapter(baseQuickAdapter);
    }

    public int l() {
        return PostItemType.OP_RANKING.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_ranking;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        D();
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        J();
    }
}
