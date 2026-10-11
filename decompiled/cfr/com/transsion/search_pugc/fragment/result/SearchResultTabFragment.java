/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import ar.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.bean.UGCPager;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment$a;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment$b;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment$c;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.fragment.result.adapter.b;
import com.transsion.search_pugc.fragment.result.adapter.c;
import com.transsion.search_pugc.fragment.result.f;
import com.transsion.search_pugc.fragment.result.h;
import com.transsion.search_pugc.fragment.result.i;
import com.transsion.search_pugc.fragment.result.j;
import com.transsion.search_pugc.fragment.result.k;
import com.transsion.search_pugc.fragment.result.l;
import com.transsion.search_pugc.fragment.result.m;
import com.transsion.search_pugc.fragment.result.n;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;

public final class SearchResultTabFragment
extends BaseSearchMainFragment {
    public static final SearchResultTabFragment$a n;
    private b a;
    private final Lazy b;
    private String c;
    private SearchTab d;
    private List e;
    private sj.b f;
    private SecondTab g;
    private UGCSearchResultData h;
    private ResourcesRequestView i;
    private Integer j;
    private boolean k;
    private final a l;
    private final Lazy m;

    static {
        SearchResultTabFragment$a searchResultTabFragment$a;
        n = searchResultTabFragment$a = new SearchResultTabFragment$a(null);
    }

    public SearchResultTabFragment() {
        Object object = new l(this);
        this.b = object = LazyKt.b((Function0)object);
        this.e = object = CollectionsKt.l();
        this.l = object = new a(null, 1, null);
        object = new m(this);
        this.m = object = LazyKt.b((Function0)object);
    }

    private static final g A0(SearchResultTabFragment object) {
        g$b g$b = com.transsion.search_pugc.g.h;
        object = ((Fragment)object).getContext();
        return g$b.a((Context)object);
    }

    private static final SearchResultViewModel B0(SearchResultTabFragment searchResultTabFragment) {
        v0 v02 = new v0(searchResultTabFragment);
        return (SearchResultViewModel)v02.a(SearchResultViewModel.class);
    }

    public static /* synthetic */ Unit a0(SearchResultTabFragment searchResultTabFragment, PostEntity postEntity) {
        return SearchResultTabFragment.r0(searchResultTabFragment, postEntity);
    }

    public static /* synthetic */ void b0(SearchResultTabFragment searchResultTabFragment, c c9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment.s0(searchResultTabFragment, c9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ g c0(SearchResultTabFragment searchResultTabFragment) {
        return SearchResultTabFragment.A0(searchResultTabFragment);
    }

    public static /* synthetic */ void d0(SearchResultTabFragment searchResultTabFragment, View view) {
        SearchResultTabFragment.y0(searchResultTabFragment, view);
    }

    public static /* synthetic */ Unit e0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData uGCSearchResultData) {
        return SearchResultTabFragment.w0(searchResultTabFragment, uGCSearchResultData);
    }

    public static /* synthetic */ Unit f0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData uGCSearchResultData) {
        return SearchResultTabFragment.v0(searchResultTabFragment, uGCSearchResultData);
    }

    public static /* synthetic */ void g0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment.u0(searchResultTabFragment, baseQuickAdapter, view, n8);
    }

    private final g getSearchReporter() {
        return (g)this.m.getValue();
    }

    public static /* synthetic */ SearchResultViewModel h0(SearchResultTabFragment searchResultTabFragment) {
        return SearchResultTabFragment.B0(searchResultTabFragment);
    }

    public static /* synthetic */ void i0(SearchResultTabFragment searchResultTabFragment) {
        SearchResultTabFragment.t0(searchResultTabFragment);
    }

    public static final /* synthetic */ String j0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.c;
    }

    public static final /* synthetic */ b k0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.a;
    }

    public static final /* synthetic */ g l0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.getSearchReporter();
    }

    public static final /* synthetic */ a m0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.l;
    }

    public static final /* synthetic */ SearchTab n0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.d;
    }

    private final SearchResultViewModel p0() {
        return (SearchResultViewModel)this.b.getValue();
    }

    private final void q0() {
        sj.b b9;
        SearchResultTabFragment$b searchResultTabFragment$b = new SearchResultTabFragment$b(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object = b9;
        b9 = new sj.b(f9, searchResultTabFragment$b, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object = (rq.h)this.getMViewBinding();
        if (object != null && (object = ((rq.h)object).b) != null) {
            ((RecyclerView)object).addOnScrollListener(b9);
        }
        this.f = b9;
    }

    private static final Unit r0(SearchResultTabFragment object, PostEntity object2) {
        Object object3 = lg.a.a;
        Object object4 = object2 != null ? ((PostEntity)object2).getCount() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Post request succeed ");
        stringBuilder.append(object2);
        stringBuilder.append(", ");
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object3, (String)object4, false, n8, null);
        if (object2 != null && (object3 = ((SearchResultTabFragment)object).j) == null) {
            object3 = ((PostEntity)object2).getCount();
            if (object3 == null) {
                object3 = 0;
            }
            ((SearchResultTabFragment)object).j = object3;
            object = ((SearchResultTabFragment)object).i;
            if (object != null) {
                int n9;
                if ((object2 = ((PostEntity)object2).getCount()) != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                ((ResourcesRequestView)object).setCount(n9, false);
            }
        }
        return Unit.a;
    }

    private static final void s0(SearchResultTabFragment object, c object2, BaseQuickAdapter object3, View object4, int n8) {
        Object object5 = "<unused var>";
        Intrinsics.h(object3, (String)object5);
        Intrinsics.h(object4, (String)object5);
        object3 = ((SearchResultTabFragment)object).h;
        object4 = null;
        object3 = object3 != null && (object3 = ((UGCSearchResultData)object3).getSecondTabs()) != null ? (SecondTab)object3.get(n8) : null;
        Object object6 = ((SearchResultTabFragment)object).g;
        n8 = Intrinsics.c(object6, object3) ? 1 : 0;
        object5 = "";
        int n9 = 1;
        if (n8 == 0) {
            ((SearchResultTabFragment)object).g = object3;
            ((SearchResultTabFragment)object).l.b((SecondTab)object3);
            ((c)object2).E1((SecondTab)object3);
            ((SearchResultTabFragment)object).startLoading();
            ((SearchResultTabFragment)object).p0().q(n9);
            object2 = ((SearchResultTabFragment)object).p0();
            object6 = ((SearchResultTabFragment)object).c;
            Object object7 = object6 == null ? object5 : object6;
            object6 = ((SearchResultTabFragment)object).d;
            Object object8 = object6 != null ? (object6 = ((SearchTab)object6).getTabId()) : null;
            object6 = ((SearchResultTabFragment)object).getSearchReporter();
            String string2 = ((g)object6).f();
            Object var11_13 = null;
            object5 = object2;
            Object object9 = object3;
            ((SearchResultViewModel)object2).m((String)object7, (String)object8, string2, false, (SecondTab)object3);
        } else {
            ((SearchResultTabFragment)object).g = null;
            object6 = ((SearchResultTabFragment)object).l;
            ((a)object6).b(null);
            ((c)object2).E1(null);
            ((SearchResultTabFragment)object).startLoading();
            ((SearchResultTabFragment)object).p0().q(n9);
            SearchResultViewModel searchResultViewModel = ((SearchResultTabFragment)object).p0();
            object2 = ((SearchResultTabFragment)object).c;
            Object object10 = object2 == null ? object5 : object2;
            object2 = ((SearchResultTabFragment)object).d;
            Object object11 = object2 != null ? (object2 = ((SearchTab)object2).getTabId()) : null;
            object2 = ((SearchResultTabFragment)object).getSearchReporter();
            String string3 = ((g)object2).f();
            searchResultViewModel.m((String)object10, (String)object11, string3, false, null);
        }
        object2 = ((SearchResultTabFragment)object).f;
        if (object2 != null) {
            ((sj.b)object2).g();
        }
        object2 = ((SearchResultTabFragment)object).getSearchReporter();
        object6 = ((SearchResultTabFragment)object).c;
        object5 = ((SearchResultTabFragment)object).d;
        object = ((SearchResultTabFragment)object).h;
        if (object != null) {
            object4 = ((UGCSearchResultData)object).getOps();
        }
        ((g)object2).z((String)object6, (SearchTab)object5, (SecondTab)object3, (String)object4);
    }

    private static final void t0(SearchResultTabFragment searchResultTabFragment) {
        Object object;
        SearchResultViewModel searchResultViewModel = searchResultTabFragment.p0();
        String string2 = searchResultTabFragment.c;
        if (string2 == null) {
            string2 = "";
        }
        object = (object = searchResultTabFragment.d) != null ? ((SearchTab)object).getTabId() : null;
        String string3 = searchResultTabFragment.getSearchReporter().f();
        SecondTab secondTab = searchResultTabFragment.g;
        searchResultViewModel.m(string2, (String)object, string3, true, secondTab);
    }

    private static final void u0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = searchResultTabFragment.a;
        if (object != null && (object = (SearchResultItem)((BaseQuickAdapter)object).getItem(n8)) != null) {
            searchResultTabFragment.z0((SearchResultItem)object, n8);
        }
    }

    private static final Unit v0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData object) {
        int n8;
        Object object2;
        View view = null;
        if (object != null) {
            object2 = ((UGCSearchResultData)object).getTabId();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object3 = searchResultTabFragment.d;
        object3 = object3 != null ? ((SearchTab)object3).getTabId() : null;
        n8 = Intrinsics.c(object2, object3);
        if (n8 != 0) {
            Intrinsics.e(object);
            object2 = ((UGCSearchResultData)object).getItems();
            n8 = object2.isEmpty();
            if (n8 != 0) {
                object = searchResultTabFragment.a;
                if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                    object.clear();
                }
                if ((object = searchResultTabFragment.a) != null) {
                    ((RecyclerView$Adapter)object).notifyDataSetChanged();
                }
                if ((object = searchResultTabFragment.a) != null) {
                    view = searchResultTabFragment.x0();
                    ((BaseQuickAdapter)object).Y0(view);
                }
            } else {
                boolean bl;
                object2 = searchResultTabFragment.a;
                if (object2 != null) {
                    object3 = ((UGCSearchResultData)object).getItems();
                    ((BaseQuickAdapter)object2).n1((Collection)object3);
                }
                if ((object = ((UGCSearchResultData)object).getPager()) != null && !(bl = ((UGCPager)object).getHasMore())) {
                    object = searchResultTabFragment.a;
                    n8 = 1;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        object3 = null;
                        r6.f.u((r6.f)object, false, n8, null);
                    }
                    searchResultTabFragment.k = n8;
                } else {
                    object = searchResultTabFragment.a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((r6.f)object).s();
                    }
                }
            }
            searchResultTabFragment.hideLoading();
        }
        return Unit.a;
    }

    private static final Unit w0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData object) {
        int n8;
        boolean bl;
        Object object2;
        if (object != null) {
            object2 = ((UGCSearchResultData)object).getTabId();
        } else {
            bl = false;
            object2 = null;
        }
        Object object3 = searchResultTabFragment.d;
        if (object3 != null) {
            object3 = ((SearchTab)object3).getTabId();
        } else {
            n8 = 0;
            object3 = null;
        }
        bl = Intrinsics.c(object2, object3);
        if (bl) {
            Intrinsics.e(object);
            object2 = ((UGCSearchResultData)object).getItems();
            bl = object2.isEmpty();
            n8 = 1;
            if (bl) {
                object = searchResultTabFragment.a;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    r6.f.u((r6.f)object, false, n8, null);
                }
            } else {
                boolean bl2;
                object2 = searchResultTabFragment.a;
                if (object2 != null) {
                    Collection collection = ((UGCSearchResultData)object).getItems();
                    ((BaseQuickAdapter)object2).q(collection);
                }
                if ((object = ((UGCSearchResultData)object).getPager()) != null && !(bl2 = ((UGCPager)object).getHasMore())) {
                    object = searchResultTabFragment.a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        r6.f.u((r6.f)object, false, n8, null);
                    }
                } else {
                    object = searchResultTabFragment.a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((r6.f)object).s();
                    }
                }
            }
        }
        searchResultTabFragment.hideLoading();
        return Unit.a;
    }

    private final View x0() {
        int n8;
        Object object = this.getLayoutInflater();
        int n9 = R$layout.view_search_no_network;
        Object object2 = (rq.h)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((rq.h)object2).b;
        } else {
            n8 = 0;
            object2 = null;
        }
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)object2, false);
        n9 = R$id.tv_empty_tips;
        Object object3 = (TextView)((View)object).findViewById(n9);
        n8 = R$id.iv_tips;
        object2 = (ImageView)((View)object).findViewById(n8);
        int n10 = R$id.tv_retry;
        AppCompatTextView appCompatTextView = (AppCompatTextView)((View)object).findViewById(n10);
        int n11 = R$string.base_net_err;
        ((TextView)object3).setText(n11);
        n9 = R$mipmap.ic_no_network;
        ((ImageView)object2).setImageResource(n9);
        appCompatTextView.setVisibility(0);
        object3 = new n(this);
        appCompatTextView.setOnClickListener((View.OnClickListener)object3);
        Intrinsics.e(object);
        return object;
    }

    private static final void y0(SearchResultTabFragment searchResultTabFragment, View view) {
        searchResultTabFragment.lazyLoadData();
    }

    private final void z0(SearchResultItem object, int n8) {
        Object object2 = ((SearchResultItem)object).getTopicType();
        if (object2 != null) {
            int n9 = ((String)object2).hashCode();
            int n10 = 1;
            String string2 = null;
            switch (n9) {
                default: {
                    break;
                }
                case 2033770325: {
                    Object object3 = "VERTICAL_RANK";
                    boolean bl = ((String)object2).equals(object3);
                    if (!bl) break;
                    object2 = ((SearchResultItem)object).getVerticalRank();
                    if (object2 != null) {
                        object3 = this.h;
                        if (object3 != null) {
                            string2 = ((UGCSearchResultData)object3).getOps();
                        }
                        com.transsion.search_pugc.constant.a.f((UGCVerticalRank)object2, string2);
                    }
                    if ((object2 = this.a) == null) break;
                    ((b)object2).d((SearchResultItem)object, n8);
                    break;
                }
                case 932115657: {
                    object = "HASH_TAG";
                    ((String)object2).equals(object);
                    break;
                }
                case 511113132: {
                    String string3 = "UGC_COLLECTION";
                    boolean bl = ((String)object2).equals(string3);
                    if (!bl) break;
                    object2 = ((SearchResultItem)object).getCollection();
                    if (object2 != null && (object2 = ((UGCCollection)object2).getVideos()) != null && (object2 = (UGCVideo)CollectionsKt.k0((List)object2)) != null) {
                        com.transsion.search_pugc.constant.a.h((UGCVideo)object2, false, n10, null);
                    }
                    if ((object2 = this.a) == null) break;
                    ((b)object2).d((SearchResultItem)object, n8);
                    break;
                }
                case -1989652851: {
                    String string4 = "UGC_VIDEO";
                    boolean bl = ((String)object2).equals(string4);
                    if (!bl) break;
                    object2 = ((SearchResultItem)object).getVideo();
                    if (object2 != null) {
                        com.transsion.search_pugc.constant.a.h((UGCVideo)object2, false, n10, null);
                    }
                    if ((object2 = this.a) == null) break;
                    ((b)object2).d((SearchResultItem)object, n8);
                }
            }
        }
    }

    public void hideLoading() {
        int n8;
        Object object = (rq.h)this.getMViewBinding();
        if (object != null && (object = ((rq.h)object).d) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
    }

    public void initView(View object, Bundle object2) {
        SearchTab searchTab;
        boolean bl;
        Object object3;
        boolean bl2;
        Object object4;
        Intrinsics.h(object, "view");
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object4 = "keyword";
            object = ((BaseBundle)object).getString((String)object4);
        } else {
            bl2 = false;
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            object4 = "form_ugc_video_id";
            object = ((BaseBundle)object).getString((String)object4);
        } else {
            bl2 = false;
            object = null;
        }
        object4 = this.getArguments();
        if (object4 != null) {
            object3 = "tabItem";
            object4 = (SearchTab)((Bundle)object4).getParcelable((String)object3);
        } else {
            bl = false;
            object4 = null;
        }
        this.d = object4;
        object4 = this.getArguments();
        if (object4 != null) {
            object3 = "searchData";
            object4 = (UGCSearchResultData)((Bundle)object4).getParcelable((String)object3);
        } else {
            bl = false;
            object4 = null;
        }
        this.h = object4;
        if (object4 == null) {
            object4 = this.getParentFragment();
            boolean bl3 = object4 instanceof SearchResultFragment;
            if (bl3) {
                object4 = (SearchResultFragment)object4;
            } else {
                bl = false;
                object4 = null;
            }
            if (object4 != null) {
                object3 = this.d;
                if (object3 != null) {
                    object3 = ((SearchTab)object3).getTabId();
                } else {
                    bl3 = false;
                    object3 = null;
                }
                object4 = ((SearchResultFragment)object4).m0((String)object3);
            } else {
                bl = false;
                object4 = null;
            }
            this.h = object4;
        }
        if ((object4 = this.h) == null || (object4 = ((UGCSearchResultData)object4).getItems()) == null) {
            object4 = CollectionsKt.l();
        }
        this.e = object4;
        object4 = this.p0();
        ((SearchResultViewModel)object4).p((String)object);
        object = this.h;
        if (object != null) {
            object = ((UGCSearchResultData)object).getSecondTabs();
        } else {
            bl2 = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl2 = object.isEmpty()) && (object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).c) != null) {
            object3 = ((View)object).getContext();
            searchTab = null;
            object4 = new LinearLayoutManager((Context)object3, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
            object3 = this.g;
            object4 = new c((SecondTab)object3);
            object3 = this.h;
            object3 = object3 != null && (object3 = ((UGCSearchResultData)object3).getSecondTabs()) != null ? (Collection)object3 : new ArrayList();
            ((BaseQuickAdapter)object4).n1((Collection)object3);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
            object = new f(this, (c)object4);
            ((BaseQuickAdapter)object4).w1((d)object);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            object3 = ((View)object).getContext();
            object4 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
            object4 = this.h;
            if (object4 != null) {
                object4 = ((UGCSearchResultData)object4).getSecondTabs();
            } else {
                bl = false;
                object4 = null;
            }
            object4 = (Collection)object4;
            if (object4 == null || (bl = object4.isEmpty())) {
                int n8 = 1;
                searchTab = null;
                float f9 = 1.0f;
                float f10 = 6.0f;
                object3 = object4;
                object4 = new ig.f(0.0f, f9, f10, n8, null);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
            }
            object3 = this.c;
            searchTab = this.d;
            a a9 = this.l;
            this.a = object4 = new b(null, (String)object3, searchTab, a9);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
            object = this.e;
            bl2 = object.isEmpty();
            if (!bl2 && (object = this.a) != null) {
                object2 = this.e;
                ((BaseQuickAdapter)object).n1((Collection)object2);
            }
            if ((object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                object2 = new com.transsion.search_pugc.fragment.result.g(this);
                ((r6.f)object).D((p6.f)object2);
            }
        }
        if ((object = this.a) != null) {
            object2 = new h(this);
            ((BaseQuickAdapter)object).w1((d)object2);
        }
        object = this.p0().l();
        object2 = this.getViewLifecycleOwner();
        object4 = new i(this);
        object3 = new SearchResultTabFragment$c((Function1)object4);
        ((LiveData)object).j((u)object2, (c0)object3);
        object = this.p0().k();
        object2 = this.getViewLifecycleOwner();
        object4 = new j(this);
        object3 = new SearchResultTabFragment$c((Function1)object4);
        ((LiveData)object).j((u)object2, (c0)object3);
        object = this.p0().h();
        object2 = new k(this);
        object4 = new SearchResultTabFragment$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object4);
        this.q0();
    }

    public void lazyLoadData() {
        int n8 = this.e.size();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("lazyLoadData size: ");
        ((StringBuilder)object).append(n8);
        Object object2 = this.h;
        object = new StringBuilder();
        Object object3 = "lazyLoadData searchResultData: ";
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(object2);
        object2 = (rq.h)this.getMViewBinding();
        boolean bl = false;
        object = null;
        if (object2 != null && (object2 = ((rq.h)object2).c) != null) {
            int n9;
            object3 = this.h;
            if (object3 != null) {
                object3 = ((UGCSearchResultData)object3).getSecondTabs();
            } else {
                n9 = 0;
                object3 = null;
            }
            object3 = (Collection)object3;
            if (object3 != null && (n9 = (int)(object3.isEmpty() ? 1 : 0)) == 0) {
                n9 = 0;
                object3 = null;
            } else {
                n9 = 8;
            }
            ((View)object2).setVisibility(n9);
        }
        if ((n8 = (int)((object2 = (Collection)this.e).isEmpty() ? 1 : 0)) == 0) {
            object2 = this.a;
            if (object2 != null) {
                object = this.e;
                ((BaseQuickAdapter)object2).n1((Collection)object);
            }
            if ((object2 = this.h) != null && (object2 = ((UGCSearchResultData)object2).getPager()) != null && (n8 = (int)(((UGCPager)object2).getHasMore() ? 1 : 0)) == 0) {
                object2 = this.a;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    boolean bl2 = true;
                    ((r6.f)object2).t(bl2);
                }
            } else {
                object2 = this.a;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).s();
                }
                object2 = this.p0();
                int n10 = 2;
                ((SearchResultViewModel)object2).q(n10);
            }
        } else {
            this.startLoading();
            object3 = this.p0();
            object2 = this.c;
            if (object2 == null) {
                object2 = "";
            }
            Object object4 = object2;
            object2 = this.d;
            if (object2 != null) {
                object = ((SearchTab)object2).getTabId();
            }
            object2 = this.getSearchReporter();
            String string2 = ((g)object2).f();
            SecondTab secondTab = this.g;
            int n11 = 8;
            SearchResultViewModel.n((SearchResultViewModel)object3, (String)object4, (String)object, string2, false, secondTab, n11, null);
        }
    }

    public rq.h o0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void onHiddenChanged(boolean bl) {
        sj.b b9;
        super.onHiddenChanged(bl);
        if (bl && (b9 = this.f) != null) {
            b9.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b b9 = this.f;
        if (b9 != null) {
            b9.f();
        }
    }

    public void onResume() {
        Object object;
        super.onResume();
        boolean bl = this.k;
        if (bl && (object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            int n8 = 1;
            r6.f.u((r6.f)object, false, n8, null);
        }
    }

    public void startLoading() {
        Object object = (rq.h)this.getMViewBinding();
        if (object != null && (object = ((rq.h)object).d) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            int n8 = 4;
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).c) != null) {
            ((View)object).setEnabled(false);
        }
    }
}

