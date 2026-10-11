package com.transsion.home.fragment.tab;

import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesRefreshType;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.fragment.dialog.HomePreferencesDialog;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import lg.a;
import rl.c;

/* compiled from: source */
public abstract class HomePreferencesUiHelperKt {

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f54393a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RecyclerView.m f54394b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f54395c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BaseHomeSubFragment f54396d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ HomePreferencesViewModel f54397e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f54398f;

        a(Ref.BooleanRef booleanRef, RecyclerView.m mVar, Ref.ObjectRef objectRef, BaseHomeSubFragment baseHomeSubFragment, HomePreferencesViewModel homePreferencesViewModel, Ref.IntRef intRef) {
            this.f54393a = booleanRef;
            this.f54394b = mVar;
            this.f54395c = objectRef;
            this.f54396d = baseHomeSubFragment;
            this.f54397e = homePreferencesViewModel;
            this.f54398f = intRef;
        }

        /* access modifiers changed from: private */
        public static final Unit f(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment, List list) {
            Intrinsics.h(list, "selected");
            homePreferencesViewModel.B(homePreferencesConfig);
            homePreferencesViewModel.L(homePreferencesConfig, list);
            c cVar = c.f63044a;
            int e02 = baseHomeSubFragment.e0();
            String d02 = baseHomeSubFragment.d0();
            if (d02 == null) {
                d02 = "";
            }
            cVar.k(e02, d02, homePreferencesConfig, list);
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit g(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
            homePreferencesViewModel.C(homePreferencesConfig);
            c cVar = c.f63044a;
            int e02 = baseHomeSubFragment.e0();
            String d02 = baseHomeSubFragment.d0();
            if (d02 == null) {
                d02 = "";
            }
            cVar.j(e02, d02, homePreferencesConfig);
            return Unit.f74408a;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            int i13;
            Intrinsics.h(recyclerView, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
            super.onScrolled(recyclerView, i11, i12);
            if (!this.f54393a.element && i12 > 0) {
                RecyclerView.m mVar = this.f54394b;
                if (mVar instanceof LinearLayoutManager) {
                    i13 = ((LinearLayoutManager) mVar).findFirstVisibleItemPosition();
                } else if (mVar instanceof StaggeredGridLayoutManager) {
                    int[] D = ((StaggeredGridLayoutManager) mVar).D((int[]) null);
                    Intrinsics.g(D, "findFirstVisibleItemPositions(...)");
                    i13 = ArraysKt.U(D);
                } else {
                    i13 = 0;
                }
                if (this.f54395c.element == null) {
                    String d02 = this.f54396d.d0();
                    if (d02 != null) {
                        this.f54397e.J(d02);
                    } else {
                        return;
                    }
                }
                HomePreferencesConfig homePreferencesConfig = (HomePreferencesConfig) this.f54395c.element;
                if (homePreferencesConfig != null && i13 > this.f54398f.element) {
                    this.f54393a.element = true;
                    HomePreferencesDialog a11 = HomePreferencesDialog.f54019p.a();
                    a11.z0(homePreferencesConfig);
                    c cVar = c.f63044a;
                    int e02 = this.f54396d.e0();
                    String d03 = this.f54396d.d0();
                    if (d03 == null) {
                        d03 = "";
                    }
                    cVar.l(e02, d03, homePreferencesConfig);
                    a11.B0(new g(this.f54397e, homePreferencesConfig, this.f54396d));
                    a11.A0(new h(this.f54397e, homePreferencesConfig, this.f54396d));
                    this.f54397e.D(homePreferencesConfig);
                    a11.l0(this.f54396d, "HomePreferencesDialog");
                }
            }
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54399a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54399a = function1;
        }

        public final Function a() {
            return this.f54399a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f54399a.invoke(obj);
        }
    }

    public static final void f(String str, HomePreferencesViewModel homePreferencesViewModel, List list) {
        String str2 = str;
        HomePreferencesViewModel homePreferencesViewModel2 = homePreferencesViewModel;
        List list2 = list;
        Intrinsics.h(homePreferencesViewModel2, "viewModel");
        Intrinsics.h(list2, "baseList");
        if (str2 != null && !list.isEmpty()) {
            homePreferencesViewModel2.E(str2, list2);
            List t11 = homePreferencesViewModel2.t(str2, list2);
            if (!t11.isEmpty()) {
                for (el.a aVar : CollectionsKt.I0(t11, new HomePreferencesUiHelperKt$applyHomePreferencesInsertToList$$inlined$sortedBy$1())) {
                    int m11 = RangesKt.m(aVar.b(), 0, list.size());
                    OperateItem operateItem = r4;
                    OperateItem operateItem2 = new OperateItem((String) null, PostItemType.PREFERENCES.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                    OperateItem operateItem3 = operateItem;
                    operateItem3.setHomePreferencesConfig(aVar.a());
                    Unit unit = Unit.f74408a;
                    list2.add(m11, operateItem3);
                }
            }
        }
    }

    public static final void g(List list, List list2, List list3) {
        int i11;
        int indexOf;
        HomePreferencesConfig homePreferencesConfig;
        String labelId;
        List<OperateItem> list4 = list;
        List list5 = list2;
        List list6 = list3;
        Intrinsics.h(list4, "data");
        Intrinsics.h(list5, "blockList");
        Intrinsics.h(list6, "instructions");
        if (!list.isEmpty() && !list2.isEmpty() && !list3.isEmpty()) {
            List U0 = CollectionsKt.U0(list4);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (OperateItem operateItem : list4) {
                if (!(!Intrinsics.c(operateItem.getType(), PostItemType.PREFERENCES.getValue()) || (homePreferencesConfig = operateItem.getHomePreferencesConfig()) == null || (labelId = homePreferencesConfig.getLabelId()) == null)) {
                    linkedHashSet.add(labelId);
                }
            }
            for (el.a aVar : CollectionsKt.I0(list6, new HomePreferencesUiHelperKt$applyPreferencesInsertWithBlocksForUgc$$inlined$sortedBy$1())) {
                int m11 = RangesKt.m(aVar.b(), 2, list2.size());
                HomePreferencesConfig a11 = aVar.a();
                if (!linkedHashSet.contains(a11.getLabelId())) {
                    int i12 = 0;
                    if (m11 >= list2.size()) {
                        i11 = U0.size();
                    } else {
                        OperateItem operateItem2 = (OperateItem) list5.get(m11);
                        if (Intrinsics.c(operateItem2.getType(), PostItemType.UGC_PORTRAIT_GRID.getValue())) {
                            Iterator it = U0.iterator();
                            int i13 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i11 = -1;
                                    break;
                                } else if (((OperateItem) it.next()) == operateItem2) {
                                    i11 = i13;
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                            if (i11 < 0) {
                                i11 = U0.size();
                            }
                        } else {
                            OperateItem originalOperateItem = operateItem2.getOriginalOperateItem();
                            if (Intrinsics.c(operateItem2.getType(), PostItemType.FEEDS_TITLE.getValue())) {
                                indexOf = U0.indexOf(operateItem2);
                            } else if (originalOperateItem != null) {
                                Iterator it2 = U0.iterator();
                                int i14 = 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        indexOf = -1;
                                        break;
                                    } else if (((OperateItem) it2.next()).getOriginalOperateItem() == originalOperateItem) {
                                        indexOf = i14;
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                            } else {
                                indexOf = U0.indexOf(operateItem2);
                            }
                            if (i11 < 0) {
                                i11 = U0.size();
                            }
                        }
                    }
                    int i15 = i11 - 1;
                    if (i15 >= 0) {
                        i12 = i15;
                    }
                    a.C0299a.f(lg.a.f27369a, "HomePreferences", "applyPreferencesInsertWithBlocksForUgc, 插入运营位 targetPos:" + i12, false, 4, (Object) null);
                    OperateItem operateItem3 = new OperateItem((String) null, PostItemType.PREFERENCES.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                    operateItem3.setHomePreferencesConfig(aVar.a());
                    Unit unit = Unit.f74408a;
                    U0.add(i12, operateItem3);
                    linkedHashSet.add(a11.getLabelId());
                }
            }
            list.clear();
            list4.addAll(U0);
        }
    }

    public static final void h(BaseHomeSubFragment baseHomeSubFragment, RecyclerView recyclerView, RecyclerView.m mVar, HomePreferencesViewModel homePreferencesViewModel, Function0 function0) {
        RecyclerView recyclerView2 = recyclerView;
        Intrinsics.h(baseHomeSubFragment, "<this>");
        Intrinsics.h(recyclerView2, "recyclerView");
        Intrinsics.h(mVar, "layoutManager");
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        Function0 function02 = function0;
        Intrinsics.h(function02, "currentListSize");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Integer.MAX_VALUE;
        Ref.ObjectRef objectRef2 = objectRef;
        homePreferencesViewModel.v().j(baseHomeSubFragment.getViewLifecycleOwner(), new b(new f(baseHomeSubFragment, booleanRef, objectRef2, intRef, function02)));
        recyclerView2.addOnScrollListener(new a(booleanRef, mVar, objectRef2, baseHomeSubFragment, homePreferencesViewModel, intRef));
    }

    /* access modifiers changed from: private */
    public static final Unit i(BaseHomeSubFragment baseHomeSubFragment, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.IntRef intRef, Function0 function0, Pair pair) {
        int i11;
        int i12;
        T t11 = (HomePreferencesConfig) pair.component2();
        if (!Intrinsics.c((String) pair.component1(), baseHomeSubFragment.d0())) {
            return Unit.f74408a;
        }
        if (booleanRef.element || objectRef.element != null) {
            return Unit.f74408a;
        }
        if (Intrinsics.c(t11.getRefreshType(), HomePreferencesRefreshType.NO_REFRESH.getValue())) {
            objectRef.element = t11;
            Integer pos = t11.getPos();
            if (pos != null) {
                i12 = pos.intValue();
            } else {
                i12 = ((Number) function0.invoke()).intValue();
            }
            intRef.element = RangesKt.m(i12, 0, ((Number) function0.invoke()).intValue());
            return Unit.f74408a;
        }
        objectRef.element = t11;
        Integer pos2 = t11.getPos();
        if (pos2 != null) {
            i11 = pos2.intValue();
        } else {
            i11 = ((Number) function0.invoke()).intValue();
        }
        intRef.element = RangesKt.m(i11, 0, ((Number) function0.invoke()).intValue());
        return Unit.f74408a;
    }

    public static final void j(e eVar, HomePreferencesViewModel homePreferencesViewModel, BaseProviderMultiAdapter baseProviderMultiAdapter, int i11, String str) {
        Intrinsics.h(eVar, "provider");
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        Intrinsics.h(baseProviderMultiAdapter, "adapter");
        Intrinsics.h(str, "tabCode");
        eVar.L(new b(homePreferencesViewModel, i11, str));
        eVar.J(new c(homePreferencesViewModel, i11, str, baseProviderMultiAdapter));
        eVar.K(new d(homePreferencesViewModel, i11, str));
    }

    /* access modifiers changed from: private */
    public static final Unit k(HomePreferencesViewModel homePreferencesViewModel, int i11, String str, HomePreferencesConfig homePreferencesConfig, List list, String str2) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        Intrinsics.h(list, "selectOptions");
        Intrinsics.h(str2, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        homePreferencesViewModel.M(homePreferencesConfig, list, str2);
        c.f63044a.r(i11, str, homePreferencesConfig, list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(HomePreferencesViewModel homePreferencesViewModel, int i11, String str, BaseProviderMultiAdapter baseProviderMultiAdapter, HomePreferencesConfig homePreferencesConfig) {
        String str2;
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        homePreferencesViewModel.C(homePreferencesConfig);
        c.f63044a.p(i11, str, homePreferencesConfig);
        Iterator<Object> it = baseProviderMultiAdapter.getData().iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            OperateItem operateItem = (OperateItem) it.next();
            if (Intrinsics.c(operateItem.getType(), PostItemType.PREFERENCES.getValue())) {
                HomePreferencesConfig homePreferencesConfig2 = operateItem.getHomePreferencesConfig();
                if (homePreferencesConfig2 != null) {
                    str2 = homePreferencesConfig2.getLabelId();
                } else {
                    str2 = null;
                }
                if (Intrinsics.c(str2, homePreferencesConfig.getLabelId())) {
                    break;
                }
            }
            i12++;
        }
        if (i12 >= 0) {
            baseProviderMultiAdapter.C0(i12);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m(HomePreferencesViewModel homePreferencesViewModel, int i11, String str, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        homePreferencesViewModel.D(homePreferencesConfig);
        c.f63044a.q(i11, str, homePreferencesConfig);
        return Unit.f74408a;
    }

    public static final List n(List list) {
        OperateItem operateItem;
        Object obj;
        Intrinsics.h(list, "flatList");
        if (list.isEmpty()) {
            return CollectionsKt.l();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < list.size()) {
            OperateItem operateItem2 = (OperateItem) list.get(i11);
            if (!Intrinsics.c(operateItem2.getType(), PostItemType.TRENDING_MARGIN.getValue())) {
                if (Intrinsics.c(operateItem2.getType(), PostItemType.FEEDS_TITLE.getValue())) {
                    int i12 = i11 + 1;
                    Iterator it = list.subList(i12, list.size()).iterator();
                    while (true) {
                        operateItem = null;
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((OperateItem) obj).getOriginalOperateItem() != null) {
                            break;
                        }
                    }
                    OperateItem operateItem3 = (OperateItem) obj;
                    if (operateItem3 != null) {
                        operateItem = operateItem3.getOriginalOperateItem();
                    }
                    if (operateItem != null) {
                        if (linkedHashSet.add(operateItem)) {
                            arrayList.add(operateItem2);
                        }
                        i11 = i12;
                    }
                }
                OperateItem originalOperateItem = operateItem2.getOriginalOperateItem();
                if (originalOperateItem == null) {
                    originalOperateItem = operateItem2;
                }
                if (linkedHashSet.add(originalOperateItem)) {
                    arrayList.add(operateItem2);
                }
            }
            i11++;
        }
        return arrayList;
    }

    public static final void o(BaseHomeSubFragment baseHomeSubFragment, HomePreferencesViewModel homePreferencesViewModel, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        Intrinsics.h(homePreferencesViewModel, "viewModel");
        Intrinsics.h(baseProviderMultiAdapter, "adapter");
        homePreferencesViewModel.u().j(baseHomeSubFragment.getViewLifecycleOwner(), new b(new e(baseHomeSubFragment, baseProviderMultiAdapter)));
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0017: MOVE  (r0v5 java.util.Collection) = (r1v1 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit p(com.transsion.home.fragment.tab.BaseHomeSubFragment r40, com.chad.library.adapter.base.BaseProviderMultiAdapter r41, kotlin.Pair r42) {
        /*
            java.lang.Object r0 = r42.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r42.component2()
            java.util.List r1 = (java.util.List) r1
            java.lang.String r2 = r40.d0()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r0 == 0) goto L_0x0123
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0123
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0023
            goto L_0x0123
        L_0x0023:
            java.util.List r0 = r41.getData()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0032:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0053
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.transsion.home.bean.OperateItem r4 = (com.transsion.home.bean.OperateItem) r4
            java.lang.String r4 = r4.getType()
            com.transsion.moviedetailapi.bean.PostItemType r5 = com.transsion.moviedetailapi.bean.PostItemType.PREFERENCES
            java.lang.String r5 = r5.getValue()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0032
            r2.add(r3)
            goto L_0x0032
        L_0x0053:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x005c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x007a
            java.lang.Object r3 = r2.next()
            com.transsion.home.bean.OperateItem r3 = (com.transsion.home.bean.OperateItem) r3
            com.transsion.home.bean.HomePreferencesConfig r3 = r3.getHomePreferencesConfig()
            if (r3 == 0) goto L_0x0073
            java.lang.String r3 = r3.getLabelId()
            goto L_0x0074
        L_0x0073:
            r3 = 0
        L_0x0074:
            if (r3 == 0) goto L_0x005c
            r0.add(r3)
            goto L_0x005c
        L_0x007a:
            java.util.HashSet r0 = kotlin.collections.CollectionsKt.P0(r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$observeHomePreferencesInsertInstructions$lambda$12$$inlined$sortedBy$1 r2 = new com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$observeHomePreferencesInsertInstructions$lambda$12$$inlined$sortedBy$1
            r2.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt.I0(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L_0x0090:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0120
            java.lang.Object r3 = r1.next()
            el.a r3 = (el.a) r3
            com.transsion.home.bean.HomePreferencesConfig r4 = r3.a()
            java.lang.String r4 = r4.getLabelId()
            boolean r5 = r0.contains(r4)
            if (r5 != 0) goto L_0x011c
            r0.add(r4)
            int r4 = r3.b()
            int r4 = r4 + -1
            int r4 = r4 + r2
            java.util.List r5 = r41.getData()
            int r5 = r5.size()
            r6 = 4
            int r4 = kotlin.ranges.RangesKt.m(r4, r6, r5)
            com.transsion.home.bean.OperateItem r15 = new com.transsion.home.bean.OperateItem
            r5 = r15
            com.transsion.moviedetailapi.bean.PostItemType r6 = com.transsion.moviedetailapi.bean.PostItemType.PREFERENCES
            java.lang.String r7 = r6.getValue()
            r37 = 2147483645(0x7ffffffd, float:NaN)
            r38 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r39 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            com.transsion.home.bean.HomePreferencesConfig r3 = r3.a()
            r5 = r39
            r5.setHomePreferencesConfig(r3)
            kotlin.Unit r3 = kotlin.Unit.f74408a
            r3 = r41
            r3.n(r4, r5)
            int r2 = r2 + 1
            goto L_0x0090
        L_0x011c:
            r3 = r41
            goto L_0x0090
        L_0x0120:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0123:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.HomePreferencesUiHelperKt.p(com.transsion.home.fragment.tab.BaseHomeSubFragment, com.chad.library.adapter.base.BaseProviderMultiAdapter, kotlin.Pair):kotlin.Unit");
    }
}
