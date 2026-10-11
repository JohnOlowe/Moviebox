package com.transsion.home.tv.adapter;

import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.meituan.android.walle.ChannelReader;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.f0;
import com.transsion.home.adapter.operateUGC.provider.j;
import com.transsion.home.adapter.operateUGC.provider.l;
import com.transsion.home.adapter.operateUGC.provider.p;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.adapter.suboperate.provider.b0;
import com.transsion.home.adapter.suboperate.provider.c;
import com.transsion.home.adapter.suboperate.provider.k;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.q;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.suboperate.provider.w;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import r6.h;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010#\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u000f\u0012 \b\u0002\u0010\u0011\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\t2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010.R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R,\u0010\u0011\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0004\u0012\u00020\t0\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00103R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0013078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/transsion/home/tv/adapter/f;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/bean/OperateItem;", "Lr6/i;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "hostFragment", "Lkotlin/Function2;", "Lcom/transsion/home/tv/bean/TvChannelItem;", "", "", "onChannelClick", "tabId", "", "isTablet", "gridCount", "Lkotlin/Function1;", "onPositionScroll", "onAppointmentClick", "Lkotlin/Function0;", "", "firstChannelId", "<init>", "(Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;Lkotlin/jvm/functions/Function2;IZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "list", "n1", "(Ljava/util/Collection;)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "a2", "(I)Z", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onDetachedFromRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "G", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "H", "Lkotlin/jvm/functions/Function2;", "I", "J", "Z", "K", "L", "Lkotlin/jvm/functions/Function1;", "M", "N", "Lkotlin/jvm/functions/Function0;", "", "O", "Ljava/util/Set;", "supportTypes", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f extends BaseProviderMultiAdapter<OperateItem> implements i {
    public static final int P = 8;
    private final BaseHomeSubFragment<?> G;
    private final Function2<TvChannelItem, Integer, Unit> H;
    private final int I;
    private final boolean J;
    private final int K;
    private final Function1<Integer, Unit> L;
    private final Function1<Function1<? super Boolean, Unit>, Unit> M;
    private final Function0<String> N;
    private final Set<String> O;

    /* compiled from: source */
    static final class a implements Function0 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f54676a = new a();

        a() {
        }

        /* renamed from: a */
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54677a;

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
                f54677a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.adapter.f.b.<clinit>():void");
        }
    }

    public f() {
        this((BaseHomeSubFragment) null, (Function2) null, 0, false, 0, (Function1) null, (Function1) null, (Function0) null, 255, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit V1(TvChannelItem tvChannelItem, int i11) {
        Intrinsics.h(tvChannelItem, "<unused var>");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W1(int i11) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X1(Function1 function1) {
        Intrinsics.h(function1, "callback");
        function1.invoke(Boolean.FALSE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y1(f fVar, String str, BaseItemProvider baseItemProvider) {
        Intrinsics.h(str, "key");
        Intrinsics.h(baseItemProvider, "provider");
        fVar.O.add(str);
        fVar.F1(baseItemProvider);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z1(f fVar, TvChannelItem tvChannelItem, int i11) {
        Intrinsics.h(tvChannelItem, ChannelReader.CHANNEL_KEY);
        fVar.H.invoke(tvChannelItem, Integer.valueOf(i11));
        return Unit.f74408a;
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        this.L.invoke(Integer.valueOf(baseViewHolder.getBindingAdapterPosition()));
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.String] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int N1(java.util.List<com.transsion.home.bean.OperateItem> r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.Object r8 = r8.get(r9)
            com.transsion.home.bean.OperateItem r8 = (com.transsion.home.bean.OperateItem) r8
            java.lang.String r9 = r8.getType()
            com.transsion.moviedetailapi.bean.PostItemType r0 = com.transsion.moviedetailapi.bean.PostItemType.TV_CHANNEL_HEADER
            java.lang.String r1 = r0.getValue()
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r1)
            if (r9 == 0) goto L_0x0020
            int r8 = r0.ordinal()
            return r8
        L_0x0020:
            java.lang.String r9 = r8.getType()
            com.transsion.moviedetailapi.bean.PostItemType r0 = com.transsion.moviedetailapi.bean.PostItemType.TV_CHANNEL_ITEM
            java.lang.String r1 = r0.getValue()
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r1)
            if (r9 == 0) goto L_0x0035
            int r8 = r0.ordinal()
            return r8
        L_0x0035:
            com.transsion.moviedetailapi.bean.PostItemType$a r9 = com.transsion.moviedetailapi.bean.PostItemType.Companion
            java.lang.String r1 = r8.getType()
            if (r1 != 0) goto L_0x003f
            java.lang.String r1 = ""
        L_0x003f:
            com.transsion.moviedetailapi.bean.PostItemType r9 = r9.a(r1)
            com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.UGC_CUSTOM
            if (r9 != r1) goto L_0x004e
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.CUSTOM_DATA
            int r8 = r8.ordinal()
            return r8
        L_0x004e:
            com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.UGC_SINGLE_IMAGE
            if (r9 != r1) goto L_0x0059
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.SINGLE_IMAGE
            int r8 = r8.ordinal()
            return r8
        L_0x0059:
            com.transsion.moviedetailapi.bean.PostItemType r1 = com.transsion.moviedetailapi.bean.PostItemType.UGC_SPORT_LIVE
            if (r9 != r1) goto L_0x0064
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.SPORT_LIVE
            int r8 = r8.ordinal()
            return r8
        L_0x0064:
            r1 = -1
            if (r9 != 0) goto L_0x0069
            r2 = r1
            goto L_0x0071
        L_0x0069:
            int[] r2 = com.transsion.home.tv.adapter.f.b.f54677a
            int r3 = r9.ordinal()
            r2 = r2[r3]
        L_0x0071:
            if (r2 == r1) goto L_0x0173
            r1 = 1
            r3 = 0
            if (r2 == r1) goto L_0x00f6
            r4 = 2
            if (r2 == r4) goto L_0x00e6
            r1 = 3
            if (r2 == r1) goto L_0x00c4
            java.util.Set<java.lang.String> r8 = r7.O
            java.lang.String r1 = r9.getValue()
            boolean r8 = r8.contains(r1)
            if (r8 != 0) goto L_0x00be
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r8 = r9.name()
            int r9 = r9.ordinal()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "unregistered itemType: "
            r2.append(r3)
            r2.append(r8)
            java.lang.String r8 = "("
            r2.append(r8)
            r2.append(r9)
            java.lang.String r8 = "), fallback to tv channel"
            r2.append(r8)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "TvChannelAdapter"
            r4 = 0
            lg.a.C0299a.l(r1, r2, r3, r4, r5, r6)
            int r8 = r0.ordinal()
            return r8
        L_0x00be:
            int r8 = r9.ordinal()
            goto L_0x0177
        L_0x00c4:
            com.transsion.home.bean.BannerBean r8 = r8.getBanner()
            if (r8 == 0) goto L_0x00ce
            java.lang.String r3 = r8.getStyle()
        L_0x00ce:
            java.lang.String r8 = "HORIZONTAL"
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r3, r8)
            if (r8 == 0) goto L_0x00de
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.HORIZONTAL_BANNER
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x00de:
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.BANNER
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x00e6:
            com.transsion.home.bean.RankingData r9 = new com.transsion.home.bean.RankingData
            r9.<init>(r3, r1, r1, r3)
            r8.setRankingData(r9)
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.OP_SUBJECTS_MOVIE
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x00f6:
            com.transsion.moviedetailapi.bean.Subject r9 = r8.getFeedsSubject()
            if (r9 == 0) goto L_0x0101
            com.transsion.moviedetailapi.bean.Cover r9 = r9.getCover()
            goto L_0x0102
        L_0x0101:
            r9 = r3
        L_0x0102:
            com.transsion.moviedetailapi.bean.Subject r0 = r8.getFeedsSubject()
            if (r0 == 0) goto L_0x0117
            com.transsion.moviedetailapi.bean.Trailer r0 = r0.getTrailer()
            if (r0 == 0) goto L_0x0117
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 != 0) goto L_0x0115
            goto L_0x0117
        L_0x0115:
            r3 = r0
            goto L_0x0121
        L_0x0117:
            com.transsion.moviedetailapi.bean.Subject r8 = r8.getFeedsSubject()
            if (r8 == 0) goto L_0x0121
            com.transsion.moviedetailapi.bean.Cover r3 = r8.getStills()
        L_0x0121:
            com.transsion.home.enum.HomeTabId$a r8 = com.transsion.home.p000enum.HomeTabId.Companion
            int r0 = r7.I
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r8 = r8.h(r0, r1)
            if (r8 == 0) goto L_0x0136
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.EDUCATION_SUBJECT
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x0136:
            if (r3 == 0) goto L_0x016c
            if (r9 == 0) goto L_0x0165
            java.lang.Integer r8 = r3.getSize()
            java.lang.Integer r0 = r9.getSize()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r0)
            if (r8 == 0) goto L_0x0165
            java.lang.Integer r8 = r3.getHeight()
            java.lang.Integer r0 = r9.getHeight()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r0)
            if (r8 == 0) goto L_0x0165
            java.lang.Integer r8 = r3.getWidth()
            java.lang.Integer r9 = r9.getWidth()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r9)
            if (r8 == 0) goto L_0x0165
            goto L_0x016c
        L_0x0165:
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.SUBJECT
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x016c:
            com.transsion.moviedetailapi.bean.PostItemType r8 = com.transsion.moviedetailapi.bean.PostItemType.SINGLE_SUBJECT
            int r8 = r8.ordinal()
            goto L_0x0177
        L_0x0173:
            int r8 = r0.ordinal()
        L_0x0177:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.adapter.f.N1(java.util.List, int):int");
    }

    public final boolean a2(int i11) {
        String str;
        OperateItem operateItem = (OperateItem) CollectionsKt.l0(getData(), i11);
        if (operateItem != null) {
            str = operateItem.getType();
        } else {
            str = null;
        }
        return Intrinsics.c(str, PostItemType.TV_CHANNEL_ITEM.getValue());
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    public void n1(Collection<OperateItem> collection) {
        Collection<OperateItem> collection2;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (collection == null) {
            collection2 = CollectionsKt.l();
        } else {
            collection2 = collection;
        }
        arrayList2.addAll(collection2);
        if (collection != null) {
            for (OperateItem operateItem : collection) {
                if (!CollectionsKt.b0(this.O, operateItem.getType())) {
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
        super.n1(arrayList2);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f(com.transsion.home.fragment.tab.BaseHomeSubFragment r9, kotlin.jvm.functions.Function2 r10, int r11, boolean r12, int r13, kotlin.jvm.functions.Function1 r14, kotlin.jvm.functions.Function1 r15, kotlin.jvm.functions.Function0 r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
        /*
            r8 = this;
            r0 = r17
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r9
        L_0x0009:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0013
            com.transsion.home.tv.adapter.a r2 = new com.transsion.home.tv.adapter.a
            r2.<init>()
            goto L_0x0014
        L_0x0013:
            r2 = r10
        L_0x0014:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x001f
            com.transsion.home.enum.HomeTabId r3 = com.transsion.home.p000enum.HomeTabId.TVChannel
            int r3 = r3.getValue()
            goto L_0x0020
        L_0x001f:
            r3 = r11
        L_0x0020:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0026
            r4 = 0
            goto L_0x0027
        L_0x0026:
            r4 = r12
        L_0x0027:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x002d
            r5 = 2
            goto L_0x002e
        L_0x002d:
            r5 = r13
        L_0x002e:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0038
            com.transsion.home.tv.adapter.b r6 = new com.transsion.home.tv.adapter.b
            r6.<init>()
            goto L_0x0039
        L_0x0038:
            r6 = r14
        L_0x0039:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x0043
            com.transsion.home.tv.adapter.c r7 = new com.transsion.home.tv.adapter.c
            r7.<init>()
            goto L_0x0044
        L_0x0043:
            r7 = r15
        L_0x0044:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x004b
            com.transsion.home.tv.adapter.f$a r0 = com.transsion.home.tv.adapter.f.a.f54676a
            goto L_0x004d
        L_0x004b:
            r0 = r16
        L_0x004d:
            r9 = r8
            r10 = r1
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.adapter.f.<init>(com.transsion.home.fragment.tab.BaseHomeSubFragment, kotlin.jvm.functions.Function2, int, boolean, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(BaseHomeSubFragment<?> baseHomeSubFragment, Function2<? super TvChannelItem, ? super Integer, Unit> function2, int i11, boolean z10, int i12, Function1<? super Integer, Unit> function1, Function1<? super Function1<? super Boolean, Unit>, Unit> function12, Function0<String> function0) {
        super(new ArrayList());
        Lifecycle lifecycle;
        Intrinsics.h(function2, "onChannelClick");
        Intrinsics.h(function1, "onPositionScroll");
        Intrinsics.h(function12, "onAppointmentClick");
        Intrinsics.h(function0, "firstChannelId");
        this.G = baseHomeSubFragment;
        this.H = function2;
        this.I = i11;
        this.J = z10;
        this.K = i12;
        this.L = function1;
        this.M = function12;
        this.N = function0;
        this.O = new LinkedHashSet();
        d dVar = new d(this);
        dVar.invoke(PostItemType.TV_CHANNEL_HEADER.getValue(), new i());
        dVar.invoke(PostItemType.TV_CHANNEL_ITEM.getValue(), new k(new e(this), function0));
        if (baseHomeSubFragment != null) {
            com.transsion.home.adapter.suboperate.provider.i iVar = new com.transsion.home.adapter.suboperate.provider.i(i11, baseHomeSubFragment);
            baseHomeSubFragment.getLifecycle().a(iVar);
            dVar.invoke(PostItemType.BANNER.getValue(), iVar);
            SubHorizontalBannerProvider subHorizontalBannerProvider = new SubHorizontalBannerProvider(i11, baseHomeSubFragment);
            baseHomeSubFragment.getLifecycle().a(subHorizontalBannerProvider);
            dVar.invoke(PostItemType.HORIZONTAL_BANNER.getValue(), subHorizontalBannerProvider);
        }
        SubMyCourseProvider subMyCourseProvider = new SubMyCourseProvider(i11);
        if (!(baseHomeSubFragment == null || (lifecycle = baseHomeSubFragment.getLifecycle()) == null)) {
            lifecycle.a(subMyCourseProvider);
        }
        dVar.invoke(PostItemType.FILTER.getValue(), new w(Integer.valueOf(i11), z10));
        dVar.invoke(PostItemType.APPOINTMENT_LIST.getValue(), new c(function12, i11));
        dVar.invoke(PostItemType.CUSTOM_DATA.getValue(), new k(i11, z10));
        dVar.invoke(PostItemType.MULTILINE_SUBJECTS_LIST.getValue(), new n(i11));
        dVar.invoke(PostItemType.SUBJECT.getValue(), new q(i11, z10));
        dVar.invoke(PostItemType.SINGLE_SUBJECT.getValue(), new SubFeedsSingleImageProvider(i11, z10));
        dVar.invoke(PostItemType.EDUCATION_SUBJECT.getValue(), new SubFeedsEducationProvider(i11));
        dVar.invoke(PostItemType.TRENDING_NATIVE_AD.getValue(), new com.transsion.home.adapter.suboperate.provider.a());
        dVar.invoke(PostItemType.MY_COURSE.getValue(), subMyCourseProvider);
        dVar.invoke(PostItemType.FEEDS_TITLE.getValue(), new r0());
        dVar.invoke(PostItemType.OP_RANKING.getValue(), new SubRankingProvider(i11));
        dVar.invoke(PostItemType.RANKING_LIST.getValue(), new SubRankListProvider(i11));
        dVar.invoke(PostItemType.RANKING_LIST_MUSIC.getValue(), new b0(i11, z10));
        dVar.invoke(PostItemType.RANKING_LIST_MULTI_TAB.getValue(), new l0(i11, z10));
        dVar.invoke(PostItemType.POST_LIST.getValue(), new k0(i11, z10));
        dVar.invoke(PostItemType.SINGLE_IMAGE.getValue(), new com.transsion.home.adapter.trending.provider.b0());
        dVar.invoke(PostItemType.SPORT_LIVE.getValue(), new h0(i11, z10));
        if (baseHomeSubFragment != null) {
            com.transsion.home.adapter.operateUGC.provider.c cVar = new com.transsion.home.adapter.operateUGC.provider.c(i11, baseHomeSubFragment);
            baseHomeSubFragment.getLifecycle().a(cVar);
            dVar.invoke(PostItemType.UGC_BANNER.getValue(), cVar);
        }
        dVar.invoke(PostItemType.UGC_MOVIE_RANK.getValue(), new p(i11, z10));
        dVar.invoke(PostItemType.UGC_MUSIC_RANK.getValue(), new s(i11));
        dVar.invoke(PostItemType.UGC_FILTER.getValue(), new j(Integer.valueOf(i11), z10));
        dVar.invoke(PostItemType.HASH_TAG.getValue(), new l(Integer.valueOf(i11)));
        dVar.invoke(PostItemType.UGC_RANKING_LIST.getValue(), new com.transsion.home.adapter.operateUGC.provider.w(i11));
        dVar.invoke(PostItemType.UGC_VERTICAL_OPT_LIST.getValue(), new f0(i11));
        dVar.invoke(PostItemType.TRENDING_FEES_GRID.getValue(), new FeedsGridUGCProvider(i12, i11));
        dVar.invoke(PostItemType.TRENDING_FEES_BIG.getValue(), new FeedsBigUGCProvider(i11));
        dVar.invoke(PostItemType.UGC_CUSTOM.getValue(), new k(i11, z10));
        dVar.invoke(PostItemType.UGC_SINGLE_IMAGE.getValue(), new com.transsion.home.adapter.trending.provider.b0());
        dVar.invoke(PostItemType.UGC_SPORT_LIVE.getValue(), new h0(i11, z10));
    }
}
