package com.transsion.home.adapter.trending;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.c;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.suboperate.provider.w;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider;
import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider;
import com.transsion.home.adapter.trending.provider.b0;
import com.transsion.home.adapter.trending.provider.h;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.adapter.trending.provider.k;
import com.transsion.home.adapter.trending.provider.l;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.adapter.trending.provider.p;
import com.transsion.home.adapter.trending.provider.q;
import com.transsion.home.adapter.trending.provider.q0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import r6.f;
import r6.i;
import rl.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B]\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000e2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010&R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0017\u00102\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101RC\u0010;\u001a*\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020503j\u0014\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000205`68FX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/transsion/home/adapter/trending/b;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/bean/OperateItem;", "Lr6/i;", "Lhl/b;", "exposureHelper", "Lcom/transsion/home/preload/b;", "xmlPreloadImp", "Lcom/transsion/home/fragment/tab/TrendingFragment;", "fragment", "Lcom/transsion/home/viewmodel/TrendingViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "onAppointmentCLick", "isTablet", "", "gridCount", "<init>", "(Lhl/b;Lcom/transsion/home/preload/b;Lcom/transsion/home/fragment/tab/TrendingFragment;Lcom/transsion/home/viewmodel/TrendingViewModel;Lkotlin/jvm/functions/Function1;ZI)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "", "list", "n1", "(Ljava/util/Collection;)V", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lhl/b;", "H", "Z", "I", "Lkotlin/Function0;", "J", "Lkotlin/jvm/functions/Function0;", "R1", "()Lkotlin/jvm/functions/Function0;", "U1", "(Lkotlin/jvm/functions/Function0;)V", "retryListener", "K", "T1", "()Z", "isGridTrendingAdapter", "Ljava/util/HashMap;", "", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lkotlin/collections/HashMap;", "L", "Lkotlin/Lazy;", "S1", "()Ljava/util/HashMap;", "supportProviders", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class b extends BaseProviderMultiAdapter<OperateItem> implements i {
    public static final int M = 8;
    private final hl.b G;
    private final boolean H;
    private final int I;
    private Function0<Unit> J;
    private final boolean K = e.f63050a.b().getBoolean("trending_operation_grid_feeds", true);
    private final Lazy L;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53792a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.moviedetailapi.bean.PostItemType[] r0 = com.transsion.moviedetailapi.bean.PostItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.RANKING_MOVIE_HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.BANNER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f53792a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.b.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(hl.b bVar, com.transsion.home.preload.b bVar2, TrendingFragment trendingFragment, TrendingViewModel trendingViewModel, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, boolean z10, int i11) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(trendingFragment, "fragment");
        Intrinsics.h(function1, "onAppointmentCLick");
        this.G = bVar;
        this.H = z10;
        this.I = i11;
        this.L = LazyKt.b(new a(trendingFragment, bVar2, this, function1, trendingViewModel));
        Collection<BaseItemProvider> values = S1().values();
        Intrinsics.g(values, "<get-values>(...)");
        for (BaseItemProvider next : values) {
            Intrinsics.g(next, "next(...)");
            F1(next);
        }
    }

    /* access modifiers changed from: private */
    public static final HashMap V1(TrendingFragment trendingFragment, com.transsion.home.preload.b bVar, b bVar2, Function1 function1, TrendingViewModel trendingViewModel) {
        TrendingFragment trendingFragment2 = trendingFragment;
        com.transsion.home.preload.b bVar3 = bVar;
        b bVar4 = bVar2;
        HomeTabId homeTabId = HomeTabId.Trending;
        com.transsion.home.adapter.suboperate.provider.i iVar = new com.transsion.home.adapter.suboperate.provider.i(homeTabId.getValue(), trendingFragment2);
        trendingFragment.getLifecycle().a(iVar);
        SubHorizontalBannerProvider subHorizontalBannerProvider = new SubHorizontalBannerProvider(homeTabId.getValue(), trendingFragment2);
        trendingFragment.getLifecycle().a(subHorizontalBannerProvider);
        p pVar = new p(1, bVar3, false, bVar4.H);
        Pair a11 = TuplesKt.a(PostItemType.GRID_SUBJECT.getValue(), new l(bVar4.I));
        Pair a12 = TuplesKt.a(PostItemType.OP_SUBJECTS_MOVIE.getValue(), pVar);
        Pair a13 = TuplesKt.a(PostItemType.RANKING_MOVIE_HORIZONTAL.getValue(), pVar);
        Pair a14 = TuplesKt.a(PostItemType.BANNER.getValue(), iVar);
        Pair a15 = TuplesKt.a(PostItemType.OP_RANKING.getValue(), new q(bVar3));
        Pair a16 = TuplesKt.a(PostItemType.TRENDING_NATIVE_AD.getValue(), new q0());
        Pair a17 = TuplesKt.a(PostItemType.NO_NETWORK.getValue(), new k());
        Pair a18 = TuplesKt.a(PostItemType.FILTER.getValue(), new w(Integer.valueOf(homeTabId.getValue()), bVar4.H));
        Pair a19 = TuplesKt.a(PostItemType.CUSTOM_DATA.getValue(), new com.transsion.home.adapter.suboperate.provider.k(homeTabId.getValue(), bVar4.H));
        Pair a20 = TuplesKt.a(PostItemType.APPOINTMENT_LIST.getValue(), new c(function1, homeTabId.getValue()));
        Pair a21 = TuplesKt.a(PostItemType.FEEDS_TITLE.getValue(), new r0());
        Pair pair = a20;
        Pair a22 = TuplesKt.a(PostItemType.SPORT_LIVE.getValue(), new h0(homeTabId.getValue(), bVar4.H));
        Pair a23 = TuplesKt.a(PostItemType.ROOM.getValue(), new RoomProvider(trendingFragment2, trendingViewModel));
        Pair a24 = TuplesKt.a(PostItemType.SINGLE_IMAGE.getValue(), new b0());
        Pair pair2 = a24;
        return MapsKt.j(a11, a12, a13, a14, a15, a16, a17, a18, a19, pair, a21, a22, a23, pair2, TuplesKt.a(PostItemType.HORIZONTAL_BANNER.getValue(), subHorizontalBannerProvider), TuplesKt.a(PostItemType.SINGLE_SUBJECT.getValue(), new SubjectSingleImgItemProvider(bVar4.H)), TuplesKt.a(PostItemType.SUBJECT.getValue(), new SubjectItemProvider(bVar4.H)), TuplesKt.a(PostItemType.POST_LIST.getValue(), new k0(homeTabId.getValue(), bVar4.H)), TuplesKt.a(PostItemType.RANKING_LIST_MULTI_TAB.getValue(), new l0(homeTabId.getValue(), bVar4.H)), TuplesKt.a(PostItemType.PREFERENCES.getValue(), new com.transsion.home.adapter.trending.provider.e()), TuplesKt.a(PostItemType.MEMBER_BANNER.getValue(), new h("trending/vip_entry")));
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        hl.b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            bVar.h((LinearLayoutManager) layoutManager, bindingAdapterPosition, true);
        }
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.String] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int N1(java.util.List<com.transsion.home.bean.OperateItem> r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.Object r7 = r7.get(r8)
            com.transsion.home.bean.OperateItem r7 = (com.transsion.home.bean.OperateItem) r7
            com.transsion.moviedetailapi.bean.PostItemType$a r8 = com.transsion.moviedetailapi.bean.PostItemType.Companion
            java.lang.String r0 = r7.getType()
            if (r0 != 0) goto L_0x0015
            java.lang.String r0 = ""
        L_0x0015:
            com.transsion.moviedetailapi.bean.PostItemType r8 = r8.a(r0)
            r0 = -1
            if (r8 != 0) goto L_0x001e
            r1 = r0
            goto L_0x0026
        L_0x001e:
            int[] r1 = com.transsion.home.adapter.trending.b.a.f53792a
            int r2 = r8.ordinal()
            r1 = r1[r2]
        L_0x0026:
            if (r1 == r0) goto L_0x0123
            r0 = 1
            r2 = 0
            if (r1 == r0) goto L_0x00af
            r3 = 2
            if (r1 == r3) goto L_0x009f
            r0 = 3
            if (r1 == r0) goto L_0x007d
            java.util.HashMap r7 = r6.S1()
            java.lang.String r0 = r8.getValue()
            boolean r7 = r7.containsKey(r0)
            if (r7 != 0) goto L_0x0077
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r7 = r8.name()
            int r8 = r8.ordinal()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "unregistered itemType: "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = "("
            r1.append(r7)
            r1.append(r8)
            java.lang.String r7 = "), fallback to SUBJECT"
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "TrendingAdapter"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
            return r7
        L_0x0077:
            int r7 = r8.ordinal()
            goto L_0x0129
        L_0x007d:
            com.transsion.home.bean.BannerBean r7 = r7.getBanner()
            if (r7 == 0) goto L_0x0087
            java.lang.String r2 = r7.getStyle()
        L_0x0087:
            java.lang.String r7 = "HORIZONTAL"
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r2, r7)
            if (r7 == 0) goto L_0x0097
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.HORIZONTAL_BANNER
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x0097:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.BANNER
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x009f:
            com.transsion.home.bean.RankingData r8 = new com.transsion.home.bean.RankingData
            r8.<init>(r2, r0, r0, r2)
            r7.setRankingData(r8)
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.OP_SUBJECTS_MOVIE
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x00af:
            boolean r8 = r6.K
            if (r8 == 0) goto L_0x00bb
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.GRID_SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x00bb:
            com.transsion.moviedetailapi.bean.Subject r8 = r7.getFeedsSubject()
            if (r8 == 0) goto L_0x00c6
            com.transsion.moviedetailapi.bean.Cover r8 = r8.getCover()
            goto L_0x00c7
        L_0x00c6:
            r8 = r2
        L_0x00c7:
            com.transsion.moviedetailapi.bean.Subject r0 = r7.getFeedsSubject()
            if (r0 == 0) goto L_0x00dc
            com.transsion.moviedetailapi.bean.Trailer r0 = r0.getTrailer()
            if (r0 == 0) goto L_0x00dc
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 != 0) goto L_0x00da
            goto L_0x00dc
        L_0x00da:
            r2 = r0
            goto L_0x00e6
        L_0x00dc:
            com.transsion.moviedetailapi.bean.Subject r7 = r7.getFeedsSubject()
            if (r7 == 0) goto L_0x00e6
            com.transsion.moviedetailapi.bean.Cover r2 = r7.getStills()
        L_0x00e6:
            if (r2 == 0) goto L_0x011c
            if (r8 == 0) goto L_0x0115
            java.lang.Integer r7 = r2.getSize()
            java.lang.Integer r0 = r8.getSize()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
            if (r7 == 0) goto L_0x0115
            java.lang.Integer r7 = r2.getHeight()
            java.lang.Integer r0 = r8.getHeight()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
            if (r7 == 0) goto L_0x0115
            java.lang.Integer r7 = r2.getWidth()
            java.lang.Integer r8 = r8.getWidth()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0115
            goto L_0x011c
        L_0x0115:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x011c:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SINGLE_SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0129
        L_0x0123:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
        L_0x0129:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.b.N1(java.util.List, int):int");
    }

    public final Function0<Unit> R1() {
        return this.J;
    }

    public final HashMap<String, BaseItemProvider> S1() {
        return (HashMap) this.L.getValue();
    }

    public final boolean T1() {
        return this.K;
    }

    public final void U1(Function0<Unit> function0) {
        this.J = function0;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }

    public void n1(Collection<OperateItem> collection) {
        Collection<OperateItem> collection2;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (collection == null) {
            collection2 = new ArrayList<>();
        } else {
            collection2 = collection;
        }
        arrayList2.addAll(collection2);
        if (collection != null) {
            for (OperateItem operateItem : collection) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (Intrinsics.c(operateItem.getType(), PostItemType.RANKING_LIST_MULTI_TAB.getValue())) {
                        RankingListData rankingListData = operateItem.getRankingListData();
                        if (rankingListData == null) {
                            arrayList2.remove(operateItem);
                            a.C0299a.f(lg.a.f27369a, "SubTabViewModel", "remove NEW_STYLE_RANKING: rankingListData is null", false, 4, (Object) null);
                        } else {
                            List<RankingListItem> items = rankingListData.getItems();
                            if (items != null) {
                                arrayList = new ArrayList();
                                for (Object next : items) {
                                    RankingListItem rankingListItem = (RankingListItem) next;
                                    List<Subject> subjects = rankingListItem.getSubjects();
                                    boolean z10 = false;
                                    if (subjects != null && (!subjects.isEmpty())) {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        a.C0299a.f(lg.a.f27369a, "SubTabViewModel", "remove RankingListItem with empty subjects: " + rankingListItem.getTitle(), false, 4, (Object) null);
                                    }
                                    if (z10) {
                                        arrayList.add(next);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            rankingListData.setItems(arrayList);
                            if (arrayList == null || arrayList.isEmpty()) {
                                arrayList2.remove(operateItem);
                                a.C0299a.f(lg.a.f27369a, "SubTabViewModel", "remove NEW_STYLE_RANKING: items is empty after filtering", false, 4, (Object) null);
                            }
                        }
                    }
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Throwable r02 = Result.m4exceptionOrNullimpl(obj);
                if (r02 != null) {
                    a.C0299a.f(lg.a.f27369a, "SubTabViewModel", "setList error: " + r02.getMessage(), false, 4, (Object) null);
                }
            }
        }
        super.n1(arrayList2);
    }
}
