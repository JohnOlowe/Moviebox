package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.q;
import com.transsion.home.adapter.suboperate.adapter.r;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ig.f;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SubRankListProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f53663e;

    /* renamed from: f  reason: collision with root package name */
    private t1 f53664f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public OperateItem f53665g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f53666h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public r f53667i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f53668j;

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f53669a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SubRankListProvider f53670b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ RecyclerView f53671c;

        a(n nVar, SubRankListProvider subRankListProvider, RecyclerView recyclerView) {
            this.f53669a = nVar;
            this.f53670b = subRankListProvider;
            this.f53671c = recyclerView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            View findSnapView;
            int i12;
            int i13;
            List<Object> data;
            Intrinsics.h(recyclerView, "recyclerView");
            if (i11 == 0 && (findSnapView = this.f53669a.findSnapView(recyclerView.getLayoutManager())) != null) {
                RecyclerView.m layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    i12 = layoutManager.getPosition(findSnapView);
                } else {
                    i12 = 0;
                }
                r C = this.f53670b.f53667i;
                if (C != null) {
                    C.C1(i12);
                }
                this.f53670b.f53668j = i12;
                if (i12 != 0) {
                    r C2 = this.f53670b.f53667i;
                    if (C2 == null || (data = C2.getData()) == null) {
                        i13 = -1;
                    } else {
                        i13 = data.size();
                    }
                    if (i12 != i13 - 1) {
                        this.f53670b.L(this.f53671c, i12);
                        return;
                    }
                }
                this.f53671c.scrollToPosition(i12);
            }
        }
    }

    public SubRankListProvider(int i11) {
        this.f53663e = i11;
    }

    /* access modifiers changed from: private */
    public static final void G(OperateItem operateItem, View view) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
    }

    private final void H(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        List<RankingListItem> list;
        RecyclerView recyclerView3 = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView3.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView3.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        q qVar = new q(0, operateItem, this.f53663e, 1, (DefaultConstructorMarker) null);
        this.f53666h = qVar;
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData != null) {
            list = rankingListData.getItems();
        } else {
            list = null;
        }
        qVar.n1(list);
        recyclerView3.setAdapter(this.f53666h);
        recyclerView3.scrollToPosition(this.f53668j);
        recyclerView3.setOnFlingListener((RecyclerView.p) null);
        n nVar = new n();
        nVar.attachToRecyclerView(recyclerView3);
        recyclerView3.addOnScrollListener(new a(nVar, this, recyclerView2));
    }

    private final void I(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        List<RankingListItem> list = null;
        r rVar = new r(0, 1, (DefaultConstructorMarker) null);
        this.f53667i = rVar;
        rVar.C1(this.f53668j);
        r rVar2 = this.f53667i;
        if (rVar2 != null) {
            RankingListData rankingListData = operateItem.getRankingListData();
            if (rankingListData != null) {
                list = rankingListData.getItems();
            }
            rVar2.n1(list);
        }
        r rVar3 = this.f53667i;
        if (rVar3 != null) {
            rVar3.w1(new m0(this, recyclerView2, recyclerView));
        }
        recyclerView.setAdapter(this.f53667i);
        recyclerView.scrollToPosition(this.f53668j);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void J(com.transsion.home.adapter.suboperate.provider.SubRankListProvider r1, androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView r3, com.chad.library.adapter.base.BaseQuickAdapter r4, android.view.View r5, int r6) {
        /*
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.h(r4, r0)
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            r1.f53668j = r6
            if (r6 == 0) goto L_0x0025
            com.transsion.home.adapter.suboperate.adapter.q r4 = r1.f53666h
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
            r1.L(r2, r6)
            goto L_0x0028
        L_0x0025:
            r2.scrollToPosition(r6)
        L_0x0028:
            com.transsion.home.adapter.suboperate.adapter.r r2 = r1.f53667i
            if (r2 == 0) goto L_0x0031
            int r1 = r1.f53668j
            r2.C1(r1)
        L_0x0031:
            r3.scrollToPosition(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.provider.SubRankListProvider.J(com.transsion.home.adapter.suboperate.provider.SubRankListProvider, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    private final void K() {
        if (HomeTabId.Companion.h(Integer.valueOf(this.f53663e), true)) {
            this.f53664f = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubRankListProvider$registerCourse$1(this, (Continuation<? super SubRankListProvider$registerCourse$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void L(RecyclerView recyclerView, int i11) {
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

    private final void M() {
        t1 t1Var = this.f53664f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f53664f = null;
    }

    /* renamed from: F */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.f53665g = operateItem;
        baseViewHolder.setText(R$id.sub_operation_ranklist_title_text, (CharSequence) operateItem.getTitle());
        baseViewHolder.getView(R$id.sub_operation_ranklist_title_linear).setOnClickListener(new l0(operateItem));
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
        H(recyclerView, recyclerView2, operateItem);
        I(recyclerView2, recyclerView, operateItem);
    }

    public int l() {
        return PostItemType.RANKING_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_rank_list;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        K();
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        M();
    }
}
