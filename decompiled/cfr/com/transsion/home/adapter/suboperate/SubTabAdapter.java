/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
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
import com.transsion.home.adapter.suboperate.SubTabAdapter$a;
import com.transsion.home.adapter.suboperate.SubTabAdapter$registerCourse$1;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.adapter.suboperate.provider.a;
import com.transsion.home.adapter.suboperate.provider.b0;
import com.transsion.home.adapter.suboperate.provider.i;
import com.transsion.home.adapter.suboperate.provider.k;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.adapter.suboperate.provider.q;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.adapter.trending.provider.h;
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
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.preload.b;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostItemType$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class SubTabAdapter
extends BaseProviderMultiAdapter
implements r6.i {
    public static final int M = 8;
    private final int G;
    private Function1 H;
    private final boolean I;
    private final List J;
    private t1 K;
    private final e L;

    public SubTabAdapter(List object, Function1 object2, SubTabFragment object3, int n8, b object4, Function1 function, boolean bl, int n9, boolean bl2) {
        Intrinsics.h(object, "typeList");
        Intrinsics.h(object2, "onAppointmentCLick");
        Intrinsics.h(object3, "fragment");
        object = CollectionsKt.U0((Collection)object);
        super((List)object);
        this.G = n8;
        this.H = function;
        this.I = bl2;
        super();
        this.J = object;
        this.L = object = new e();
        super(this);
        String string2 = "home/vip_banner";
        if (bl2) {
            object2 = new c(n8, (BaseHomeSubFragment)object3);
            ((Fragment)object3).getLifecycle().a((t)object2);
            object3 = PostItemType.UGC_BANNER.getValue();
            function.invoke(object3, object2);
            object2 = PostItemType.UGC_MOVIE_RANK.getValue();
            object3 = new p(n8, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_MUSIC_RANK.getValue();
            object3 = new s(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_FILTER.getValue();
            object4 = n8;
            object3 = new j((Integer)object4, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.HASH_TAG.getValue();
            object4 = n8;
            object3 = new l((Integer)object4);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_RANKING_LIST.getValue();
            object3 = new w(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_VERTICAL_OPT_LIST.getValue();
            object3 = new f0(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.TRENDING_FEES_GRID.getValue();
            object3 = new FeedsGridUGCProvider(n9, n8);
            function.invoke(object2, object3);
            object2 = PostItemType.TRENDING_FEES_BIG.getValue();
            object3 = new FeedsBigUGCProvider(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_CUSTOM.getValue();
            object3 = new k(n8, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.FEEDS_TITLE.getValue();
            object3 = new r0();
            function.invoke(object2, object3);
            object2 = PostItemType.TRENDING_NATIVE_AD.getValue();
            object3 = new a();
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_SPORT_LIVE.getValue();
            object3 = new h0(n8, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.UGC_SINGLE_IMAGE.getValue();
            object3 = new com.transsion.home.adapter.trending.provider.b0();
            function.invoke(object2, object3);
            object2 = PostItemType.PREFERENCES.getValue();
            function.invoke(object2, object);
            object = PostItemType.MEMBER_BANNER.getValue();
            object2 = new h(string2);
            function.invoke(object, object2);
        } else {
            BaseItemProvider baseItemProvider = new i(n8, (BaseHomeSubFragment)object3);
            ((Fragment)object3).getLifecycle().a((t)((Object)baseItemProvider));
            Object object5 = new SubHorizontalBannerProvider(n8, (BaseHomeSubFragment)object3);
            ((Fragment)object3).getLifecycle().a((t)object5);
            SubMyCourseProvider subMyCourseProvider = new SubMyCourseProvider(n8);
            ((Fragment)object3).getLifecycle().a(subMyCourseProvider);
            boolean bl3 = true;
            object3 = new com.transsion.home.adapter.trending.provider.p(n8, (b)object4, bl3, bl);
            object4 = PostItemType.HORIZONTAL_BANNER.getValue();
            function.invoke(object4, object5);
            object4 = PostItemType.BANNER.getValue();
            function.invoke(object4, baseItemProvider);
            object4 = PostItemType.FILTER.getValue();
            object5 = n8;
            super((Integer)object5, bl);
            function.invoke(object4, baseItemProvider);
            object4 = PostItemType.APPOINTMENT_LIST.getValue();
            super((Function1)object2, n8);
            function.invoke(object4, baseItemProvider);
            object2 = PostItemType.CUSTOM_DATA.getValue();
            object4 = new k(n8, bl);
            function.invoke(object2, object4);
            object2 = PostItemType.SUBJECT.getValue();
            object4 = new q(n8, bl);
            function.invoke(object2, object4);
            object2 = PostItemType.SINGLE_SUBJECT.getValue();
            object4 = new SubFeedsSingleImageProvider(n8, bl);
            function.invoke(object2, object4);
            object2 = PostItemType.EDUCATION_SUBJECT.getValue();
            object4 = new SubFeedsEducationProvider(n8);
            function.invoke(object2, object4);
            object2 = PostItemType.TRENDING_NATIVE_AD.getValue();
            object4 = new a();
            function.invoke(object2, object4);
            object2 = PostItemType.OP_SUBJECTS_MOVIE.getValue();
            function.invoke(object2, object3);
            object2 = PostItemType.RANKING_MOVIE_HORIZONTAL.getValue();
            function.invoke(object2, object3);
            object2 = PostItemType.MY_COURSE.getValue();
            function.invoke(object2, subMyCourseProvider);
            object2 = PostItemType.FEEDS_TITLE.getValue();
            object3 = new r0();
            function.invoke(object2, object3);
            object2 = PostItemType.OP_RANKING.getValue();
            object3 = new SubRankingProvider(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.RANKING_LIST.getValue();
            object3 = new SubRankListProvider(n8);
            function.invoke(object2, object3);
            object2 = PostItemType.RANKING_LIST_MUSIC.getValue();
            object3 = new b0(n8, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.RANKING_LIST_MULTI_TAB.getValue();
            object3 = new l0(n8, bl);
            function.invoke(object2, object3);
            object2 = PostItemType.PREFERENCES.getValue();
            function.invoke(object2, object);
            object = PostItemType.POST_LIST.getValue();
            object2 = new k0(n8, bl);
            function.invoke(object, object2);
            object = PostItemType.MEMBER_BANNER.getValue();
            object2 = new h(string2);
            function.invoke(object, object2);
        }
    }

    public static /* synthetic */ Unit Q1(SubTabAdapter subTabAdapter, String string2, BaseItemProvider baseItemProvider) {
        return SubTabAdapter.R1(subTabAdapter, string2, baseItemProvider);
    }

    private static final Unit R1(SubTabAdapter subTabAdapter, String string2, BaseItemProvider baseItemProvider) {
        Intrinsics.h(string2, "key");
        Intrinsics.h(baseItemProvider, "provider");
        subTabAdapter.J.add(string2);
        subTabAdapter.F1(baseItemProvider);
        return Unit.a;
    }

    private final void U1() {
        boolean bl;
        Object object = HomeTabId.Companion;
        int n8 = this.G;
        Object object2 = n8;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, bl = true);
        if (!bl2) {
            return;
        }
        object2 = o0.a(y0.b());
        SubTabAdapter$registerCourse$1 subTabAdapter$registerCourse$1 = new SubTabAdapter$registerCourse$1(this, null);
        this.K = object = kotlinx.coroutines.i.d((n0)object2, null, null, subTabAdapter$registerCourse$1, 3, null);
    }

    public void B0(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        Function1 function1 = this.H;
        if (function1 != null) {
            object = n8;
            function1.invoke(object);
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
        int n12 = this.I;
        if (n12 && object3 != null) {
            object4 = PostItemType.UGC_CUSTOM;
            if (object3 == object4) {
                return PostItemType.CUSTOM_DATA.ordinal();
            }
            object4 = PostItemType.UGC_SINGLE_IMAGE;
            if (object3 == object4) {
                return PostItemType.SINGLE_IMAGE.ordinal();
            }
            object4 = PostItemType.UGC_SPORT_LIVE;
            if (object3 == object4) {
                return PostItemType.SPORT_LIVE.ordinal();
            }
        }
        n12 = -1;
        if (object3 == null) {
            n11 = n12;
        } else {
            object2 = SubTabAdapter$a.a;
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
                        object = this.J;
                        object4 = ((PostItemType)((Object)object3)).getValue();
                        n9 = object.contains(object4) ? 1 : 0;
                        if (n9 == 0) {
                            object4 = lg.a.a;
                            object = ((Enum)object3).name();
                            n8 = ((Enum)object3).ordinal();
                            object2 = new StringBuilder();
                            ((StringBuilder)object2).append("unregistered itemType: ");
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append("(");
                            ((StringBuilder)object2).append(n8);
                            ((StringBuilder)object2).append("), fallback to SUBJECT");
                            object5 = ((StringBuilder)object2).toString();
                            a$a.l((a$a)object4, "SubTabAdapter", (String)object5, false, 4, null);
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
                object3 = ((OperateItem)object).getFeedsSubject();
                if (object3 != null) {
                    object3 = ((Subject)object3).getCover();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                object2 = ((OperateItem)object).getFeedsSubject();
                if (object2 != null && (object2 = ((Subject)object2).getTrailer()) != null && (object2 = ((Trailer)object2).getCover()) != null) {
                    object5 = object2;
                } else if ((object = ((OperateItem)object).getFeedsSubject()) != null) {
                    object5 = ((Subject)object).getStills();
                }
                object = HomeTabId.Companion;
                n11 = this.G;
                object2 = n11;
                n9 = ((HomeTabId$a)object).h((Integer)object2, n12 != 0) ? 1 : 0;
                if (n9 != 0) {
                    object = PostItemType.EDUCATION_SUBJECT;
                    n9 = ((Enum)object).ordinal();
                } else if (object5 != null && (object3 == null || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getSize(), object4 = ((Cover)object3).getSize()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getHeight(), object4 = ((Cover)object3).getHeight()) ? 1 : 0)) == 0 || (n9 = (int)(Intrinsics.c(object = ((Cover)object5).getWidth(), object3 = ((Cover)object3).getWidth()) ? 1 : 0)) == 0)) {
                    object = PostItemType.SUBJECT;
                    n9 = ((Enum)object).ordinal();
                } else {
                    object = PostItemType.SINGLE_SUBJECT;
                    n9 = ((Enum)object).ordinal();
                }
            }
        } else {
            object = PostItemType.SUBJECT;
            n9 = ((Enum)object).ordinal();
        }
        return n9;
    }

    public final Function1 S1() {
        return this.H;
    }

    public final e T1() {
        return this.L;
    }

    public final void V1(Function1 function1) {
        this.H = function1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void n1(Collection collection) {
        ArrayList arrayList;
        SubTabAdapter subTabAdapter;
        block15: {
            boolean bl;
            subTabAdapter = this;
            arrayList = new ArrayList();
            Object object = collection == null ? new ArrayList() : collection;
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
                                object5 = subTabAdapter.J;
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
        this.U1();
        super.n1(arrayList);
    }

    public void onDetachedFromRecyclerView(RecyclerView object) {
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onDetachedFromRecyclerView((RecyclerView)object);
        object = this.K;
        if (object != null) {
            int n8 = 1;
            t1$a.b((t1)object, null, n8, null);
        }
    }
}

