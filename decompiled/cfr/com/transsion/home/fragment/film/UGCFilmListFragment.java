/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.film;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.bean.UgcGenreTopRespGenreItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.film.UGCFilmListFragment$a;
import com.transsion.home.fragment.film.UGCFilmListFragment$b;
import com.transsion.home.fragment.film.UGCFilmListFragment$c;
import com.transsion.home.viewmodel.UGCFilmListViewModel;
import com.transsion.home.viewmodel.UGCRankingViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import ej.f$a;
import ej.f$b;
import gl.n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kl.a;
import kl.b;
import kl.c;
import kl.d;
import kl.e;
import kl.f;
import kl.g;
import kl.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import oh.h;

public final class UGCFilmListFragment
extends PageStatusFragment {
    public static final UGCFilmListFragment$a p;
    public static final int q;
    private UGCFilmListViewModel a;
    private String b = "0";
    private String c;
    private String d;
    private String e;
    private hl.b f;
    private com.transsion.home.adapter.e g;
    private String h;
    private boolean i;
    private String j;
    private String k;
    private UGCRankingViewModel l;
    private nl.a m;
    private long n;
    private boolean o;

    static {
        UGCFilmListFragment$a uGCFilmListFragment$a;
        p = uGCFilmListFragment$a = new UGCFilmListFragment$a(null);
        q = 8;
    }

    public UGCFilmListFragment() {
        String string2;
        this.c = string2 = "";
        this.d = string2;
        this.e = string2;
        this.h = string2;
        this.j = string2;
        this.k = string2;
    }

    private static final void A0(UGCFilmListFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object4 = "view";
        Intrinsics.h(object3, (String)object4);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        int n9 = object2 instanceof UGCContent;
        if (n9 != 0) {
            object2 = (UGCContent)object2;
            n9 = 3;
            object4 = null;
            ov.c.f((UGCContent)object2, null, null, n9, null);
            object3 = ((UGCContent)object2).getVideo();
            if (object3 != null) {
                object3 = ((UGCVideo)object3).getUgcVideoId();
            } else {
                n9 = 0;
                object3 = null;
            }
            Object object5 = ((UGCContent)object2).getVideo();
            if (object5 != null && (object5 = ((UGCVideo)object5).getBelongToCollection()) != null) {
                object4 = ((UGCVideoBelongToCollection)object5).getCollectionId();
            }
            object5 = lg.a.a;
            String string2 = ((UGCContent)object2).getTopicType();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("initFilmListAdapter: item clicked, position=");
            charSequence.append(n8);
            charSequence.append(", topicType=");
            charSequence.append(string2);
            charSequence.append(", videoId=");
            charSequence.append((String)object3);
            charSequence.append(", collectionId=");
            charSequence.append((String)object4);
            charSequence = charSequence.toString();
            int n10 = 4;
            a$a.f((a$a)object5, "FilmListFragment", (String)charSequence, false, n10, null);
            HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
            object5 = "module_name";
            string2 = "item";
            hashMap.put(object5, string2);
            boolean bl = ((UGCFilmListFragment)object).i;
            if (bl) {
                object5 = "rank_category";
                string2 = ((UGCFilmListFragment)object).j;
                hashMap.put(object5, string2);
            }
            object5 = "";
            if (object4 == null) {
                object4 = object5;
            }
            string2 = "belong_to_collection_id";
            hashMap.put(string2, object4);
            if (object3 == null) {
                object3 = object5;
            }
            object4 = "content_id";
            hashMap.put(object4, object3);
            object3 = ((UGCContent)object2).getVideo();
            if (object3 == null || (object3 = ((UGCVideo)object3).getSubjectId()) == null) {
                object3 = object5;
            }
            hashMap.put("refer_subject_id", object3);
            object3 = "content_type";
            object4 = "ugc_video";
            hashMap.put(object3, object4);
            object2 = ((UGCContent)object2).getVideo();
            if (object2 != null && (object2 = ((UGCVideo)object2).getOps()) != null) {
                object5 = object2;
            }
            hashMap.put("ops", object5);
            object2 = com.transsion.baselib.helper.a.a;
            object = ((UGCFilmListFragment)object).getPageName();
            ((com.transsion.baselib.helper.a)object2).f((String)object, hashMap);
        }
    }

    private final void B0() {
        Object object;
        boolean bl;
        Object object2 = (n)this.getMViewBinding();
        if (object2 != null && (object2 = ((n)object2).f) != null) {
            bl = true;
            ((SwipeRefreshLayout)object2).setEnabled(bl);
            object = new e(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        if ((object2 = (n)this.getMViewBinding()) != null && (object2 = ((n)object2).e) != null) {
            Object object3 = ((View)object2).getContext();
            object = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            bl = false;
            ((RecyclerView)object2).setItemAnimator(null);
            UGCFilmListFragment$b uGCFilmListFragment$b = new UGCFilmListFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            object3 = object;
            object = new hl.b(f9, uGCFilmListFragment$b, false, n8, null);
            int n9 = 2;
            ((hl.b)object).l(n9);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            this.f = object;
            object = this.x0();
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void C0(UGCFilmListFragment object) {
        boolean bl;
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "FilmListFragment";
        String string3 = "initRecyclerView: user pull to refresh";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object2 = ((UGCFilmListFragment)object).f;
        if (object2 != null) {
            ((hl.b)object2).e();
        }
        if (bl = ((UGCFilmListFragment)object).i) {
            object = ((UGCFilmListFragment)object).l;
            if (object != null) {
                ((UGCRankingViewModel)object).n();
            }
        } else {
            object = ((UGCFilmListFragment)object).a;
            if (object != null) {
                ((UGCFilmListViewModel)object).p();
            }
        }
    }

    private static final void D0(UGCFilmListFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final Unit E0(UGCFilmListFragment object, String string2) {
        int n8 = ((UGCFilmListFragment)object).i;
        if (n8 == 0) {
            Object object2 = (n)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((n)object2).g) != null && (object2 = ((TitleLayout)object2).getTitleView()) != null && (object2 = ((AppCompatTextView)object2).getText()) != null) {
                object2 = object2.toString();
            } else {
                n8 = 0;
                object2 = null;
            }
            if ((object2 == null || (n8 = object2.length()) == 0) && string2 != null && (n8 = string2.length()) > 0) {
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("filmListDescLiveData: set title from desc='");
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append("'");
                String string3 = ((StringBuilder)object2).toString();
                int n9 = 4;
                String string4 = "FilmListFragment";
                a$a.f(a$a, string4, string3, false, n9, null);
                ((UGCFilmListFragment)object).e = string2;
                object = (n)((PageStatusFragment)object).getMViewBinding();
                if (object != null && (object = ((n)object).g) != null) {
                    ((TitleLayout)object).setTitleText(string2);
                }
            }
        }
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit F0(UGCFilmListFragment object, List object2) {
        boolean bl;
        Object object3;
        boolean bl2;
        Object object4;
        Object object5;
        Iterator iterator;
        if (object2 != null) {
            boolean bl3;
            iterator = object2;
            iterator = (Iterable)object2;
            int bl22 = CollectionsKt.v((Iterable)((Object)iterator), 10);
            object5 = new ArrayList(bl22);
            iterator = iterator.iterator();
            while (bl3 = iterator.hasNext()) {
                object4 = ((UgcGenreTopRespGenreItem)iterator.next()).getUgcContent();
                object5.add(object4);
            }
        } else {
            object5 = CollectionsKt.l();
        }
        iterator = lg.a.a;
        if (object2 != null) {
            int n8 = object2.size();
            object4 = n8;
        } else {
            boolean bl4 = false;
            object4 = null;
        }
        int n9 = object5.size();
        boolean bl5 = true;
        if (object2 == null) {
            bl2 = bl5;
        } else {
            bl2 = false;
            object3 = null;
        }
        boolean bl6 = ((UGCFilmListFragment)object).i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("filmListLiveData: data received, rawItems=");
        stringBuilder.append(object4);
        stringBuilder.append(", flattened=");
        stringBuilder.append(n9);
        stringBuilder.append(", isNull=");
        stringBuilder.append(bl2);
        stringBuilder.append(", isRankingMode=");
        stringBuilder.append(bl6);
        object3 = stringBuilder.toString();
        int n10 = 4;
        Object object6 = "FilmListFragment";
        bl6 = false;
        String string2 = null;
        object4 = iterator;
        a$a.f(iterator, (String)object6, (String)object3, false, n10, null);
        boolean bl7 = ((UGCFilmListFragment)object).i;
        if (!bl7) {
            ((PageStatusFragment)object).showContentView();
        }
        if ((object4 = (n)((PageStatusFragment)object).getMViewBinding()) != null && (object4 = ((n)object4).f) != null) {
            ((SwipeRefreshLayout)object4).setRefreshing(false);
        }
        if ((object4 = ((UGCFilmListFragment)object).g) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (bl = ((r6.f)object4).r()) == bl5 && (object4 = ((UGCFilmListFragment)object).g) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((r6.f)object4).s();
        }
        if (object2 != null) {
            boolean bl8;
            boolean bl9;
            long l8;
            long l9;
            long l10;
            long l11;
            boolean bl10;
            void var4_14;
            boolean bl11;
            object4 = ((UGCFilmListFragment)object).g;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (bl11 = object4.isEmpty()) == bl5) {
                boolean bl12 = bl5;
            } else {
                boolean bl13 = false;
                object4 = null;
            }
            boolean bl14 = ((UGCFilmListFragment)object).i;
            if (!bl14 && var4_14 != false && !(bl10 = ((UGCFilmListFragment)object).o) && (l11 = (l10 = (l9 = ((UGCFilmListFragment)object).n) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                l9 = System.currentTimeMillis();
                l8 = ((UGCFilmListFragment)object).n;
                l9 -= l8;
                object3 = ((PageStatusFragment)object).getLogViewConfig();
                if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
                    string2 = "load_duration";
                    object4 = String.valueOf(l9);
                    ((HashMap)object3).put(string2, object4);
                }
                ((UGCFilmListFragment)object).o = bl5;
            }
            int n11 = object5.size();
            object4 = ((UGCFilmListFragment)object).g;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                int n12 = object4.size();
                object4 = n12;
            } else {
                boolean bl15 = false;
                object4 = null;
            }
            object6 = ((UGCFilmListFragment)object).a;
            if (object6 != null) {
                boolean bl16 = ((UGCFilmListViewModel)object6).l();
                object6 = bl16;
            } else {
                boolean bl17 = false;
                object6 = null;
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("filmListLiveData: received ");
            ((StringBuilder)object3).append(n11);
            ((StringBuilder)object3).append(" contents, currentListSize=");
            ((StringBuilder)object3).append(object4);
            ((StringBuilder)object3).append(", hasMore=");
            ((StringBuilder)object3).append(object6);
            object3 = ((StringBuilder)object3).toString();
            n10 = 4;
            object6 = "FilmListFragment";
            bl6 = false;
            string2 = null;
            object4 = iterator;
            a$a.f(iterator, (String)object6, (String)object3, false, n10, null);
            object4 = ((UGCFilmListFragment)object).a;
            if (object4 == null || (bl9 = ((UGCFilmListViewModel)object4).l()) != bl5) {
                n10 = 4;
                object6 = "FilmListFragment";
                object3 = "filmListLiveData: no more data, load more end";
                bl6 = false;
                string2 = null;
                object4 = iterator;
                a$a.f(iterator, (String)object6, (String)object3, false, n10, null);
                object4 = ((UGCFilmListFragment)object).g;
                if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    r6.f.u((r6.f)object4, false, bl5 ? 1 : 0, null);
                }
            }
            object4 = ((UGCFilmListFragment)object).g;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (bl8 = object4.isEmpty()) == bl5 && n11 == 0) {
                boolean bl18 = ((UGCFilmListFragment)object).i;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("filmListLiveData: empty data, isRankingMode=");
                ((StringBuilder)object5).append(bl18);
                object3 = ((StringBuilder)object5).toString();
                n10 = 4;
                object6 = "FilmListFragment";
                bl6 = false;
                string2 = null;
                object4 = iterator;
                a$a.f(iterator, (String)object6, (String)object3, false, n10, null);
                bl18 = ((UGCFilmListFragment)object).i;
                if (!bl18) {
                    ((PageStatusFragment)object).showEmptyView(bl5);
                }
            } else {
                super.K0((List)object2);
            }
            if ((object = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                ((hj.b)object).k(bl5);
            }
        } else {
            boolean bl19 = ((UGCFilmListFragment)object).i;
            object5 = new StringBuilder();
            object4 = "filmListLiveData: data is null, isRankingMode=";
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append(bl19);
            object2 = ((StringBuilder)object5).toString();
            object5 = "FilmListFragment";
            ((a$a)((Object)iterator)).i((String)object5, (String)object2, bl5);
            object2 = (n)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((n)object2).f) != null) {
                ((SwipeRefreshLayout)object2).setRefreshing(false);
            }
            if (!(bl19 = ((UGCFilmListFragment)object).i) && (object2 = ((UGCFilmListFragment)object).g) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (bl19 = object2.isEmpty()) == bl5) {
                ((PageStatusFragment)object).showEmptyView(bl5);
            }
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void G0(Cover object) {
        block10: {
            Unit unit;
            int n8;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block11: {
                Throwable throwable2;
                block9: {
                    block8: {
                        boolean bl;
                        object5 = this.getActivity();
                        if (object5 == null) {
                            return;
                        }
                        object4 = (n)this.getMViewBinding();
                        object3 = "";
                        if (object4 != null && (object4 = ((n)object4).c) != null) {
                            object2 = ej.f.a;
                            object5 = ((f$a)object2).m((Context)object5);
                            if (object == null || (object2 = ((Cover)object).getUrl()) == null) {
                                object2 = object3;
                            }
                            object5 = ((f$b)object5).g((String)object2);
                            if (object == null || (object2 = ((Cover)object).getThumbnail()) == null) {
                                object2 = object3;
                            }
                            object5 = ((f$b)object5).l((String)object2);
                            ((f$b)object5).d((ImageView)object4);
                        }
                        if (object == null || (object5 = ((Cover)object).getAverageHueDark()) == null) break block10;
                        object4 = null;
                        n8 = 2;
                        String string2 = "#";
                        unit = null;
                        boolean bl2 = StringsKt.c0((CharSequence)object5, string2, false, n8, null);
                        if (bl2 != (bl = true)) return;
                        try {
                            object5 = Result.Companion;
                            object = ((Cover)object).getAverageHueDark();
                            if (object != null) {
                                object3 = object;
                            }
                            int n9 = Color.parseColor((String)object3);
                            object5 = this.m;
                            if (object5 == null) break block8;
                            object = n9;
                            ((nl.a)object5).a((Integer)object);
                            unit = Unit.a;
                        }
                        catch (Throwable throwable2) {
                            break block9;
                        }
                    }
                    object = Result.constructor-impl(unit);
                    break block11;
                }
                object5 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object != null) {
                object5 = lg.a.a;
                int n10 = 4;
                unit = null;
                object4 = "FilmListFragment";
                object3 = "initRecyclerView: parseColor failed, use default color";
                n8 = 0;
                object2 = null;
                a$a.l((a$a)object5, (String)object4, (String)object3, false, n10, null);
            }
        }
    }

    private static final Unit I0(UGCFilmListFragment object, UGCRankAllData uGCRankAllData) {
        Object object2;
        Object object3;
        a$a a$a = lg.a.a;
        int n8 = 0;
        Object object4 = null;
        if (uGCRankAllData != null && (object3 = uGCRankAllData.getItems()) != null) {
            int n9 = object3.size();
            object3 = n9;
        } else {
            boolean bl = false;
            object3 = null;
        }
        if (uGCRankAllData != null && (object2 = uGCRankAllData.getPager()) != null) {
            object4 = ((Pager)object2).getHasMore();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("loadMoreLiveData: received data, items size=");
        ((StringBuilder)object2).append(object3);
        ((StringBuilder)object2).append(", hasMore=");
        ((StringBuilder)object2).append(object4);
        object2 = ((StringBuilder)object2).toString();
        int n10 = 4;
        object3 = "FilmListFragment";
        object4 = a$a;
        a$a.f(a$a, (String)object3, (String)object2, false, n10, null);
        if (uGCRankAllData == null) {
            n10 = 4;
            object3 = "FilmListFragment";
            object2 = "loadMoreLiveData: data is null, load more failed";
            a$a.z(a$a, (String)object3, (String)object2, false, n10, null);
            object = ((UGCFilmListFragment)object).g;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).v();
            }
        } else {
            object4 = uGCRankAllData.getItems();
            if (object4 == null) {
                object4 = CollectionsKt.l();
            }
            Object object5 = object4;
            n8 = object4.size();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("loadMoreLiveData: add ");
            ((StringBuilder)object3).append(n8);
            ((StringBuilder)object3).append(" items to list");
            object2 = ((StringBuilder)object3).toString();
            n10 = 4;
            object3 = "FilmListFragment";
            object4 = a$a;
            a$a.f(a$a, (String)object3, (String)object2, false, n10, null);
            object4 = ((UGCFilmListFragment)object).g;
            if (object4 != null) {
                object5 = (Collection)object5;
                ((BaseQuickAdapter)object4).q((Collection)object5);
            }
            if ((object4 = (n)((PageStatusFragment)object).getMViewBinding()) != null && (object4 = ((n)object4).e) != null) {
                object3 = new f((UGCFilmListFragment)object, uGCRankAllData);
                long l8 = 300L;
                ((View)object4).postDelayed((Runnable)object3, l8);
            }
        }
        return Unit.a;
    }

    private static final void J0(UGCFilmListFragment object, UGCRankAllData object2) {
        boolean bl;
        Object object3;
        int n8;
        Object object4 = ((UGCFilmListFragment)object).g;
        int n9 = 1;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (n8 = ((r6.f)object4).r()) == n9 && (object4 = ((UGCFilmListFragment)object).g) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((r6.f)object4).s();
        }
        object2 = ((UGCRankAllData)object2).getPager();
        n8 = 0;
        object4 = null;
        if (object2 != null) {
            object2 = ((Pager)object2).getHasMore();
            object3 = Boolean.TRUE;
            bl = Intrinsics.c(object2, object3);
        } else {
            bl = false;
            object2 = null;
        }
        if (!bl) {
            object3 = lg.a.a;
            int n10 = 4;
            String string2 = "FilmListFragment";
            String string3 = "loadMoreLiveData: no more data, load more end";
            a$a.f((a$a)object3, string2, string3, false, n10, null);
            object = ((UGCFilmListFragment)object).g;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                bl = false;
                object2 = null;
                r6.f.u((r6.f)object, false, n9, null);
            }
        }
    }

    private final void K0(List object) {
        String string2;
        String string3;
        int n8;
        Object object2;
        Object object3;
        Serializable serializable;
        boolean bl;
        int n9;
        Serializable serializable2;
        block26: {
            boolean bl2;
            String string4;
            Object object4;
            int n10;
            block28: {
                block27: {
                    block25: {
                        object = (Iterable)object;
                        serializable2 = new ArrayList();
                        object = object.iterator();
                        while ((n10 = object.hasNext()) != 0) {
                            object4 = ((UgcGenreTopRespGenreItem)object.next()).getUgcContent();
                            if (object4 == null) continue;
                            serializable2.add(object4);
                        }
                        object = this.g;
                        n10 = 0;
                        object4 = null;
                        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                            n9 = object.size();
                        } else {
                            n9 = 0;
                            object = null;
                        }
                        UGCFilmListViewModel uGCFilmListViewModel = this.a;
                        if (uGCFilmListViewModel != null) {
                            bl = uGCFilmListViewModel.n();
                        } else {
                            bl = false;
                            uGCFilmListViewModel = null;
                        }
                        string4 = " -> ";
                        serializable = null;
                        if (bl || n9 == 0) break block25;
                        object3 = this.g;
                        if (object3 != null) {
                            ((BaseQuickAdapter)object3).q((Collection)((Object)serializable2));
                        }
                        if ((object3 = this.g) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                            n10 = object3.size();
                        }
                        object3 = lg.a.a;
                        int n11 = serializable2.size();
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("updateData: load more, add ");
                        ((StringBuilder)object2).append(n11);
                        ((StringBuilder)object2).append(" items, list size: ");
                        ((StringBuilder)object2).append(n9);
                        ((StringBuilder)object2).append(string4);
                        ((StringBuilder)object2).append(n10);
                        object2 = ((StringBuilder)object2).toString();
                        n8 = 4;
                        string3 = "FilmListFragment";
                        string2 = null;
                        a$a.f((a$a)object3, string3, (String)object2, false, n8, null);
                        break block26;
                    }
                    object3 = this.f;
                    if (object3 != null) {
                        ((hl.b)object3).e();
                    }
                    if ((object3 = (UGCContent)CollectionsKt.k0(serializable2)) != null && (object3 = ((UGCContent)object3).getVideo()) != null) {
                        object3 = ((UGCVideo)object3).getCategory();
                    } else {
                        bl2 = false;
                        object3 = null;
                    }
                    string3 = UGCVideoType.EDUCATION.getValue();
                    bl2 = Intrinsics.c(object3, string3);
                    if (bl2) break block27;
                    object3 = this.g;
                    if (object3 != null) {
                        bl2 = ((com.transsion.home.adapter.e)object3).Q1();
                    } else {
                        bl2 = false;
                        object3 = null;
                    }
                    if (!bl2) break block28;
                }
                n10 = 1;
            }
            if ((object3 = this.g) != null) {
                ((com.transsion.home.adapter.e)object3).R1(n10 != 0);
            }
            if ((object4 = this.g) != null) {
                ((BaseQuickAdapter)object4).n1((Collection)((Object)serializable2));
            }
            if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
                object3 = (UGCContent)CollectionsKt.k0(serializable2);
                if (object3 != null && (object3 = ((UGCContent)object3).getVideo()) != null) {
                    object3 = ((UGCVideo)object3).getOps();
                } else {
                    bl2 = false;
                    object3 = null;
                }
                string3 = "ops";
                ((HashMap)object4).put(string3, object3);
            }
            object2 = lg.a.a;
            n10 = serializable2.size();
            object3 = new StringBuilder();
            string3 = "updateData: refresh or first load, replace data. size: ";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(n9);
            ((StringBuilder)object3).append(string4);
            ((StringBuilder)object3).append(n10);
            String string5 = ((StringBuilder)object3).toString();
            int n12 = 4;
            string2 = "FilmListFragment";
            a$a.f((a$a)object2, string2, string5, false, n12, null);
        }
        if ((bl || n9 == 0) && (n9 = (int)(serializable2.isEmpty() ? 1 : 0)) == 0) {
            object = (UGCContent)CollectionsKt.k0(serializable2);
            if (object != null && (serializable2 = ((UGCContent)object).getVideo()) != null && (serializable2 = ((UGCVideo)serializable2).getCover()) != null) {
                serializable = serializable2;
            } else if (object != null && (object = ((UGCContent)object).getCollection()) != null) {
                serializable = ((UGCCollection)object).getCover();
            }
            object3 = lg.a.a;
            n8 = 4;
            string3 = "FilmListFragment";
            object2 = "updateData: refresh or first load, set top ";
            string2 = null;
            a$a.f((a$a)object3, string3, (String)object2, false, n8, null);
            n9 = this.i ? 1 : 0;
            if (n9 == 0) {
                this.G0((Cover)serializable);
            }
        }
    }

    public static /* synthetic */ void j0(UGCFilmListFragment uGCFilmListFragment) {
        UGCFilmListFragment.y0(uGCFilmListFragment);
    }

    public static /* synthetic */ Unit k0(UGCFilmListFragment uGCFilmListFragment, String string2) {
        return UGCFilmListFragment.E0(uGCFilmListFragment, string2);
    }

    public static /* synthetic */ void l0(UGCFilmListFragment uGCFilmListFragment, UGCRankAllData uGCRankAllData) {
        UGCFilmListFragment.J0(uGCFilmListFragment, uGCRankAllData);
    }

    public static /* synthetic */ void m0(UGCFilmListFragment uGCFilmListFragment) {
        UGCFilmListFragment.C0(uGCFilmListFragment);
    }

    public static /* synthetic */ Unit n0(UGCFilmListFragment uGCFilmListFragment, List list2) {
        return UGCFilmListFragment.F0(uGCFilmListFragment, list2);
    }

    public static /* synthetic */ void o0(UGCFilmListFragment uGCFilmListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCFilmListFragment.A0(uGCFilmListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void p0(UGCFilmListFragment uGCFilmListFragment, View view) {
        UGCFilmListFragment.D0(uGCFilmListFragment, view);
    }

    public static /* synthetic */ void q0(UGCFilmListFragment uGCFilmListFragment) {
        UGCFilmListFragment.z0(uGCFilmListFragment);
    }

    public static /* synthetic */ Unit r0(UGCFilmListFragment uGCFilmListFragment, UGCRankAllData uGCRankAllData) {
        return UGCFilmListFragment.I0(uGCFilmListFragment, uGCRankAllData);
    }

    private final void reload() {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.loadDefaultData();
        } else {
            this.showLoadingView();
            this.showNoNetworkViewDelayed();
        }
    }

    public static final /* synthetic */ com.transsion.home.adapter.e s0(UGCFilmListFragment uGCFilmListFragment) {
        return uGCFilmListFragment.g;
    }

    public static final /* synthetic */ String t0(UGCFilmListFragment uGCFilmListFragment) {
        return uGCFilmListFragment.e;
    }

    public static final /* synthetic */ String u0(UGCFilmListFragment uGCFilmListFragment) {
        return uGCFilmListFragment.j;
    }

    public static final /* synthetic */ boolean v0(UGCFilmListFragment uGCFilmListFragment) {
        return uGCFilmListFragment.i;
    }

    private final com.transsion.home.adapter.e x0() {
        ArrayList arrayList;
        Object object = HomeTabId.Companion;
        Object object2 = StringsKt.v(this.b);
        boolean bl = false;
        g g9 = null;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, false);
        boolean bl3 = true;
        if (bl2 || (bl2 = StringsKt.H((String)(object = UGCVideoType.EDUCATION.getValue()), arrayList = this.k, bl3))) {
            bl = bl3;
        }
        arrayList = new ArrayList();
        hl.b b9 = this.f;
        boolean bl4 = this.i;
        object = new com.transsion.home.adapter.e(arrayList, b9, bl4, bl);
        ((BaseQuickAdapter)object).h0().z(bl3);
        ((BaseQuickAdapter)object).h0().y(bl3);
        object2 = ((BaseQuickAdapter)object).h0();
        g9 = new g(this);
        ((r6.f)object2).D(g9);
        object2 = new kl.h(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        this.g = object;
        Intrinsics.e(object);
        return object;
    }

    private static final void y0(UGCFilmListFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            a$a a$a = lg.a.a;
            bl = ((UGCFilmListFragment)object).i;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("initFilmListAdapter: trigger load more, isRankingMode=");
            charSequence.append(bl);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "FilmListFragment";
            boolean bl2 = false;
            a$a.f(a$a, (String)charSequence, string2, false, n8, null);
            bl = ((UGCFilmListFragment)object).i;
            if (bl) {
                object = ((UGCFilmListFragment)object).l;
                if (object != null) {
                    ((UGCRankingViewModel)object).m();
                }
            } else {
                object = ((UGCFilmListFragment)object).a;
                if (object != null) {
                    ((UGCFilmListViewModel)object).o();
                }
            }
        } else {
            object2 = lg.a.a;
            int n9 = 4;
            boolean bl3 = false;
            Object object3 = "FilmListFragment";
            String string3 = "initFilmListAdapter: no network, load more failed";
            Object var5_8 = null;
            a$a.z((a$a)object2, (String)object3, string3, false, n9, null);
            object2 = (n)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((n)object2).e) != null) {
                object3 = new i((UGCFilmListFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
    }

    private static final void z0(UGCFilmListFragment object) {
        object = ((UGCFilmListFragment)object).g;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    public final void H0(UGCRankingViewModel object) {
        Intrinsics.h(object, "viewModel");
        a$a.f(lg.a.a, "FilmListFragment", "setupRankingViewModel: setup ranking mode, disable self error handling", false, 4, null);
        this.l = object;
        this.i = true;
        ((UGCRankingViewModel)object).j().p(this);
        object = ((UGCRankingViewModel)object).j();
        d d9 = new d(this);
        UGCFilmListFragment$c uGCFilmListFragment$c = new UGCFilmListFragment$c(d9);
        ((LiveData)object).j(this, uGCFilmListFragment$c);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void L0(UGCRankAllData var1_1, String var2_2) {
        block27: {
            Intrinsics.h(var2_2, "rankCategory");
            var3_3 = lg.a.a;
            if (var1_1 != null && (var4_4 = var1_1.getItems()) != null) {
                var5_5 = var4_4.size();
                var4_4 = var5_5;
            } else {
                var5_5 = 0;
                var4_4 = null;
            }
            if (var1_1 != null) {
                var6_6 = var1_1.getTitle();
            } else {
                var7_7 = false;
                var6_6 = null;
            }
            var8_8 /* !! */  = new StringBuilder();
            var8_8 /* !! */ .append("updateRankData: items size=");
            var8_8 /* !! */ .append(var4_4);
            var8_8 /* !! */ .append(", title=");
            var8_8 /* !! */ .append(var6_6);
            var8_8 /* !! */  = var8_8 /* !! */ .toString();
            var9_9 = 4;
            var6_6 = "FilmListFragment";
            var4_4 = var3_3;
            a$a.f(var3_3, var6_6, (String)var8_8 /* !! */ , false, var9_9, null);
            this.i = var10_10 = true;
            if (var1_1 == null || (var4_4 = (Collection)var1_1.getItems()) == null || (var5_5 = (int)var4_4.isEmpty()) != 0) break block27;
            var4_4 = this.f;
            if (var4_4 != null) {
                var4_4.e();
            }
            this.j = var2_2;
            var4_4 = this.getLogViewConfig();
            if (var4_4 != null) {
                var4_4.m(false);
            }
            if ((var4_4 = this.getLogViewConfig()) != null) {
                var4_4.k(var10_10);
            }
            if ((var4_4 = this.getLogViewConfig()) != null && (var4_4 = var4_4.g()) != null && (var7_7 = this.i)) {
                var6_6 = "rank_category";
                var4_4.put(var6_6, var2_2);
            }
            if ((var2_2 = var1_1.getItems()) != null) {
                var11_11 = var2_2.size();
                var2_2 = (int)var11_11;
            } else {
                var11_11 = false;
                var2_2 = null;
            }
            var4_4 = new StringBuilder();
            var4_4.append("updateRankData: items from ");
            var4_4.append(var2_2);
            var4_4.append(" ugcContent");
            var8_8 /* !! */  = var4_4.toString();
            var9_9 = 4;
            var6_6 = "FilmListFragment";
            var4_4 = var3_3;
            a$a.f(var3_3, var6_6, (String)var8_8 /* !! */ , false, var9_9, null);
            var2_2 = var1_1.getItems();
            if (var2_2 != null && (var2_2 = (UGCContent)CollectionsKt.k0((List)var2_2)) != null && (var2_2 = var2_2.getVideo()) != null) {
                var2_2 = var2_2.getCategory();
            } else {
                var11_11 = false;
                var2_2 = null;
            }
            var4_4 = UGCVideoType.EDUCATION.getValue();
            var11_11 = Intrinsics.c(var2_2, var4_4);
            if (var11_11) ** GOTO lbl-1000
            var2_2 = this.g;
            if (var2_2 != null) {
                var11_11 = var2_2.Q1();
            } else {
                var11_11 = false;
                var2_2 = null;
            }
            if (!var11_11) {
                var11_11 = false;
                var2_2 = null;
            } else lbl-1000:
            // 2 sources

            {
                var11_11 = var10_10;
            }
            var4_4 = this.g;
            if (var4_4 != null) {
                var4_4.R1(var11_11);
            }
            if ((var2_2 = this.g) != null) {
                var4_4 = var1_1.getItems();
                var2_2.n1((Collection)var4_4);
            }
            if ((var1_1 = var1_1.getPager()) != null) {
                var1_1 = var1_1.getHasMore();
                var2_2 = Boolean.TRUE;
                var12_12 = Intrinsics.c(var1_1, var2_2);
            } else {
                var12_12 = false;
                var1_1 = null;
            }
            if (var12_12) {
                var9_9 = 4;
                var6_6 = "FilmListFragment";
                var8_8 /* !! */  = "updateRankData: has more data, enable load more";
                var4_4 = var3_3;
                a$a.f(var3_3, var6_6, (String)var8_8 /* !! */ , false, var9_9, null);
                var1_1 = this.g;
                if (var1_1 != null && (var1_1 = var1_1.h0()) != null) {
                    var1_1.z(var10_10);
                }
                if ((var1_1 = this.g) != null && (var1_1 = var1_1.h0()) != null) {
                    var1_1.y(var10_10);
                }
            } else {
                var9_9 = 4;
                var6_6 = "FilmListFragment";
                var8_8 /* !! */  = "updateRankData: no more data, load more end";
                var4_4 = var3_3;
                a$a.f(var3_3, var6_6, (String)var8_8 /* !! */ , false, var9_9, null);
                var1_1 = this.g;
                if (var1_1 != null && (var1_1 = var1_1.h0()) != null) {
                    r6.f.u((r6.f)var1_1, false, (int)var10_10, null);
                }
            }
            if ((var1_1 = (n)this.getMViewBinding()) != null && (var1_1 = var1_1.e) != null) {
                var1_1.scrollToPosition(0);
            }
            if ((var1_1 = (n)this.getMViewBinding()) != null && (var1_1 = var1_1.f) != null) {
                var1_1.setRefreshing(false);
            }
            this.showContentView();
            return;
        }
        this.j = var2_2;
        this.showEmptyView(false);
        var4_4 = var3_3;
        a$a.z(var3_3, "FilmListFragment", "updateRankData: data is null", false, 4, null);
    }

    public final String getPageName() {
        boolean bl = this.i;
        String string2 = bl ? "/home/ugc_ranking" : "/home/ugc_film_list";
        return string2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        Object object = (n)this.getMViewBinding();
        if (object != null && (object = ((n)object).f) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    public void initListener() {
    }

    public void initViewData() {
        boolean bl = this.i;
        Object object = null;
        int n8 = 0;
        Object object2 = null;
        if (bl) {
            Object object3 = lg.a.a;
            int n9 = 4;
            String string2 = "FilmListFragment";
            String string3 = "initViewData: onlyShowList mode, hide header views";
            a$a.f((a$a)object3, string2, string3, false, n9, null);
            Object object4 = (n)this.getMViewBinding();
            if (object4 != null && (object4 = ((n)object4).g) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (n)this.getMViewBinding()) != null && (object4 = ((n)object4).c) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (n)this.getMViewBinding()) != null && (object4 = ((n)object4).d) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (n)this.getMViewBinding()) != null && (object4 = ((n)object4).b) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (n)this.getMViewBinding()) != null && (object4 = ((n)object4).f) != null) {
                object3 = ((View)object4).getLayoutParams();
                boolean bl2 = object3 instanceof ConstraintLayout$b;
                if (bl2) {
                    object = object3;
                    object = (ConstraintLayout$b)object3;
                }
                if (object != null) {
                    ((ConstraintLayout$b)object).i = 0;
                    ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object);
                }
            }
        } else {
            Object object5;
            Object object6 = (n)this.getMViewBinding();
            if (object6 != null && (object6 = ((n)object6).g) != null) {
                object5 = new a(this);
                ((TitleLayout)object6).setLeftOnclick((View.OnClickListener)object5);
                object5 = oh.h.a;
                Context context = ((View)object6).getContext();
                String string4 = "getContext(...)";
                Intrinsics.g(context, string4);
                int n10 = ((h)object5).d(context);
                ((View)object6).setPadding(0, n10, 0, 0);
                object2 = ((View)object6).getResources();
                n10 = R$color.white_100;
                n8 = ((Resources)object2).getColor(n10);
                ((TitleLayout)object6).setTitleTextColor(n8);
                object2 = this.e;
                ((TitleLayout)object6).setTitleText((String)object2);
                n8 = -1 >>> 1;
                ((TitleLayout)object6).setTitleMaxWidth(n8);
            }
            if ((object2 = (n)this.getMViewBinding()) != null) {
                object2 = ((n)object2).c;
            } else {
                n8 = 0;
                object2 = null;
            }
            object5 = (n)this.getMViewBinding();
            if (object5 != null) {
                object = ((n)object5).b;
            }
            this.m = object6 = new nl.a((ImageView)object2, (View)object);
            this.pageStateFitStatusBar();
        }
        this.B0();
    }

    public void initViewModel() {
        long l8;
        long l9;
        long l10;
        boolean bl = this.i;
        if (bl) {
            a$a.f(lg.a.a, "FilmListFragment", "initViewModel: ranking mode, skip init self viewmodel", false, 4, null);
            return;
        }
        Object object = new v0(this);
        Object object2 = UGCFilmListViewModel.class;
        this.a = object = (UGCFilmListViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object2 = this.d;
            ((UGCFilmListViewModel)object).m((String)object2);
        }
        Object object3 = lg.a.a;
        object = this.d;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("initViewModel: ViewModel initialized with filmListId=");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "FilmListFragment";
        a$a.f((a$a)object3, string3, string2, false, n8, null);
        bl = this.o;
        if (!bl && !(bl = (l10 = (l9 = this.n) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            this.n = l9 = System.currentTimeMillis();
        }
        if ((object = this.a) != null && (object = ((UGCFilmListViewModel)object).j()) != null) {
            object2 = new b(this);
            object3 = new UGCFilmListFragment$c((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        if ((object = this.a) != null && (object = ((UGCFilmListViewModel)object).k()) != null) {
            object2 = new c(this);
            object3 = new UGCFilmListFragment$c((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void loadDefaultData() {
        a$a a$a = lg.a.a;
        boolean bl = this.i;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadDefaultData: start loading default data, isRankingMode=");
        charSequence.append(bl);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "FilmListFragment";
        Object object = a$a;
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        bl = this.i;
        if (bl) {
            a$a.f(a$a, "FilmListFragment", "loadDefaultData: ranking mode, skip self loading", false, 4, null);
            return;
        }
        object = nh.m.a;
        bl = ((m)object).e();
        if (bl) {
            long l8;
            long l9;
            long l10;
            this.showLoadingView();
            bl = this.o;
            if (!bl && !(bl = (l10 = (l9 = this.n) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
                this.n = l9 = System.currentTimeMillis();
            }
            if ((object = this.a) != null) {
                ((UGCFilmListViewModel)object).p();
            }
        } else {
            n8 = 4;
            charSequence = "FilmListFragment";
            string2 = "loadDefaultData: no network available";
            object = a$a;
            a$a.z(a$a, (String)charSequence, string2, false, n8, null);
        }
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        hl.b b9 = this.f;
        if (b9 != null) {
            b9.e();
        }
        this.f = null;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onPause() {
        super.onPause();
        hl.b b9 = this.f;
        if (b9 != null) {
            b9.e();
        }
    }

    public void receiveArguments() {
        String string2;
        boolean bl;
        Object object;
        String string3;
        String string4;
        Object object2 = this.getArguments();
        if (object2 != null) {
            boolean bl2;
            string4 = ((BaseBundle)object2).getString("tabId", "0");
            string3 = "getString(...)";
            Intrinsics.g(string4, string3);
            this.b = string4;
            object = "";
            string4 = ((BaseBundle)object2).getString("filmType", (String)object);
            Intrinsics.g(string4, string3);
            this.d = string4;
            string4 = ((BaseBundle)object2).getString("filmListTitle", (String)object);
            Intrinsics.g(string4, string3);
            this.e = string4;
            bl = false;
            string2 = null;
            this.i = bl2 = ((BaseBundle)object2).getBoolean("onlyShowList", false);
            string4 = ((BaseBundle)object2).getString("videoType", (String)object);
            Intrinsics.g(string4, string3);
            this.k = string4;
            string4 = "fromOptId";
            object2 = ((BaseBundle)object2).getString(string4, (String)object);
            Intrinsics.g(object2, string3);
            this.c = object2;
        }
        object = lg.a.a;
        object2 = this.d;
        string4 = this.e;
        string3 = this.h;
        bl = this.i;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("receiveArguments: filmListId=");
        charSequence.append((String)object2);
        charSequence.append(", title=");
        charSequence.append(string4);
        charSequence.append(", cover=");
        charSequence.append(string3);
        charSequence.append(", onlyShowList=");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "FilmListFragment";
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            string4 = hj.i.a.i();
            string3 = "page_from";
            ((HashMap)object2).put(string3, string4);
        }
    }

    public void retryLoadData() {
        boolean bl;
        a$a a$a = lg.a.a;
        boolean bl2 = this.i;
        Object object = new StringBuilder();
        object.append("retryLoadData: retry loading data, isRankingMode=");
        object.append(bl2);
        Object object2 = object.toString();
        int n8 = 4;
        object = "FilmListFragment";
        Object object3 = a$a;
        a$a.f(a$a, (String)object, object2, false, n8, null);
        bl2 = this.i;
        if (bl2) {
            a$a.f(a$a, "FilmListFragment", "retryLoadData: ranking mode, skip self retry", false, 4, null);
            return;
        }
        object3 = this.g;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (bl2 = object3.isEmpty()) == (bl = true)) {
            this.reload();
        } else {
            object3 = this.g;
            if (object3 != null && (object = ((BaseQuickAdapter)object3).h0().i()) == (object2 = LoadMoreStatus.Fail)) {
                object3 = ((BaseQuickAdapter)object3).h0();
                ((r6.f)object3).w();
            }
        }
    }

    public final void startLoading() {
        Object object = (n)this.getMViewBinding();
        if (object != null && (object = ((n)object).f) != null) {
            boolean bl = true;
            ((SwipeRefreshLayout)object).setRefreshing(bl);
        }
    }

    public n w0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

