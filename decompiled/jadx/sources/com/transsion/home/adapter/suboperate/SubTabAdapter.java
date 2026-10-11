package com.transsion.home.adapter.suboperate;

import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.adapter.operateUGC.provider.f0;
import com.transsion.home.adapter.operateUGC.provider.j;
import com.transsion.home.adapter.operateUGC.provider.l;
import com.transsion.home.adapter.operateUGC.provider.p;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.home.adapter.operateUGC.provider.w;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.adapter.suboperate.provider.k;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.q;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.trending.provider.b0;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.adapter.trending.provider.h;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.preload.b;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import r6.f;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B}\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010?\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/transsion/home/adapter/suboperate/SubTabAdapter;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/bean/OperateItem;", "Lr6/i;", "", "typeList", "Lkotlin/Function1;", "", "", "onAppointmentCLick", "Lcom/transsion/home/fragment/tab/SubTabFragment;", "fragment", "", "tabId", "Lcom/transsion/home/preload/b;", "xmlPreloadImp", "onPositionScroll", "isTablet", "gridCount", "isUGCVideoMode", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/transsion/home/fragment/tab/SubTabFragment;ILcom/transsion/home/preload/b;Lkotlin/jvm/functions/Function1;ZIZ)V", "U1", "()V", "", "list", "n1", "(Ljava/util/Collection;)V", "data", "position", "N1", "(Ljava/util/List;I)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onDetachedFromRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "I", "H", "Lkotlin/jvm/functions/Function1;", "S1", "()Lkotlin/jvm/functions/Function1;", "V1", "(Lkotlin/jvm/functions/Function1;)V", "Z", "", "", "J", "Ljava/util/List;", "supportTypes", "Lkotlinx/coroutines/t1;", "K", "Lkotlinx/coroutines/t1;", "mObserveJob", "Lcom/transsion/home/adapter/trending/provider/e;", "L", "Lcom/transsion/home/adapter/trending/provider/e;", "T1", "()Lcom/transsion/home/adapter/trending/provider/e;", "preferencesProvider", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubTabAdapter extends BaseProviderMultiAdapter<OperateItem> implements i {
    public static final int M = 8;
    private final int G;
    private Function1<? super Integer, Unit> H;
    private final boolean I;
    private final List<String> J = new ArrayList();
    private t1 K;
    private final e L;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53537a;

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
                f53537a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.SubTabAdapter.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubTabAdapter(List<OperateItem> list, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, SubTabFragment subTabFragment, int i11, b bVar, Function1<? super Integer, Unit> function12, boolean z10, int i12, boolean z11) {
        super(CollectionsKt.U0(list));
        Intrinsics.h(list, "typeList");
        Intrinsics.h(function1, "onAppointmentCLick");
        Intrinsics.h(subTabFragment, "fragment");
        this.G = i11;
        this.H = function12;
        this.I = z11;
        e eVar = new e();
        this.L = eVar;
        a aVar = new a(this);
        if (z11) {
            c cVar = new c(i11, subTabFragment);
            subTabFragment.getLifecycle().a(cVar);
            aVar.invoke(PostItemType.UGC_BANNER.getValue(), cVar);
            aVar.invoke(PostItemType.UGC_MOVIE_RANK.getValue(), new p(i11, z10));
            aVar.invoke(PostItemType.UGC_MUSIC_RANK.getValue(), new s(i11));
            aVar.invoke(PostItemType.UGC_FILTER.getValue(), new j(Integer.valueOf(i11), z10));
            aVar.invoke(PostItemType.HASH_TAG.getValue(), new l(Integer.valueOf(i11)));
            aVar.invoke(PostItemType.UGC_RANKING_LIST.getValue(), new w(i11));
            aVar.invoke(PostItemType.UGC_VERTICAL_OPT_LIST.getValue(), new f0(i11));
            aVar.invoke(PostItemType.TRENDING_FEES_GRID.getValue(), new FeedsGridUGCProvider(i12, i11));
            aVar.invoke(PostItemType.TRENDING_FEES_BIG.getValue(), new FeedsBigUGCProvider(i11));
            aVar.invoke(PostItemType.UGC_CUSTOM.getValue(), new k(i11, z10));
            aVar.invoke(PostItemType.FEEDS_TITLE.getValue(), new r0());
            aVar.invoke(PostItemType.TRENDING_NATIVE_AD.getValue(), new com.transsion.home.adapter.suboperate.provider.a());
            aVar.invoke(PostItemType.UGC_SPORT_LIVE.getValue(), new h0(i11, z10));
            aVar.invoke(PostItemType.UGC_SINGLE_IMAGE.getValue(), new b0());
            aVar.invoke(PostItemType.PREFERENCES.getValue(), eVar);
            aVar.invoke(PostItemType.MEMBER_BANNER.getValue(), new h("home/vip_banner"));
            return;
        }
        com.transsion.home.adapter.suboperate.provider.i iVar = new com.transsion.home.adapter.suboperate.provider.i(i11, subTabFragment);
        subTabFragment.getLifecycle().a(iVar);
        SubHorizontalBannerProvider subHorizontalBannerProvider = new SubHorizontalBannerProvider(i11, subTabFragment);
        subTabFragment.getLifecycle().a(subHorizontalBannerProvider);
        SubMyCourseProvider subMyCourseProvider = new SubMyCourseProvider(i11);
        subTabFragment.getLifecycle().a(subMyCourseProvider);
        com.transsion.home.adapter.trending.provider.p pVar = new com.transsion.home.adapter.trending.provider.p(i11, bVar, true, z10);
        aVar.invoke(PostItemType.HORIZONTAL_BANNER.getValue(), subHorizontalBannerProvider);
        aVar.invoke(PostItemType.BANNER.getValue(), iVar);
        aVar.invoke(PostItemType.FILTER.getValue(), new com.transsion.home.adapter.suboperate.provider.w(Integer.valueOf(i11), z10));
        aVar.invoke(PostItemType.APPOINTMENT_LIST.getValue(), new com.transsion.home.adapter.suboperate.provider.c(function1, i11));
        aVar.invoke(PostItemType.CUSTOM_DATA.getValue(), new k(i11, z10));
        aVar.invoke(PostItemType.SUBJECT.getValue(), new q(i11, z10));
        aVar.invoke(PostItemType.SINGLE_SUBJECT.getValue(), new SubFeedsSingleImageProvider(i11, z10));
        aVar.invoke(PostItemType.EDUCATION_SUBJECT.getValue(), new SubFeedsEducationProvider(i11));
        aVar.invoke(PostItemType.TRENDING_NATIVE_AD.getValue(), new com.transsion.home.adapter.suboperate.provider.a());
        aVar.invoke(PostItemType.OP_SUBJECTS_MOVIE.getValue(), pVar);
        aVar.invoke(PostItemType.RANKING_MOVIE_HORIZONTAL.getValue(), pVar);
        aVar.invoke(PostItemType.MY_COURSE.getValue(), subMyCourseProvider);
        aVar.invoke(PostItemType.FEEDS_TITLE.getValue(), new r0());
        aVar.invoke(PostItemType.OP_RANKING.getValue(), new SubRankingProvider(i11));
        aVar.invoke(PostItemType.RANKING_LIST.getValue(), new SubRankListProvider(i11));
        aVar.invoke(PostItemType.RANKING_LIST_MUSIC.getValue(), new com.transsion.home.adapter.suboperate.provider.b0(i11, z10));
        aVar.invoke(PostItemType.RANKING_LIST_MULTI_TAB.getValue(), new l0(i11, z10));
        aVar.invoke(PostItemType.PREFERENCES.getValue(), eVar);
        aVar.invoke(PostItemType.POST_LIST.getValue(), new k0(i11, z10));
        aVar.invoke(PostItemType.MEMBER_BANNER.getValue(), new h("home/vip_banner"));
    }

    /* access modifiers changed from: private */
    public static final Unit R1(SubTabAdapter subTabAdapter, String str, BaseItemProvider baseItemProvider) {
        Intrinsics.h(str, "key");
        Intrinsics.h(baseItemProvider, "provider");
        subTabAdapter.J.add(str);
        subTabAdapter.F1(baseItemProvider);
        return Unit.f74408a;
    }

    private final void U1() {
        if (HomeTabId.Companion.h(Integer.valueOf(this.G), true)) {
            this.K = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubTabAdapter$registerCourse$1(this, (Continuation<? super SubTabAdapter$registerCourse$1>) null), 3, (Object) null);
        }
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        Function1<? super Integer, Unit> function1 = this.H;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(bindingAdapterPosition));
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
            boolean r0 = r6.I
            if (r0 == 0) goto L_0x0040
            if (r8 == 0) goto L_0x0040
            com.transsion.moviedetailapi.bean.PostItemType r0 = com.transsion.moviedetailapi.bean.PostItemType.UGC_CUSTOM
            if (r8 != r0) goto L_0x002a
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.CUSTOM_DATA
            int r7 = r7.ordinal()
            return r7
        L_0x002a:
            com.transsion.moviedetailapi.bean.PostItemType r0 = com.transsion.moviedetailapi.bean.PostItemType.UGC_SINGLE_IMAGE
            if (r8 != r0) goto L_0x0035
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SINGLE_IMAGE
            int r7 = r7.ordinal()
            return r7
        L_0x0035:
            com.transsion.moviedetailapi.bean.PostItemType r0 = com.transsion.moviedetailapi.bean.PostItemType.UGC_SPORT_LIVE
            if (r8 != r0) goto L_0x0040
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SPORT_LIVE
            int r7 = r7.ordinal()
            return r7
        L_0x0040:
            r0 = -1
            if (r8 != 0) goto L_0x0045
            r1 = r0
            goto L_0x004d
        L_0x0045:
            int[] r1 = com.transsion.home.adapter.suboperate.SubTabAdapter.a.f53537a
            int r2 = r8.ordinal()
            r1 = r1[r2]
        L_0x004d:
            if (r1 == r0) goto L_0x0151
            r0 = 1
            r2 = 0
            if (r1 == r0) goto L_0x00d4
            r3 = 2
            if (r1 == r3) goto L_0x00c4
            r0 = 3
            if (r1 == r0) goto L_0x00a2
            java.util.List<java.lang.String> r7 = r6.J
            java.lang.String r0 = r8.getValue()
            boolean r7 = r7.contains(r0)
            if (r7 != 0) goto L_0x009c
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
            java.lang.String r1 = "SubTabAdapter"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
            return r7
        L_0x009c:
            int r7 = r8.ordinal()
            goto L_0x0157
        L_0x00a2:
            com.transsion.home.bean.BannerBean r7 = r7.getBanner()
            if (r7 == 0) goto L_0x00ac
            java.lang.String r2 = r7.getStyle()
        L_0x00ac:
            java.lang.String r7 = "HORIZONTAL"
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r2, r7)
            if (r7 == 0) goto L_0x00bc
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.HORIZONTAL_BANNER
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x00bc:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.BANNER
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x00c4:
            com.transsion.home.bean.RankingData r8 = new com.transsion.home.bean.RankingData
            r8.<init>(r2, r0, r0, r2)
            r7.setRankingData(r8)
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.OP_SUBJECTS_MOVIE
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x00d4:
            com.transsion.moviedetailapi.bean.Subject r8 = r7.getFeedsSubject()
            if (r8 == 0) goto L_0x00df
            com.transsion.moviedetailapi.bean.Cover r8 = r8.getCover()
            goto L_0x00e0
        L_0x00df:
            r8 = r2
        L_0x00e0:
            com.transsion.moviedetailapi.bean.Subject r1 = r7.getFeedsSubject()
            if (r1 == 0) goto L_0x00f5
            com.transsion.moviedetailapi.bean.Trailer r1 = r1.getTrailer()
            if (r1 == 0) goto L_0x00f5
            com.transsion.moviedetailapi.bean.Cover r1 = r1.getCover()
            if (r1 != 0) goto L_0x00f3
            goto L_0x00f5
        L_0x00f3:
            r2 = r1
            goto L_0x00ff
        L_0x00f5:
            com.transsion.moviedetailapi.bean.Subject r7 = r7.getFeedsSubject()
            if (r7 == 0) goto L_0x00ff
            com.transsion.moviedetailapi.bean.Cover r2 = r7.getStills()
        L_0x00ff:
            com.transsion.home.enum.HomeTabId$a r7 = com.transsion.home.p000enum.HomeTabId.Companion
            int r1 = r6.G
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r7 = r7.h(r1, r0)
            if (r7 == 0) goto L_0x0114
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.EDUCATION_SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x0114:
            if (r2 == 0) goto L_0x014a
            if (r8 == 0) goto L_0x0143
            java.lang.Integer r7 = r2.getSize()
            java.lang.Integer r0 = r8.getSize()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
            if (r7 == 0) goto L_0x0143
            java.lang.Integer r7 = r2.getHeight()
            java.lang.Integer r0 = r8.getHeight()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
            if (r7 == 0) goto L_0x0143
            java.lang.Integer r7 = r2.getWidth()
            java.lang.Integer r8 = r8.getWidth()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0143
            goto L_0x014a
        L_0x0143:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x014a:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SINGLE_SUBJECT
            int r7 = r7.ordinal()
            goto L_0x0157
        L_0x0151:
            com.transsion.moviedetailapi.bean.PostItemType r7 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r7 = r7.ordinal()
        L_0x0157:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.SubTabAdapter.N1(java.util.List, int):int");
    }

    public final Function1<Integer, Unit> S1() {
        return this.H;
    }

    public final e T1() {
        return this.L;
    }

    public final void V1(Function1<? super Integer, Unit> function1) {
        this.H = function1;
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
                if (!CollectionsKt.b0(this.J, operateItem.getType())) {
                    arrayList2.remove(operateItem);
                    a.C0299a.f(lg.a.f27369a, "SubTabViewModel", "remove unSupport operate " + operateItem.getType(), false, 4, (Object) null);
                }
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
        U1();
        super.n1(arrayList2);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        t1 t1Var = this.K;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
