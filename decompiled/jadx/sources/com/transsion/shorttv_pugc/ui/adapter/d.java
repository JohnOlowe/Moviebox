package com.transsion.shorttv_pugc.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bt.b;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.RankingData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider;
import com.transsion.shorttv_pugc.ui.adapter.provider.f;
import com.transsion.shorttv_pugc.ui.adapter.provider.j;
import com.transsion.shorttv_pugc.ui.adapter.provider.m;
import com.transsion.shorttv_pugc.ui.adapter.provider.q;
import com.transsion.shorttv_pugc.ui.adapter.provider.r;
import com.transsion.shorttv_pugc.ui.adapter.provider.s;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fRC\u0010+\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020%0$j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020%`&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "Landroidx/fragment/app/Fragment;", "fragment", "", "pageName", "", "isTablet", "isDownloadBtn", "Lbt/b;", "exposureHelper", "isMbTopTab", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;ZZLbt/b;Z)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Landroidx/fragment/app/Fragment;", "H", "Ljava/lang/String;", "I", "Z", "J", "K", "Lbt/b;", "L", "Ljava/util/HashMap;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lkotlin/collections/HashMap;", "M", "Lkotlin/Lazy;", "R1", "()Ljava/util/HashMap;", "supportProviders", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<OperateItem> {
    private final Fragment G;
    private final String H;
    private final boolean I;
    private final boolean J;
    private final b K;
    private final boolean L;
    private final Lazy M;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f66224a;

        static {
            int[] iArr = new int[ShortTvItemType.values().length];
            try {
                iArr[ShortTvItemType.RANKING_MOVIE_HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f66224a = iArr;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Fragment fragment, String str, boolean z10, boolean z11, b bVar, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, str, z10, z11, bVar, (i11 & 32) != 0 ? false : z12);
    }

    private final HashMap<String, BaseItemProvider> R1() {
        return (HashMap) this.M.getValue();
    }

    /* access modifiers changed from: private */
    public static final HashMap S1(d dVar) {
        return MapsKt.j(TuplesKt.a(ShortTvItemType.BANNER.getValue(), new j(dVar.G, dVar.H, dVar.I, dVar.L)), TuplesKt.a(ShortTvItemType.FILTER.getValue(), new q()), TuplesKt.a(ShortTvItemType.APPOINTMENT_LIST.getValue(), new f(dVar.H)), TuplesKt.a(ShortTvItemType.CUSTOM_DATA.getValue(), new m(dVar.H, dVar.I)), TuplesKt.a(ShortTvItemType.TRENDING.getValue(), new r(dVar.H, dVar.J)), TuplesKt.a(ShortTvItemType.TRENDING_TITLE.getValue(), new s()), TuplesKt.a(ShortTvItemType.FAVORITE.getValue(), new ShortTvFavoriteProvider(dVar.G)));
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        b bVar = this.K;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            b.h(bVar, (LinearLayoutManager) layoutManager, bindingAdapterPosition, true, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<OperateItem> list, int i11) {
        int i12;
        Intrinsics.h(list, "data");
        OperateItem operateItem = list.get(i11);
        ShortTvItemType.a aVar = ShortTvItemType.Companion;
        String type = operateItem.getType();
        if (type == null) {
            type = "";
        }
        ShortTvItemType a11 = aVar.a(type);
        if (a11 == null) {
            i12 = -1;
        } else {
            i12 = a.f66224a[a11.ordinal()];
        }
        if (i12 == -1) {
            return ShortTvItemType.TRENDING.ordinal();
        }
        if (i12 != 1) {
            return a11.ordinal();
        }
        operateItem.setRankingData(new RankingData((Integer) null, true, 1, (DefaultConstructorMarker) null));
        return ShortTvItemType.OP_SUBJECTS_MOVIE.ordinal();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(Fragment fragment, String str, boolean z10, boolean z11, b bVar, boolean z12) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, "pageName");
        this.G = fragment;
        this.H = str;
        this.I = z10;
        this.J = z11;
        this.K = bVar;
        this.L = z12;
        this.M = LazyKt.b(new c(this));
        Collection<BaseItemProvider> values = R1().values();
        Intrinsics.g(values, "<get-values>(...)");
        for (BaseItemProvider next : values) {
            Intrinsics.g(next, "next(...)");
            F1(next);
        }
    }
}
