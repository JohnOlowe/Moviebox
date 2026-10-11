package com.transsion.home.adapter.operateUGC;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.adapter.operateUGC.provider.c0;
import com.transsion.home.adapter.operateUGC.provider.j0;
import com.transsion.home.adapter.operateUGC.provider.l;
import com.transsion.home.adapter.operateUGC.provider.p;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.adapter.trending.provider.k;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.moviedetailapi.bean.PostItemType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import r6.f;
import r6.h;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00014B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/b;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/bean/OperateItem;", "Lr6/i;", "", "gridCount", "Lhl/b;", "exposureHelper", "", "isTablet", "Lcom/transsion/home/viewmodel/TrendingUGCViewModel;", "trendingViewModel", "Lcom/transsion/home/fragment/tab/TrendingUGCFragment;", "fragment", "<init>", "(ILhl/b;ZLcom/transsion/home/viewmodel/TrendingUGCViewModel;Lcom/transsion/home/fragment/tab/TrendingUGCFragment;)V", "", "list", "", "n1", "(Ljava/util/Collection;)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lhl/b;", "Lkotlin/Function0;", "H", "Lkotlin/jvm/functions/Function0;", "T1", "()Lkotlin/jvm/functions/Function0;", "U1", "(Lkotlin/jvm/functions/Function0;)V", "retryListener", "", "", "I", "Ljava/util/List;", "supportTypes", "Lcom/transsion/home/adapter/trending/provider/e;", "J", "Lcom/transsion/home/adapter/trending/provider/e;", "S1", "()Lcom/transsion/home/adapter/trending/provider/e;", "preferencesProvider", "K", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class b extends BaseProviderMultiAdapter<OperateItem> implements i {
    public static final a K = new a((DefaultConstructorMarker) null);
    public static final int L = 8;
    public static final String M = "UGC_VIDEO_PORTRAIT_LINES";
    public static final String N = "UGC_VIDEO_SHORT_TV";
    public static final String O = "UGC_VIDEO_LIST_METADATA";
    private final hl.b G;
    private Function0<Unit> H;
    private final List<String> I = new ArrayList();
    private final e J;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: com.transsion.home.adapter.operateUGC.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    public /* synthetic */ class C0678b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53424a;

        static {
            int[] iArr = new int[PostItemType.values().length];
            try {
                iArr[PostItemType.UGC_CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f53424a = iArr;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(int i11, hl.b bVar, boolean z10, TrendingUGCViewModel trendingUGCViewModel, TrendingUGCFragment trendingUGCFragment) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(trendingUGCFragment, "fragment");
        this.G = bVar;
        e eVar = new e();
        this.J = eVar;
        a aVar = new a(this);
        HomeTabId homeTabId = HomeTabId.UGC_Trending;
        c cVar = new c(homeTabId.getValue(), trendingUGCFragment);
        trendingUGCFragment.getLifecycle().a(cVar);
        aVar.invoke(PostItemType.UGC_BANNER.getValue(), cVar);
        aVar.invoke(PostItemType.TRENDING_FEES_GRID.getValue(), new FeedsGridUGCProvider(i11, homeTabId.getValue()));
        aVar.invoke(PostItemType.TRENDING_FEES_BIG.getValue(), new FeedsBigUGCProvider(homeTabId.getValue()));
        aVar.invoke(PostItemType.NO_NETWORK.getValue(), new k());
        aVar.invoke(PostItemType.UGC_MOVIE_RANK.getValue(), new p(homeTabId.getValue(), z10));
        aVar.invoke(PostItemType.UGC_MUSIC_RANK.getValue(), new s(homeTabId.getValue()));
        aVar.invoke(PostItemType.HASH_TAG.getValue(), new l(Integer.valueOf(homeTabId.getValue())));
        aVar.invoke(PostItemType.ROOM.getValue(), new RoomUGCProvider(homeTabId.getValue(), trendingUGCFragment, trendingUGCViewModel));
        aVar.invoke(PostItemType.UGC_PORTRAIT_GRID.getValue(), new j0(homeTabId.getValue()));
        aVar.invoke(PostItemType.UGC_CUSTOM.getValue(), new com.transsion.home.adapter.suboperate.provider.k(homeTabId.getValue(), z10));
        aVar.invoke(PostItemType.FEEDS_TITLE.getValue(), new r0());
        aVar.invoke(PostItemType.TRENDING_MARGIN.getValue(), new c0());
        aVar.invoke(PostItemType.PREFERENCES.getValue(), eVar);
    }

    /* access modifiers changed from: private */
    public static final Unit R1(b bVar, String str, BaseItemProvider baseItemProvider) {
        Intrinsics.h(str, "key");
        Intrinsics.h(baseItemProvider, "provider");
        bVar.I.add(str);
        bVar.F1(baseItemProvider);
        return Unit.f74408a;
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

    /* access modifiers changed from: protected */
    public int N1(List<OperateItem> list, int i11) {
        int i12;
        Intrinsics.h(list, "data");
        PostItemType.a aVar = PostItemType.Companion;
        String type = list.get(i11).getType();
        if (type == null) {
            type = "";
        }
        PostItemType a11 = aVar.a(type);
        if (a11 == null) {
            i12 = -1;
        } else {
            i12 = C0678b.f53424a[a11.ordinal()];
        }
        if (i12 == -1) {
            return PostItemType.TRENDING_FEES_GRID.ordinal();
        }
        if (i12 != 1) {
            return a11.ordinal();
        }
        return PostItemType.CUSTOM_DATA.ordinal();
    }

    public final e S1() {
        return this.J;
    }

    public final Function0<Unit> T1() {
        return this.H;
    }

    public final void U1(Function0<Unit> function0) {
        this.H = function0;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    public void n1(Collection<OperateItem> collection) {
        Collection<OperateItem> collection2;
        ArrayList arrayList = new ArrayList();
        if (collection == null) {
            collection2 = new ArrayList<>();
        } else {
            collection2 = collection;
        }
        arrayList.addAll(collection2);
        if (collection != null) {
            for (OperateItem operateItem : collection) {
                if (!CollectionsKt.b0(this.I, operateItem.getType())) {
                    arrayList.remove(operateItem);
                    a.C0299a aVar = lg.a.f27369a;
                    String type = operateItem.getType();
                    a.C0299a.f(aVar, "SubTabViewModel", "remove unSupport operate " + type, false, 4, (Object) null);
                }
            }
        }
        super.n1(arrayList);
    }
}
