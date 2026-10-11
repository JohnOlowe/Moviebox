/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC;

import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.a;
import com.transsion.home.adapter.operateUGC.b$a;
import com.transsion.home.adapter.operateUGC.b$b;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.adapter.operateUGC.provider.j0;
import com.transsion.home.adapter.operateUGC.provider.l;
import com.transsion.home.adapter.operateUGC.provider.p;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.home.adapter.suboperate.provider.k;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostItemType$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a K;
    public static final int L = 0;
    public static final String M = "UGC_VIDEO_PORTRAIT_LINES";
    public static final String N = "UGC_VIDEO_SHORT_TV";
    public static final String O = "UGC_VIDEO_LIST_METADATA";
    private final hl.b G;
    private Function0 H;
    private final List I;
    private final e J;

    static {
        b$a b$a;
        K = b$a = new b$a(null);
        L = 8;
    }

    public b(int n8, hl.b object, boolean bl, TrendingUGCViewModel object2, TrendingUGCFragment trendingUGCFragment) {
        Intrinsics.h(trendingUGCFragment, "fragment");
        super(null, 1, null);
        this.G = object;
        object = new ArrayList();
        this.I = object;
        this.J = object = new e();
        a a9 = new a(this);
        HomeTabId homeTabId = HomeTabId.UGC_Trending;
        int n9 = homeTabId.getValue();
        Object object3 = new c(n9, trendingUGCFragment);
        trendingUGCFragment.getLifecycle().a((t)object3);
        Object object4 = PostItemType.UGC_BANNER.getValue();
        a9.invoke(object4, object3);
        object3 = PostItemType.TRENDING_FEES_GRID.getValue();
        int n10 = homeTabId.getValue();
        object4 = new FeedsGridUGCProvider(n8, n10);
        a9.invoke(object3, object4);
        String string2 = PostItemType.TRENDING_FEES_BIG.getValue();
        n9 = homeTabId.getValue();
        object3 = new FeedsBigUGCProvider(n9);
        a9.invoke(string2, object3);
        string2 = PostItemType.NO_NETWORK.getValue();
        object3 = new com.transsion.home.adapter.trending.provider.k();
        a9.invoke(string2, object3);
        string2 = PostItemType.UGC_MOVIE_RANK.getValue();
        n9 = homeTabId.getValue();
        object3 = new p(n9, bl);
        a9.invoke(string2, object3);
        string2 = PostItemType.UGC_MUSIC_RANK.getValue();
        n9 = homeTabId.getValue();
        object3 = new s(n9);
        a9.invoke(string2, object3);
        string2 = PostItemType.HASH_TAG.getValue();
        object4 = homeTabId.getValue();
        object3 = new l((Integer)object4);
        a9.invoke(string2, object3);
        string2 = PostItemType.ROOM.getValue();
        n9 = homeTabId.getValue();
        object3 = new RoomUGCProvider(n9, trendingUGCFragment, (TrendingUGCViewModel)object2);
        a9.invoke(string2, object3);
        string2 = PostItemType.UGC_PORTRAIT_GRID.getValue();
        int n11 = homeTabId.getValue();
        object2 = new j0(n11);
        a9.invoke(string2, object2);
        string2 = PostItemType.UGC_CUSTOM.getValue();
        n11 = homeTabId.getValue();
        object2 = new k(n11, bl);
        a9.invoke(string2, object2);
        string2 = PostItemType.FEEDS_TITLE.getValue();
        BaseItemProvider baseItemProvider = new r0();
        a9.invoke(string2, baseItemProvider);
        string2 = PostItemType.TRENDING_MARGIN.getValue();
        super();
        a9.invoke(string2, baseItemProvider);
        string2 = PostItemType.PREFERENCES.getValue();
        a9.invoke(string2, object);
    }

    public static /* synthetic */ Unit Q1(b b9, String string2, BaseItemProvider baseItemProvider) {
        return b.R1(b9, string2, baseItemProvider);
    }

    private static final Unit R1(b b9, String string2, BaseItemProvider baseItemProvider) {
        Intrinsics.h(string2, "key");
        Intrinsics.h(baseItemProvider, "provider");
        b9.I.add(string2);
        b9.F1(baseItemProvider);
        return Unit.a;
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        hl.b b9 = this.G;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (LinearLayoutManager)recyclerView$m;
            boolean bl = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl);
        }
    }

    protected int N1(List object, int n8) {
        int n9;
        Object object2;
        Object object3 = "data";
        Intrinsics.h(object, (String)object3);
        object = (OperateItem)object.get(n8);
        PostItemType$a postItemType$a = PostItemType.Companion;
        object = ((OperateItem)object).getType();
        if (object == null) {
            object = "";
        }
        object = postItemType$a.a((String)object);
        n8 = -1;
        if (object == null) {
            object2 = n8;
        } else {
            object3 = b$b.a;
            int n10 = ((Enum)object).ordinal();
            object2 = object3[n10];
        }
        if (object2 != n8) {
            n8 = 1;
            if (object2 != n8) {
                n9 = ((Enum)object).ordinal();
            } else {
                object = PostItemType.CUSTOM_DATA;
                n9 = ((Enum)object).ordinal();
            }
        } else {
            object = PostItemType.TRENDING_FEES_GRID;
            n9 = ((Enum)object).ordinal();
        }
        return n9;
    }

    public final e S1() {
        return this.J;
    }

    public final Function0 T1() {
        return this.H;
    }

    public final void U1(Function0 function0) {
        this.H = function0;
    }

    public void n1(Collection object) {
        ArrayList arrayList = new ArrayList();
        Object object2 = object == null ? new ArrayList() : object;
        arrayList.addAll(object2);
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object3 = this.I;
                object2 = (OperateItem)object.next();
                Object object4 = ((OperateItem)object2).getType();
                boolean bl2 = CollectionsKt.b0((Iterable)object3, object4);
                if (bl2) continue;
                arrayList.remove(object2);
                object4 = lg.a.a;
                object2 = ((OperateItem)object2).getType();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("remove unSupport operate ");
                ((StringBuilder)object3).append((String)object2);
                String string2 = ((StringBuilder)object3).toString();
                int n8 = 4;
                String string3 = "SubTabViewModel";
                a$a.f((a$a)object4, string3, string2, false, n8, null);
            }
        }
        super.n1(arrayList);
    }
}

