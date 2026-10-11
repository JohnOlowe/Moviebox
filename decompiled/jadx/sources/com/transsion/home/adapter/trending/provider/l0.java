package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.therouter.TheRouter;
import com.transsion.baselib.exposure.ExposureType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.f;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lg.a;
import rl.h;
import rl.j;

/* compiled from: source */
public final class l0 extends BaseItemProvider {

    /* renamed from: i  reason: collision with root package name */
    public static final a f53905i = new a((DefaultConstructorMarker) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f53906j = 8;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f53907e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53908f;

    /* renamed from: g  reason: collision with root package name */
    private sj.b f53909g;

    /* renamed from: h  reason: collision with root package name */
    private final e f53910h = new e();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NewStyleRankContentAdapter f53911a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l0 f53912b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ OperateItem f53913c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ j f53914d;

        b(NewStyleRankContentAdapter newStyleRankContentAdapter, l0 l0Var, OperateItem operateItem, j jVar) {
            this.f53911a = newStyleRankContentAdapter;
            this.f53912b = l0Var;
            this.f53913c = operateItem;
            this.f53914d = jVar;
        }

        public void a(int i11, long j11, View view) {
            NewStyleRankContentAdapter newStyleRankContentAdapter = this.f53911a;
            l0 l0Var = this.f53912b;
            OperateItem operateItem = this.f53913c;
            j jVar = this.f53914d;
            try {
                Result.Companion companion = Result.Companion;
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.r(aVar, "StateAwareRankListProvider", new String[]{"content item exposure, position:" + i11 + ", duration:" + j11}, false, 4, (Object) null);
                Subject subject = (Subject) newStyleRankContentAdapter.f0(i11);
                if (subject != null) {
                    HashMap B = l0Var.I(operateItem);
                    if (newStyleRankContentAdapter.getItemViewType(i11) == 100) {
                        B.put("sequence", String.valueOf(i11));
                        B.put("deepkLink", l0Var.J(operateItem, jVar));
                        B.put("module_name", "more");
                    } else {
                        String subjectId = subject.getSubjectId();
                        String str = "";
                        if (subjectId == null) {
                            subjectId = str;
                        }
                        B.put("subject_id", subjectId);
                        B.put("sequence", String.valueOf(i11));
                        Integer subjectType = subject.getSubjectType();
                        if (subjectType != null) {
                            String num = subjectType.toString();
                            if (num != null) {
                                str = num;
                            }
                        }
                        B.put("subject_type", str);
                        B.put("has_resource", String.valueOf(subject.getHasResource()));
                    }
                    i.f61672a.D(SubTabFragment.f54435u.a(l0Var.f53907e), B);
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f53915a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RecyclerView f53916b;

        c(j jVar, RecyclerView recyclerView) {
            this.f53915a = jVar;
            this.f53916b = recyclerView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i11 == 0) {
                j jVar = this.f53915a;
                jVar.d(jVar.a(), this.f53916b);
            }
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f53917a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RecyclerView f53918b;

        d(j jVar, RecyclerView recyclerView) {
            this.f53917a = jVar;
            this.f53918b = recyclerView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i11 == 0) {
                this.f53917a.e(this.f53918b);
            }
        }
    }

    /* compiled from: source */
    public static final class e extends LruCache {
        e() {
            super(20);
        }
    }

    public l0(int i11, boolean z10) {
        this.f53907e = i11;
        this.f53908f = z10;
    }

    private final String E(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String p11 = TheRouter.c("/rank/all").K("category", str).F("tabId", this.f53907e).K("defaultCategory", str).K("rankingListId", str2).p();
        String e11 = com.blankj.utilcode.util.c.e();
        Intrinsics.g(e11, "getAppPackageName(...)");
        return GifImagePreviewActivity.PICTURE_SAVE + "://" + e11 + "?type=" + p11;
    }

    private final String F(int i11, String str, int i12) {
        if (str == null) {
            str = "pos_" + i12;
        }
        return "rank_" + i11 + "_" + str;
    }

    /* access modifiers changed from: private */
    public static final void H(l0 l0Var, OperateItem operateItem, View view) {
        l0Var.M(operateItem);
    }

    /* access modifiers changed from: private */
    public final HashMap I(OperateItem operateItem) {
        String opId = operateItem.getOpId();
        String str = "";
        if (opId == null) {
            opId = str;
        }
        Pair a11 = TuplesKt.a("opt_id", opId);
        String type = operateItem.getType();
        if (type != null) {
            str = type;
        }
        return MapsKt.j(a11, TuplesKt.a("opt_type", str));
    }

    /* access modifiers changed from: private */
    public final String J(OperateItem operateItem, j jVar) {
        List<RankingListItem> list;
        String str;
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData == null || (list = rankingListData.getItems()) == null) {
            list = CollectionsKt.l();
        }
        RankingListData rankingListData2 = operateItem.getRankingListData();
        if (rankingListData2 != null) {
            str = rankingListData2.getRankingListId();
        } else {
            str = null;
        }
        int a11 = jVar.a();
        if (list.isEmpty() || a11 < 0 || a11 >= list.size()) {
            a11 = 0;
        }
        if (a11 < 0 || a11 >= list.size()) {
            return "";
        }
        return E(list.get(a11).getCategoryId(), str);
    }

    private final j K(OperateItem operateItem, BaseViewHolder baseViewHolder) {
        String F = F(this.f53907e, operateItem.getOpId(), baseViewHolder.getBindingAdapterPosition());
        j jVar = (j) this.f53910h.get(F);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j();
        this.f53910h.put(F, jVar2);
        return jVar2;
    }

    private final void L(RecyclerView recyclerView, NewStyleRankContentAdapter newStyleRankContentAdapter, OperateItem operateItem, j jVar) {
        sj.b bVar = new sj.b(0.6f, new b(newStyleRankContentAdapter, this, operateItem, jVar), false, 4, (DefaultConstructorMarker) null);
        bVar.n(1);
        bVar.o(ExposureType.NEST_HORIZONTAL);
        recyclerView.addOnScrollListener(bVar);
        this.f53909g = bVar;
    }

    private final void N(j jVar, OperateItem operateItem) {
        List<RankingListItem> list;
        String str;
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData == null || (list = rankingListData.getItems()) == null) {
            list = CollectionsKt.l();
        }
        RankingListData rankingListData2 = operateItem.getRankingListData();
        if (rankingListData2 != null) {
            str = rankingListData2.getRankingListId();
        } else {
            str = null;
        }
        int a11 = jVar.a();
        if (list.isEmpty() || a11 < 0 || a11 >= list.size()) {
            a11 = 0;
        }
        if (a11 >= 0 && a11 < list.size()) {
            String categoryId = list.get(a11).getCategoryId();
            k.p(TheRouter.c("/rank/all").K("category", categoryId).F("tabId", this.f53907e).K("defaultCategory", categoryId).K("rankingListId", str));
        }
    }

    private final void O(RecyclerView recyclerView, OperateItem operateItem, j jVar) {
        T t11;
        List<RankingListItem> list;
        RecyclerView recyclerView2 = recyclerView;
        j jVar2 = jVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView2.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView2.addItemDecoration(new f(8.0f, 0.0f, 0.0f, 6, (DefaultConstructorMarker) null));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T adapter = recyclerView.getAdapter();
        if (adapter instanceof NewStyleRankContentAdapter) {
            t11 = (NewStyleRankContentAdapter) adapter;
        } else {
            t11 = null;
        }
        objectRef.element = t11;
        if (t11 == null) {
            NewStyleRankContentAdapter newStyleRankContentAdapter = new NewStyleRankContentAdapter(0, operateItem, this.f53907e, false, this.f53908f, 1, (DefaultConstructorMarker) null);
            objectRef.element = newStyleRankContentAdapter;
            recyclerView2.setAdapter(newStyleRankContentAdapter);
        }
        ((NewStyleRankContentAdapter) objectRef.element).w1(new k0(objectRef, this, operateItem, jVar, false));
        int a11 = jVar.a();
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData == null || (list = rankingListData.getItems()) == null) {
            list = CollectionsKt.l();
        }
        Collection collection = list;
        if (!collection.isEmpty() && a11 >= 0 && a11 < collection.size()) {
            List<Subject> subjects = list.get(a11).getSubjects();
            if (subjects == null) {
                subjects = CollectionsKt.l();
            }
            ((NewStyleRankContentAdapter) objectRef.element).n1(subjects);
            jVar2.b(a11, recyclerView2);
        }
        recyclerView.clearOnScrollListeners();
        recyclerView2.addOnScrollListener(new c(jVar2, recyclerView2));
        L(recyclerView2, (NewStyleRankContentAdapter) objectRef.element, operateItem, jVar2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.String} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void P(kotlin.jvm.internal.Ref.ObjectRef r8, com.transsion.home.adapter.trending.provider.l0 r9, com.transsion.home.bean.OperateItem r10, rl.j r11, boolean r12, com.chad.library.adapter.base.BaseQuickAdapter r13, android.view.View r14, int r15) {
        /*
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            T r13 = r8.element
            com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter r13 = (com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter) r13
            java.util.List r13 = r13.getData()
            if (r13 != 0) goto L_0x0013
            return
        L_0x0013:
            int r14 = r13.size()
            if (r15 < r14) goto L_0x001a
            return
        L_0x001a:
            java.lang.Object r13 = kotlin.collections.CollectionsKt.l0(r13, r15)
            com.transsion.moviedetailapi.bean.Subject r13 = (com.transsion.moviedetailapi.bean.Subject) r13
            if (r13 != 0) goto L_0x0023
            return
        L_0x0023:
            java.util.HashMap r14 = r9.I(r10)
            com.chad.library.adapter.base.BaseProviderMultiAdapter r0 = r9.g()
            r1 = 0
            if (r0 == 0) goto L_0x003d
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x003d
            int r0 = r0.indexOf(r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x003e
        L_0x003d:
            r0 = r1
        L_0x003e:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "sequence"
            r14.put(r2, r0)
            java.lang.String r0 = r9.J(r10, r11)
            T r3 = r8.element
            com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter r3 = (com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter) r3
            int r3 = r3.getItemViewType(r15)
            r4 = 100
            java.lang.String r5 = ""
            java.lang.String r6 = "deepkLink"
            if (r3 != r4) goto L_0x0076
            r14.put(r6, r0)
            java.lang.String r12 = "module_name"
            java.lang.String r13 = "more"
            r14.put(r12, r13)
            hj.i r12 = hj.i.f61672a
            com.transsion.home.fragment.tab.SubTabFragment$a r13 = com.transsion.home.fragment.tab.SubTabFragment.f54435u
            int r3 = r9.f53907e
            java.lang.String r13 = r13.a(r3)
            r12.p(r13, r14)
            r9.N(r11, r10)
            goto L_0x00b8
        L_0x0076:
            java.lang.String r11 = r13.getSubjectId()
            if (r11 != 0) goto L_0x007d
            r11 = r5
        L_0x007d:
            java.lang.String r3 = "subject_id"
            r14.put(r3, r11)
            java.lang.String r11 = java.lang.String.valueOf(r15)
            r14.put(r2, r11)
            java.lang.Integer r11 = r13.getSubjectType()
            if (r11 == 0) goto L_0x0095
            java.lang.String r11 = r11.toString()
            if (r11 != 0) goto L_0x0096
        L_0x0095:
            r11 = r5
        L_0x0096:
            java.lang.String r3 = "subject_type"
            r14.put(r3, r11)
            java.lang.Boolean r11 = r13.getHasResource()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            java.lang.String r3 = "has_resource"
            r14.put(r3, r11)
            hj.i r11 = hj.i.f61672a
            com.transsion.home.fragment.tab.SubTabFragment$a r3 = com.transsion.home.fragment.tab.SubTabFragment.f54435u
            int r7 = r9.f53907e
            java.lang.String r3 = r3.a(r7)
            r11.p(r3, r14)
            r9.S(r13, r15, r10, r12)
        L_0x00b8:
            java.util.HashMap r11 = r9.I(r10)
            com.chad.library.adapter.base.BaseProviderMultiAdapter r12 = r9.g()
            if (r12 == 0) goto L_0x00d0
            java.util.List r12 = r12.getData()
            if (r12 == 0) goto L_0x00d0
            int r10 = r12.indexOf(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
        L_0x00d0:
            java.lang.String r10 = java.lang.String.valueOf(r1)
            r11.put(r2, r10)
            T r8 = r8.element
            com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter r8 = (com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter) r8
            int r8 = r8.getItemViewType(r15)
            if (r8 != r4) goto L_0x00eb
            java.lang.Object r8 = r14.get(r6)
            r0 = r8
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x00eb
            r0 = r5
        L_0x00eb:
            r11.put(r6, r0)
            hj.i r8 = hj.i.f61672a
            com.transsion.home.fragment.tab.SubTabFragment$a r10 = com.transsion.home.fragment.tab.SubTabFragment.f54435u
            int r9 = r9.f53907e
            java.lang.String r9 = r10.a(r9)
            r8.p(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.provider.l0.P(kotlin.jvm.internal.Ref$ObjectRef, com.transsion.home.adapter.trending.provider.l0, com.transsion.home.bean.OperateItem, rl.j, boolean, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    private final void Q(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem, j jVar) {
        com.transsion.home.adapter.suboperate.adapter.a aVar;
        List<RankingListItem> l11;
        Integer num;
        String str;
        List<Object> data;
        RecyclerView recyclerView3 = recyclerView;
        OperateItem operateItem2 = operateItem;
        j jVar2 = jVar;
        int i11 = 0;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof com.transsion.home.adapter.suboperate.adapter.a) {
            aVar = (com.transsion.home.adapter.suboperate.adapter.a) adapter;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            aVar = new com.transsion.home.adapter.suboperate.adapter.a(this.f53907e);
            recyclerView.setAdapter(aVar);
        }
        com.transsion.home.adapter.suboperate.adapter.a aVar2 = aVar;
        RankingListData rankingListData = operateItem.getRankingListData();
        if (rankingListData == null || (l11 = rankingListData.getItems()) == null) {
            l11 = CollectionsKt.l();
        }
        List<RankingListItem> list = l11;
        int a11 = jVar.a();
        if (list.isEmpty() || a11 < 0 || a11 >= list.size()) {
            jVar2.f(0);
        } else {
            i11 = a11;
        }
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem2));
        }
        String valueOf = String.valueOf(num);
        RankingListData rankingListData2 = operateItem.getRankingListData();
        if (rankingListData2 != null) {
            str = rankingListData2.getRankingListId();
        } else {
            str = null;
        }
        for (RankingListItem rankingListItem : list) {
            String categoryId = rankingListItem.getCategoryId();
            HashMap I = I(operateItem2);
            I.put("sequence", valueOf);
            I.put("deepkLink", E(categoryId, str));
            String title = rankingListItem.getTitle();
            if (title == null) {
                title = "";
            }
            I.put("module_name", title);
            I.put("tabId", String.valueOf(this.f53907e));
            i.f61672a.D(SubTabFragment.f54435u.a(this.f53907e), I);
        }
        aVar2.n1(list);
        aVar2.D1(i11);
        aVar2.w1(new j0(recyclerView, list, this, str, operateItem, jVar, recyclerView2, valueOf));
        jVar2.c(recyclerView);
        recyclerView.clearOnScrollListeners();
        recyclerView.addOnScrollListener(new d(jVar2, recyclerView));
    }

    /* access modifiers changed from: private */
    public static final void R(RecyclerView recyclerView, List list, l0 l0Var, String str, OperateItem operateItem, j jVar, RecyclerView recyclerView2, String str2, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        com.transsion.home.adapter.suboperate.adapter.a aVar;
        NewStyleRankContentAdapter newStyleRankContentAdapter;
        List list2 = list;
        l0 l0Var2 = l0Var;
        OperateItem operateItem2 = operateItem;
        j jVar2 = jVar;
        RecyclerView recyclerView3 = recyclerView2;
        String str3 = str2;
        int i12 = i11;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof com.transsion.home.adapter.suboperate.adapter.a) {
            aVar = (com.transsion.home.adapter.suboperate.adapter.a) adapter;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            int C1 = aVar.C1();
            if (i12 >= 0 && i12 < list2.size()) {
                RankingListItem rankingListItem = (RankingListItem) list2.get(i12);
                String E = l0Var2.E(rankingListItem.getCategoryId(), str);
                HashMap I = l0Var2.I(operateItem2);
                I.put("sequence", str3);
                I.put("deepkLink", E);
                String title = rankingListItem.getTitle();
                if (title == null) {
                    title = "";
                }
                I.put("module_name", title);
                I.put("tabId", String.valueOf(l0Var2.f53907e));
                i iVar = i.f61672a;
                SubTabFragment.a aVar2 = SubTabFragment.f54435u;
                iVar.p(aVar2.a(l0Var2.f53907e), I);
                HashMap I2 = l0Var2.I(operateItem2);
                I2.put("sequence", str3);
                I2.put("deepkLink", E);
                iVar.p(aVar2.a(l0Var2.f53907e), I2);
            }
            if (i12 != C1) {
                jVar2.d(C1, recyclerView3);
                jVar2.f(i12);
                aVar.D1(i12);
                if (i12 >= 0 && i12 < list2.size()) {
                    List<Subject> subjects = ((RankingListItem) list2.get(i12)).getSubjects();
                    if (subjects == null) {
                        subjects = CollectionsKt.l();
                    }
                    RecyclerView.Adapter adapter2 = recyclerView2.getAdapter();
                    if (adapter2 instanceof NewStyleRankContentAdapter) {
                        newStyleRankContentAdapter = (NewStyleRankContentAdapter) adapter2;
                    } else {
                        newStyleRankContentAdapter = null;
                    }
                    if (newStyleRankContentAdapter != null) {
                        newStyleRankContentAdapter.n1(subjects);
                    }
                    jVar2.b(i12, recyclerView3);
                }
            }
        }
    }

    private final void S(Subject subject, int i11, OperateItem operateItem, boolean z10) {
        h.f(subject, "ranking_list_multi_tab");
    }

    /* renamed from: G */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tvModuleTitle);
        textView.setText(operateItem.getTitle());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tvRankMore);
        String deepLink = operateItem.getDeepLink();
        if (deepLink == null || deepLink.length() == 0) {
            jg.c.h(textView2);
        } else {
            jg.c.k(textView2);
            i0 i0Var = new i0(this, operateItem);
            textView.setOnClickListener(i0Var);
            textView2.setOnClickListener(i0Var);
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rvContentList);
        j K = K(operateItem, baseViewHolder);
        Q((RecyclerView) baseViewHolder.getView(R$id.rvTabList), recyclerView, operateItem, K);
        O(recyclerView, operateItem, K);
        HashMap I = I(operateItem);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        I.put("sequence", String.valueOf(num));
        String deepLink2 = operateItem.getDeepLink();
        if (deepLink2 == null) {
            deepLink2 = "";
        }
        I.put("deepkLink", deepLink2);
        i.f61672a.D(SubTabFragment.f54435u.a(this.f53907e), I);
    }

    public final void M(OperateItem operateItem) {
        List<Object> data;
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        String deepLink = operateItem.getDeepLink();
        Integer num = null;
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
        HashMap I = I(operateItem);
        BaseProviderMultiAdapter g11 = g();
        if (!(g11 == null || (data = g11.getData()) == null)) {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        I.put("sequence", String.valueOf(num));
        String deepLink2 = operateItem.getDeepLink();
        if (deepLink2 == null) {
            deepLink2 = "";
        }
        I.put("deepkLink", deepLink2);
        I.put("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        i iVar = i.f61672a;
        SubTabFragment.a aVar = SubTabFragment.f54435u;
        iVar.p(aVar.a(this.f53907e), I);
        I.remove("module_name");
        iVar.p(aVar.a(this.f53907e), I);
    }

    public int l() {
        return PostItemType.RANKING_LIST_MULTI_TAB.ordinal();
    }

    public int m() {
        return R$layout.home_item_new_style_ranking;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        a.C0299a.v(lg.a.f27369a, "StateAwareRankListProvider", "onViewAttachedToWindow", false, 4, (Object) null);
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        a.C0299a.v(lg.a.f27369a, "StateAwareRankListProvider", "onViewDetachedFromWindow", false, 4, (Object) null);
        sj.b bVar = this.f53909g;
        if (bVar != null) {
            bVar.f();
        }
    }
}
