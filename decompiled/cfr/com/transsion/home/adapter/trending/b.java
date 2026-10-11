/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.mmkv.MMKV;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.c;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.suboperate.provider.w;
import com.transsion.home.adapter.trending.a;
import com.transsion.home.adapter.trending.b$a;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider;
import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider;
import com.transsion.home.adapter.trending.provider.b0;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.adapter.trending.provider.h;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.adapter.trending.provider.k;
import com.transsion.home.adapter.trending.provider.l;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.adapter.trending.provider.p;
import com.transsion.home.adapter.trending.provider.q;
import com.transsion.home.adapter.trending.provider.q0;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostItemType$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final int M = 8;
    private final hl.b G;
    private final boolean H;
    private final int I;
    private Function0 J;
    private final boolean K;
    private final Lazy L;

    public b(hl.b object, com.transsion.home.preload.b object2, TrendingFragment object3, TrendingViewModel trendingViewModel, Function1 function1, boolean bl, int n8) {
        boolean bl2;
        boolean bl3;
        Intrinsics.h(object3, "fragment");
        Intrinsics.h(function1, "onAppointmentCLick");
        boolean bl4 = true;
        super(null, bl4 ? 1 : 0, null);
        this.G = object;
        this.H = bl;
        this.I = n8;
        object = rl.e.a.b();
        String string2 = "trending_operation_grid_feeds";
        this.K = bl3 = ((MMKV)object).getBoolean(string2, bl4);
        object = new a((TrendingFragment)object3, (com.transsion.home.preload.b)object2, this, function1, trendingViewModel);
        this.L = object = LazyKt.b((Function0)object);
        object = this.S1().values();
        object2 = "<get-values>(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl2 = object.hasNext()) {
            object2 = object.next();
            object3 = "next(...)";
            Intrinsics.g(object2, (String)object3);
            object2 = (BaseItemProvider)object2;
            this.F1((BaseItemProvider)object2);
        }
    }

    public static /* synthetic */ HashMap Q1(TrendingFragment trendingFragment, com.transsion.home.preload.b b9, b b10, Function1 function1, TrendingViewModel trendingViewModel) {
        return b.V1(trendingFragment, b9, b10, function1, trendingViewModel);
    }

    private static final HashMap V1(TrendingFragment object, com.transsion.home.preload.b object2, b b9, Function1 object3, TrendingViewModel object4) {
        Object object5 = object;
        Object object6 = object2;
        Object object7 = b9;
        Object object8 = HomeTabId.Trending;
        int n8 = object8.getValue();
        Object object9 = new com.transsion.home.adapter.suboperate.provider.i(n8, (BaseHomeSubFragment)object);
        ((Fragment)object).getLifecycle().a((t)object9);
        int n9 = object8.getValue();
        Object object10 = new SubHorizontalBannerProvider(n9, (BaseHomeSubFragment)object);
        ((Fragment)object).getLifecycle().a((t)object10);
        boolean bl = b9.H;
        Object object11 = new p(1, (com.transsion.home.preload.b)object2, false, bl);
        Object object12 = PostItemType.GRID_SUBJECT.getValue();
        int n10 = b9.I;
        Object object13 = new l(n10);
        object12 = TuplesKt.a(object12, object13);
        object13 = TuplesKt.a(PostItemType.OP_SUBJECTS_MOVIE.getValue(), object11);
        object11 = TuplesKt.a(PostItemType.RANKING_MOVIE_HORIZONTAL.getValue(), object11);
        object9 = TuplesKt.a(PostItemType.BANNER.getValue(), object9);
        Object object14 = PostItemType.OP_RANKING.getValue();
        Object object15 = new q((com.transsion.home.preload.b)object2);
        object6 = TuplesKt.a(object14, object15);
        object14 = PostItemType.TRENDING_NATIVE_AD.getValue();
        object15 = new q0();
        object14 = TuplesKt.a(object14, object15);
        object15 = PostItemType.NO_NETWORK.getValue();
        Object object16 = new k();
        object15 = TuplesKt.a(object15, object16);
        object16 = PostItemType.FILTER.getValue();
        Object object17 = object8.getValue();
        boolean bl2 = b9.H;
        Pair[] pairArray = new w((Integer)object17, bl2);
        Pair pair = TuplesKt.a(object16, pairArray);
        object16 = PostItemType.CUSTOM_DATA.getValue();
        int n11 = object8.getValue();
        boolean bl3 = b9.H;
        pairArray = new com.transsion.home.adapter.suboperate.provider.k(n11, bl3);
        Object object18 = TuplesKt.a(object16, pairArray);
        object16 = PostItemType.APPOINTMENT_LIST.getValue();
        n11 = object8.getValue();
        object2 = object18;
        object18 = object3;
        pairArray = new c((Function1)object3, n11);
        object18 = TuplesKt.a(object16, pairArray);
        object16 = PostItemType.FEEDS_TITLE.getValue();
        pairArray = new r0();
        object16 = TuplesKt.a(object16, pairArray);
        pairArray = PostItemType.SPORT_LIVE.getValue();
        object3 = object16;
        int bl4 = object8.getValue();
        Object object19 = object18;
        bl3 = b9.H;
        object17 = new h0(bl4, bl3);
        object18 = TuplesKt.a(pairArray, object17);
        object16 = PostItemType.ROOM.getValue();
        object17 = object4;
        pairArray = new RoomProvider((BaseHomeSubFragment)object, (TrendingViewModel)object4);
        object5 = TuplesKt.a(object16, pairArray);
        object16 = PostItemType.SINGLE_IMAGE.getValue();
        pairArray = new b0();
        object16 = TuplesKt.a(object16, pairArray);
        object10 = TuplesKt.a(PostItemType.HORIZONTAL_BANNER.getValue(), object10);
        pairArray = PostItemType.SINGLE_SUBJECT.getValue();
        object = object10;
        n8 = b9.H ? 1 : 0;
        object17 = new SubjectSingleImgItemProvider(n8 != 0);
        object10 = TuplesKt.a(pairArray, object17);
        pairArray = PostItemType.SUBJECT.getValue();
        object4 = object10;
        n8 = b9.H;
        object17 = new SubjectItemProvider(n8 != 0);
        object10 = TuplesKt.a(pairArray, object17);
        pairArray = PostItemType.POST_LIST.getValue();
        Object object20 = object10;
        n8 = object8.getValue();
        Object object21 = object16;
        boolean bl5 = b9.H;
        object17 = new k0(n8, bl5);
        object10 = TuplesKt.a(pairArray, object17);
        object16 = PostItemType.RANKING_LIST_MULTI_TAB.getValue();
        int n12 = object8.getValue();
        boolean bl6 = b9.H;
        pairArray = new l0(n12, bl6);
        object7 = TuplesKt.a(object16, pairArray);
        object8 = PostItemType.PREFERENCES.getValue();
        object16 = new e();
        object8 = TuplesKt.a(object8, object16);
        object16 = PostItemType.MEMBER_BANNER.getValue();
        pairArray = new h("trending/vip_entry");
        object16 = TuplesKt.a(object16, pairArray);
        pairArray = new Pair[]{object12, object13, object11, object9, object6, object14, object15, pair, object2, object19, object3, object18, object5, object21, object, object4, object20, object10, object7, object8, object16};
        return MapsKt.j(pairArray);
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
        int n10;
        Object object2;
        int n11;
        Intrinsics.h(object, "data");
        object = (OperateItem)object.get(n8);
        Object object3 = PostItemType.Companion;
        Object object4 = ((OperateItem)object).getType();
        if (object4 == null) {
            object4 = "";
        }
        object3 = ((PostItemType$a)object3).a((String)object4);
        int n12 = -1;
        if (object3 == null) {
            n11 = n12;
        } else {
            object2 = b$a.a;
            n10 = ((Enum)object3).ordinal();
            n11 = object2[n10];
        }
        if (n11 != n12) {
            n12 = 1;
            n10 = 0;
            Object object5 = null;
            if (n11 != n12) {
                int n13 = 2;
                if (n11 != n13) {
                    n12 = 3;
                    if (n11 != n12) {
                        object = this.S1();
                        n9 = ((HashMap)object).containsKey(object4 = ((PostItemType)((Object)object3)).getValue()) ? 1 : 0;
                        if (n9 == 0) {
                            object4 = lg.a.a;
                            object = ((Enum)object3).name();
                            n8 = ((Enum)object3).ordinal();
                            object2 = new StringBuilder;
                            ((StringBuilder)object2)();
                            ((StringBuilder)object2).append("unregistered itemType: ");
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append("(");
                            ((StringBuilder)object2).append(n8);
                            ((StringBuilder)object2).append("), fallback to SUBJECT");
                            object5 = ((StringBuilder)object2).toString();
                            a$a.l((a$a)object4, "TrendingAdapter", (String)object5, false, 4, null);
                            return PostItemType.SUBJECT.ordinal();
                        }
                        n9 = ((Enum)object3).ordinal();
                    } else {
                        if ((object = ((OperateItem)object).getBanner()) != null) {
                            object5 = ((BannerBean)object).getStyle();
                        }
                        if ((n9 = (int)(Intrinsics.c(object5, object = "HORIZONTAL") ? 1 : 0)) != 0) {
                            object = PostItemType.HORIZONTAL_BANNER;
                            n9 = ((Enum)object).ordinal();
                        } else {
                            object = PostItemType.BANNER;
                            n9 = ((Enum)object).ordinal();
                        }
                    }
                } else {
                    object3 = new RankingData(null, n12 != 0, n12, null);
                    ((OperateItem)object).setRankingData((RankingData)object3);
                    object = PostItemType.OP_SUBJECTS_MOVIE;
                    n9 = ((Enum)object).ordinal();
                }
            } else {
                n8 = this.K ? 1 : 0;
                if (n8 != 0) {
                    object = PostItemType.GRID_SUBJECT;
                    n9 = ((Enum)object).ordinal();
                } else {
                    object3 = ((OperateItem)object).getFeedsSubject();
                    if (object3 != null) {
                        object3 = ((Subject)object3).getCover();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    object4 = ((OperateItem)object).getFeedsSubject();
                    if (object4 != null && (object4 = ((Subject)object4).getTrailer()) != null && (object4 = ((Trailer)object4).getCover()) != null) {
                        object5 = object4;
                    } else if ((object = ((OperateItem)object).getFeedsSubject()) != null) {
                        object5 = ((Subject)object).getStills();
                    }
                    if (object5 != null && (object3 == null || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getSize(), object4 = ((Cover)object3).getSize()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getHeight(), object4 = ((Cover)object3).getHeight()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getWidth(), object3 = ((Cover)object3).getWidth()) ? 1 : 0)) == 0)) {
                        object = PostItemType.SUBJECT;
                        n9 = ((Enum)object).ordinal();
                    } else {
                        object = PostItemType.SINGLE_SUBJECT;
                        n9 = ((Enum)object).ordinal();
                    }
                }
            }
        } else {
            object = PostItemType.SUBJECT;
            n9 = ((Enum)object).ordinal();
        }
        return n9;
    }

    public final Function0 R1() {
        return this.J;
    }

    public final HashMap S1() {
        return (HashMap)this.L.getValue();
    }

    public final boolean T1() {
        return this.K;
    }

    public final void U1(Function0 function0) {
        this.J = function0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void n1(Collection collection) {
        Object object;
        ArrayList arrayList;
        block14: {
            boolean bl;
            arrayList = new ArrayList();
            Object object2 = collection == null ? new ArrayList() : collection;
            arrayList.addAll(object2);
            if (collection == null) break block14;
            object2 = collection;
            object2 = collection;
            object = object2.iterator();
            while (bl = object.hasNext()) {
                Object object3;
                boolean bl2;
                int n8;
                int n9;
                String string2;
                Object object4;
                Object object5;
                Object object6;
                block15: {
                    block11: {
                        Object object7;
                        int n10;
                        boolean bl3;
                        block13: {
                            block12: {
                                object2 = (OperateItem)object.next();
                                try {
                                    object6 = Result.Companion;
                                    object6 = ((OperateItem)object2).getType();
                                    object5 = PostItemType.RANKING_LIST_MULTI_TAB;
                                    object5 = ((PostItemType)((Object)object5)).getValue();
                                    bl3 = Intrinsics.c(object6, object5);
                                    if (!bl3) break block11;
                                    object6 = ((OperateItem)object2).getRankingListData();
                                    if (object6 == null) {
                                        arrayList.remove(object2);
                                        object5 = lg.a.a;
                                        object4 = "SubTabViewModel";
                                        string2 = "remove NEW_STYLE_RANKING: rankingListData is null";
                                        n9 = 4;
                                        n10 = 0;
                                        n8 = 0;
                                        object7 = null;
                                        a$a.f((a$a)object5, (String)object4, string2, false, n9, null);
                                        break block11;
                                    }
                                    object5 = ((RankingListData)object6).getItems();
                                    if (object5 != null) {
                                        object5 = (Iterable)object5;
                                        object4 = new ArrayList();
                                        object5 = object5.iterator();
                                        break block12;
                                    }
                                    object4 = null;
                                    break block13;
                                }
                                catch (Throwable throwable) {}
                                object6 = Result.Companion;
                                object2 = Result.constructor-impl(ResultKt.a(throwable));
                                break block15;
                            }
                            while (bl2 = object5.hasNext()) {
                                string2 = object5.next();
                                object7 = string2;
                                object7 = (RankingListItem)((Object)string2);
                                object3 = ((RankingListItem)object7).getSubjects();
                                n10 = 0;
                                if (object3 != null) {
                                    object3 = (Collection)object3;
                                    n9 = object3.isEmpty() ? 1 : 0;
                                    int n11 = 1;
                                    if ((n9 ^= n11) == n11) {
                                        n10 = n11;
                                    }
                                }
                                if (n10 == 0) {
                                    a$a a$a = lg.a.a;
                                    String string3 = "SubTabViewModel";
                                    object7 = ((RankingListItem)object7).getTitle();
                                    object3 = new StringBuilder();
                                    String string4 = "remove RankingListItem with empty subjects: ";
                                    ((StringBuilder)object3).append(string4);
                                    ((StringBuilder)object3).append((String)object7);
                                    string4 = ((StringBuilder)object3).toString();
                                    int n12 = 4;
                                    a$a.f(a$a, string3, string4, false, n12, null);
                                }
                                if (n10 == 0) continue;
                                object4.add(string2);
                            }
                        }
                        ((RankingListData)object6).setItems((List)object4);
                        if (object4 == null || (bl3 = object4.isEmpty())) {
                            arrayList.remove(object2);
                            object5 = lg.a.a;
                            object4 = "SubTabViewModel";
                            string2 = "remove NEW_STYLE_RANKING: items is empty after filtering";
                            n9 = 4;
                            n10 = 0;
                            n8 = 0;
                            object7 = null;
                            a$a.f((a$a)object5, (String)object4, string2, false, n9, null);
                        }
                    }
                    object2 = Unit.a;
                    object2 = Result.constructor-impl(object2);
                }
                if ((object2 = Result.exceptionOrNull-impl(object2)) == null) continue;
                object6 = lg.a.a;
                object2 = ((Throwable)object2).getMessage();
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("setList error: ");
                ((StringBuilder)object5).append((String)object2);
                object4 = ((StringBuilder)object5).toString();
                n8 = 4;
                n9 = 0;
                object3 = null;
                object5 = "SubTabViewModel";
                bl2 = false;
                string2 = null;
                a$a.f((a$a)object6, (String)object5, (String)object4, false, n8, null);
            }
        }
        object = this;
        super.n1(arrayList);
    }
}

