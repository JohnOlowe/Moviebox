/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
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
import com.transsion.home.adapter.suboperate.provider.b0;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.q;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.tv.adapter.a;
import com.transsion.home.tv.adapter.b;
import com.transsion.home.tv.adapter.c;
import com.transsion.home.tv.adapter.d;
import com.transsion.home.tv.adapter.e;
import com.transsion.home.tv.adapter.f$a;
import com.transsion.home.tv.adapter.f$b;
import com.transsion.home.tv.adapter.i;
import com.transsion.home.tv.adapter.k;
import com.transsion.home.tv.adapter.n;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostItemType$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class f
extends BaseProviderMultiAdapter
implements r6.i {
    public static final int P = 8;
    private final BaseHomeSubFragment G;
    private final Function2 H;
    private final int I;
    private final boolean J;
    private final int K;
    private final Function1 L;
    private final Function1 M;
    private final Function0 N;
    private final Set O;

    public f() {
        this(null, null, 0, false, 0, null, null, null, 255, null);
    }

    public f(BaseHomeSubFragment object, Function2 object2, int n8, boolean bl, int n9, Function1 object3, Function1 object4, Function0 object5) {
        Intrinsics.h(object2, "onChannelClick");
        Intrinsics.h(object3, "onPositionScroll");
        Intrinsics.h(object4, "onAppointmentClick");
        Intrinsics.h(object5, "firstChannelId");
        Object object6 = new ArrayList();
        super((List)object6);
        this.G = object;
        this.H = object2;
        this.I = n8;
        this.J = bl;
        this.K = n9;
        this.L = object3;
        this.M = object4;
        this.N = object5;
        object2 = new LinkedHashSet();
        this.O = object2;
        object2 = new d(this);
        object3 = PostItemType.TV_CHANNEL_HEADER.getValue();
        object6 = new i();
        object2.invoke(object3, object6);
        object3 = PostItemType.TV_CHANNEL_ITEM.getValue();
        Object object7 = new e(this);
        object6 = new k((Function2)object7, (Function0)object5);
        object2.invoke(object3, object6);
        if (object != null) {
            object3 = new com.transsion.home.adapter.suboperate.provider.i(n8, (BaseHomeSubFragment)object);
            ((Fragment)object).getLifecycle().a((t)object3);
            object5 = PostItemType.BANNER.getValue();
            object2.invoke(object5, object3);
            object3 = new SubHorizontalBannerProvider(n8, (BaseHomeSubFragment)object);
            ((Fragment)object).getLifecycle().a((t)object3);
            object5 = PostItemType.HORIZONTAL_BANNER.getValue();
            object2.invoke(object5, object3);
        }
        object3 = new SubMyCourseProvider(n8);
        if (object != null && (object5 = ((Fragment)object).getLifecycle()) != null) {
            ((Lifecycle)object5).a((t)object3);
        }
        object5 = PostItemType.FILTER.getValue();
        object7 = n8;
        object6 = new com.transsion.home.adapter.suboperate.provider.w((Integer)object7, bl);
        object2.invoke(object5, object6);
        object5 = PostItemType.APPOINTMENT_LIST.getValue();
        object6 = new com.transsion.home.adapter.suboperate.provider.c((Function1)object4, n8);
        object2.invoke(object5, object6);
        object4 = PostItemType.CUSTOM_DATA.getValue();
        object5 = new com.transsion.home.adapter.suboperate.provider.k(n8, bl);
        object2.invoke(object4, object5);
        object4 = PostItemType.MULTILINE_SUBJECTS_LIST.getValue();
        object5 = new n(n8);
        object2.invoke(object4, object5);
        object4 = PostItemType.SUBJECT.getValue();
        object5 = new q(n8, bl);
        object2.invoke(object4, object5);
        object4 = PostItemType.SINGLE_SUBJECT.getValue();
        object5 = new SubFeedsSingleImageProvider(n8, bl);
        object2.invoke(object4, object5);
        object4 = PostItemType.EDUCATION_SUBJECT.getValue();
        object5 = new SubFeedsEducationProvider(n8);
        object2.invoke(object4, object5);
        object4 = PostItemType.TRENDING_NATIVE_AD.getValue();
        object5 = new com.transsion.home.adapter.suboperate.provider.a();
        object2.invoke(object4, object5);
        object4 = PostItemType.MY_COURSE.getValue();
        object2.invoke(object4, object3);
        object3 = PostItemType.FEEDS_TITLE.getValue();
        object4 = new r0();
        object2.invoke(object3, object4);
        object3 = PostItemType.OP_RANKING.getValue();
        object4 = new SubRankingProvider(n8);
        object2.invoke(object3, object4);
        object3 = PostItemType.RANKING_LIST.getValue();
        object4 = new SubRankListProvider(n8);
        object2.invoke(object3, object4);
        object3 = PostItemType.RANKING_LIST_MUSIC.getValue();
        object4 = new b0(n8, bl);
        object2.invoke(object3, object4);
        object3 = PostItemType.RANKING_LIST_MULTI_TAB.getValue();
        object4 = new l0(n8, bl);
        object2.invoke(object3, object4);
        object3 = PostItemType.POST_LIST.getValue();
        object4 = new k0(n8, bl);
        object2.invoke(object3, object4);
        object3 = PostItemType.SINGLE_IMAGE.getValue();
        object4 = new com.transsion.home.adapter.trending.provider.b0();
        object2.invoke(object3, object4);
        object3 = PostItemType.SPORT_LIVE.getValue();
        object4 = new h0(n8, bl);
        object2.invoke(object3, object4);
        if (object != null) {
            object3 = new com.transsion.home.adapter.operateUGC.provider.c(n8, (BaseHomeSubFragment)object);
            ((Fragment)object).getLifecycle().a((t)object3);
            object = PostItemType.UGC_BANNER.getValue();
            object2.invoke(object, object3);
        }
        object = PostItemType.UGC_MOVIE_RANK.getValue();
        object3 = new p(n8, bl);
        object2.invoke(object, object3);
        object = PostItemType.UGC_MUSIC_RANK.getValue();
        object3 = new s(n8);
        object2.invoke(object, object3);
        object = PostItemType.UGC_FILTER.getValue();
        object4 = n8;
        object3 = new j((Integer)object4, bl);
        object2.invoke(object, object3);
        object = PostItemType.HASH_TAG.getValue();
        object4 = n8;
        object3 = new l((Integer)object4);
        object2.invoke(object, object3);
        object = PostItemType.UGC_RANKING_LIST.getValue();
        object3 = new w(n8);
        object2.invoke(object, object3);
        object = PostItemType.UGC_VERTICAL_OPT_LIST.getValue();
        object3 = new f0(n8);
        object2.invoke(object, object3);
        object = PostItemType.TRENDING_FEES_GRID.getValue();
        object3 = new FeedsGridUGCProvider(n9, n8);
        object2.invoke(object, object3);
        object = PostItemType.TRENDING_FEES_BIG.getValue();
        BaseItemProvider baseItemProvider = new FeedsBigUGCProvider(n8);
        object2.invoke(object, baseItemProvider);
        object = PostItemType.UGC_CUSTOM.getValue();
        super(n8, bl);
        object2.invoke(object, baseItemProvider);
        object = PostItemType.UGC_SINGLE_IMAGE.getValue();
        super();
        object2.invoke(object, baseItemProvider);
        object = PostItemType.UGC_SPORT_LIVE.getValue();
        super(n8, bl);
        object2.invoke(object, baseItemProvider);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ f(BaseHomeSubFragment object, Function2 object2, int n8, boolean bl, int n9, Function1 function1, Function1 function12, Function0 function, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        void var18_23;
        c c9;
        b b9;
        void var6_8;
        void var5_6;
        Object object3;
        void var9_11;
        int n11 = var9_11;
        int n12 = var9_11 & 1;
        if (n12 != 0) {
            n12 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n13 = n11 & 2;
        Object object4 = n13 != 0 ? new a() : object2;
        int n14 = n11 & 4;
        if (n14 != 0) {
            HomeTabId homeTabId = HomeTabId.TVChannel;
            n14 = homeTabId.getValue();
        } else {
            n14 = n8;
        }
        int n15 = n11 & 8;
        if (n15 != 0) {
            boolean bl2 = false;
        } else {
            boolean bl3 = bl;
        }
        int n16 = n11 & 0x10;
        n16 = n16 != 0 ? 2 : var5_6;
        int n17 = n11 & 0x20;
        Object object5 = n17 != 0 ? new b() : var6_8;
        int n18 = n11 & 0x40;
        Function1 function13 = n18 != 0 ? new c() : b9;
        Function function2 = (n11 &= 0x80) != 0 ? f$a.a : c9;
        object = this;
        object2 = object3;
        int n19 = n14;
        void var5_7 = var18_23;
        b9 = object5;
        c9 = function13;
        this((BaseHomeSubFragment)object3, (Function2)object4, n14, (boolean)var18_23, n16, (Function1)object5, function13, (Function0)function2);
    }

    public static /* synthetic */ Unit Q1(f f9, String string2, BaseItemProvider baseItemProvider) {
        return f.Y1(f9, string2, baseItemProvider);
    }

    public static /* synthetic */ Unit R1(int n8) {
        return f.W1(n8);
    }

    public static /* synthetic */ Unit S1(f f9, TvChannelItem tvChannelItem, int n8) {
        return f.Z1(f9, tvChannelItem, n8);
    }

    public static /* synthetic */ Unit T1(Function1 function1) {
        return f.X1(function1);
    }

    public static /* synthetic */ Unit U1(TvChannelItem tvChannelItem, int n8) {
        return f.V1(tvChannelItem, n8);
    }

    private static final Unit V1(TvChannelItem tvChannelItem, int n8) {
        Intrinsics.h(tvChannelItem, "<unused var>");
        return Unit.a;
    }

    private static final Unit W1(int n8) {
        return Unit.a;
    }

    private static final Unit X1(Function1 function1) {
        Intrinsics.h(function1, "callback");
        Boolean bl = Boolean.FALSE;
        function1.invoke(bl);
        return Unit.a;
    }

    private static final Unit Y1(f f9, String string2, BaseItemProvider baseItemProvider) {
        Intrinsics.h(string2, "key");
        Intrinsics.h(baseItemProvider, "provider");
        f9.O.add(string2);
        f9.F1(baseItemProvider);
        return Unit.a;
    }

    private static final Unit Z1(f object, TvChannelItem tvChannelItem, int n8) {
        Intrinsics.h(tvChannelItem, "channel");
        object = ((f)object).H;
        Integer n9 = n8;
        object.invoke(tvChannelItem, n9);
        return Unit.a;
    }

    public void B0(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        super.B0((BaseViewHolder)object);
        Function1 function1 = this.L;
        object = ((RecyclerView$b0)object).getBindingAdapterPosition();
        function1.invoke(object);
    }

    protected int N1(List object, int n8) {
        int n9;
        int n10;
        Object object2;
        int n11;
        Intrinsics.h(object, "data");
        object = (OperateItem)object.get(n8);
        Object object3 = ((OperateItem)object).getType();
        Object object4 = PostItemType.TV_CHANNEL_HEADER;
        Object object5 = ((PostItemType)((Object)object4)).getValue();
        n8 = Intrinsics.c(object3, object5) ? 1 : 0;
        if (n8 != 0) {
            return ((Enum)object4).ordinal();
        }
        object3 = ((OperateItem)object).getType();
        n8 = Intrinsics.c(object3, object5 = ((PostItemType)((Object)(object4 = PostItemType.TV_CHANNEL_ITEM))).getValue()) ? 1 : 0;
        if (n8 != 0) {
            return ((Enum)object4).ordinal();
        }
        object3 = PostItemType.Companion;
        object5 = ((OperateItem)object).getType();
        if (object5 == null) {
            object5 = "";
        }
        if ((object3 = ((PostItemType$a)object3).a((String)object5)) == (object5 = PostItemType.UGC_CUSTOM)) {
            return PostItemType.CUSTOM_DATA.ordinal();
        }
        object5 = PostItemType.UGC_SINGLE_IMAGE;
        if (object3 == object5) {
            return PostItemType.SINGLE_IMAGE.ordinal();
        }
        object5 = PostItemType.UGC_SPORT_LIVE;
        if (object3 == object5) {
            return PostItemType.SPORT_LIVE.ordinal();
        }
        int n12 = -1;
        if (object3 == null) {
            n11 = n12;
        } else {
            object2 = f$b.a;
            n10 = ((Enum)object3).ordinal();
            n11 = object2[n10];
        }
        if (n11 != n12) {
            n12 = 1;
            n10 = 0;
            Object object6 = null;
            if (n11 != n12) {
                int n13 = 2;
                if (n11 != n13) {
                    n12 = 3;
                    if (n11 != n12) {
                        object = this.O;
                        object5 = ((PostItemType)((Object)object3)).getValue();
                        n9 = object.contains(object5) ? 1 : 0;
                        if (n9 == 0) {
                            object5 = lg.a.a;
                            object = ((Enum)object3).name();
                            n8 = ((Enum)object3).ordinal();
                            object2 = new StringBuilder;
                            ((StringBuilder)object2)();
                            ((StringBuilder)object2).append("unregistered itemType: ");
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append("(");
                            ((StringBuilder)object2).append(n8);
                            ((StringBuilder)object2).append("), fallback to tv channel");
                            object6 = ((StringBuilder)object2).toString();
                            a$a.l((a$a)object5, "TvChannelAdapter", (String)object6, false, 4, null);
                            return ((Enum)object4).ordinal();
                        }
                        n9 = ((Enum)object3).ordinal();
                    } else {
                        if ((object = ((OperateItem)object).getBanner()) != null) {
                            object6 = ((BannerBean)object).getStyle();
                        }
                        if ((n9 = (int)(Intrinsics.c(object6, object = "HORIZONTAL") ? 1 : 0)) != 0) {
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
                object3 = ((OperateItem)object).getFeedsSubject();
                if (object3 != null) {
                    object3 = ((Subject)object3).getCover();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                object4 = ((OperateItem)object).getFeedsSubject();
                if (object4 != null && (object4 = ((Subject)object4).getTrailer()) != null && (object4 = ((Trailer)object4).getCover()) != null) {
                    object6 = object4;
                } else if ((object = ((OperateItem)object).getFeedsSubject()) != null) {
                    object6 = ((Subject)object).getStills();
                }
                object = HomeTabId.Companion;
                int n14 = this.I;
                object4 = n14;
                n9 = ((HomeTabId$a)object).h((Integer)object4, n12 != 0) ? 1 : 0;
                if (n9 != 0) {
                    object = PostItemType.EDUCATION_SUBJECT;
                    n9 = ((Enum)object).ordinal();
                } else if (object6 != null && (object3 == null || (n9 = (int)(Intrinsics.c(object = ((Cover)object6).getSize(), object4 = ((Cover)object3).getSize()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object6).getHeight(), object4 = ((Cover)object3).getHeight()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object6).getWidth(), object3 = ((Cover)object3).getWidth()) ? 1 : 0)) == 0)) {
                    object = PostItemType.SUBJECT;
                    n9 = ((Enum)object).ordinal();
                } else {
                    object = PostItemType.SINGLE_SUBJECT;
                    n9 = ((Enum)object).ordinal();
                }
            }
        } else {
            n9 = ((Enum)object4).ordinal();
        }
        return n9;
    }

    public final boolean a2(int n8) {
        Object object = this.getData();
        Object object2 = (OperateItem)CollectionsKt.l0((List)object, n8);
        if (object2 != null) {
            object2 = ((OperateItem)object2).getType();
        } else {
            n8 = 0;
            object2 = null;
        }
        object = PostItemType.TV_CHANNEL_ITEM.getValue();
        return Intrinsics.c(object2, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void n1(Collection collection) {
        ArrayList arrayList;
        f f9;
        block15: {
            boolean bl;
            f9 = this;
            arrayList = new ArrayList();
            Object object = collection == null ? (Collection)CollectionsKt.l() : collection;
            arrayList.addAll(object);
            if (collection == null) break block15;
            object = collection;
            object = collection;
            Iterator iterator = object.iterator();
            while (bl = iterator.hasNext()) {
                Object object2;
                boolean bl2;
                int n8;
                int n9;
                String string2;
                Object object3;
                Object object4;
                Object object5;
                block16: {
                    block12: {
                        Object object6;
                        int n10;
                        boolean bl3;
                        block14: {
                            block13: {
                                object5 = f9.O;
                                object = (OperateItem)iterator.next();
                                object4 = ((OperateItem)object).getType();
                                bl3 = CollectionsKt.b0((Iterable)object5, object4);
                                if (!bl3) {
                                    arrayList.remove(object);
                                    object4 = lg.a.a;
                                    object5 = ((OperateItem)object).getType();
                                    object3 = new StringBuilder();
                                    ((StringBuilder)object3).append("remove unSupport operate ");
                                    ((StringBuilder)object3).append((String)object5);
                                    string2 = ((StringBuilder)object3).toString();
                                    n9 = 4;
                                    n10 = 0;
                                    object3 = "SubTabViewModel";
                                    n8 = 0;
                                    object6 = null;
                                    a$a.f((a$a)object4, (String)object3, string2, false, n9, null);
                                }
                                try {
                                    object5 = Result.Companion;
                                    object5 = ((OperateItem)object).getType();
                                    object4 = PostItemType.RANKING_LIST_MULTI_TAB;
                                    object4 = ((PostItemType)((Object)object4)).getValue();
                                    bl3 = Intrinsics.c(object5, object4);
                                    if (!bl3) break block12;
                                    object5 = ((OperateItem)object).getRankingListData();
                                    if (object5 == null) {
                                        arrayList.remove(object);
                                        object4 = lg.a.a;
                                        object3 = "SubTabViewModel";
                                        string2 = "remove NEW_STYLE_RANKING: rankingListData is null";
                                        n9 = 4;
                                        n10 = 0;
                                        n8 = 0;
                                        object6 = null;
                                        a$a.f((a$a)object4, (String)object3, string2, false, n9, null);
                                        break block12;
                                    }
                                    object4 = ((RankingListData)object5).getItems();
                                    if (object4 != null) {
                                        object4 = (Iterable)object4;
                                        object3 = new ArrayList();
                                        object4 = object4.iterator();
                                        break block13;
                                    }
                                    object3 = null;
                                    break block14;
                                }
                                catch (Throwable throwable) {}
                                object5 = Result.Companion;
                                object = Result.constructor-impl(ResultKt.a(throwable));
                                break block16;
                            }
                            while (bl2 = object4.hasNext()) {
                                string2 = object4.next();
                                object6 = string2;
                                object6 = (RankingListItem)((Object)string2);
                                object2 = ((RankingListItem)object6).getSubjects();
                                n10 = 0;
                                if (object2 != null) {
                                    object2 = (Collection)object2;
                                    n9 = object2.isEmpty() ? 1 : 0;
                                    int n11 = 1;
                                    if ((n9 ^= n11) == n11) {
                                        n10 = n11;
                                    }
                                }
                                if (n10 == 0) {
                                    a$a a$a = lg.a.a;
                                    String string3 = "SubTabViewModel";
                                    object6 = ((RankingListItem)object6).getTitle();
                                    object2 = new StringBuilder();
                                    String string4 = "remove RankingListItem with empty subjects: ";
                                    ((StringBuilder)object2).append(string4);
                                    ((StringBuilder)object2).append((String)object6);
                                    string4 = ((StringBuilder)object2).toString();
                                    int n12 = 4;
                                    a$a.f(a$a, string3, string4, false, n12, null);
                                }
                                if (n10 == 0) continue;
                                object3.add(string2);
                            }
                        }
                        ((RankingListData)object5).setItems((List)object3);
                        if (object3 == null || (bl3 = object3.isEmpty())) {
                            arrayList.remove(object);
                            object4 = lg.a.a;
                            object3 = "SubTabViewModel";
                            string2 = "remove NEW_STYLE_RANKING: items is empty after filtering";
                            n9 = 4;
                            n10 = 0;
                            n8 = 0;
                            object6 = null;
                            a$a.f((a$a)object4, (String)object3, string2, false, n9, null);
                        }
                    }
                    object = Unit.a;
                    object = Result.constructor-impl(object);
                }
                if ((object = Result.exceptionOrNull-impl(object)) == null) continue;
                object5 = lg.a.a;
                object = ((Throwable)object).getMessage();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("setList error: ");
                ((StringBuilder)object4).append((String)object);
                object3 = ((StringBuilder)object4).toString();
                n8 = 4;
                n9 = 0;
                object2 = null;
                object4 = "SubTabViewModel";
                bl2 = false;
                string2 = null;
                a$a.f((a$a)object5, (String)object4, (String)object3, false, n8, null);
            }
        }
        super.n1(arrayList);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }
}

