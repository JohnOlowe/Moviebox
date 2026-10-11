/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.favorite;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.postdetail.bean.favorite.FeedFavorData;
import com.transsion.postdetail.bean.favorite.Pager;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment$a;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment$b;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment$c;
import com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import cp.a;
import cp.c;
import cp.e;
import cp.g;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import p6.d;
import r6.f;
import sj.b;
import so.k;

public final class UgcFavoriteFragment
extends PageStatusFragment
implements com.transsion.postdetail.ui.adapter.favorite.a {
    public static final UgcFavoriteFragment$a n;
    private UgcFavoriteViewModel a;
    private String b = "1";
    private String c;
    private boolean d;
    private Boolean e;
    private com.transsion.postdetail.ui.adapter.favorite.b f;
    private b g;
    private long h;
    private String i;
    private Boolean j;
    private long k;
    private final String l;
    private String m;

    static {
        UgcFavoriteFragment$a ugcFavoriteFragment$a;
        n = ugcFavoriteFragment$a = new UgcFavoriteFragment$a(null);
    }

    public UgcFavoriteFragment() {
        Boolean bl;
        String string2;
        this.c = string2 = "";
        this.e = bl = Boolean.FALSE;
        this.i = "0";
        this.j = bl;
        this.k = -1;
        this.l = "/ugc/favorite";
        this.m = string2;
    }

    private static final void A0(UgcFavoriteFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((ComponentActivity)e9).onBackPressed();
        }
    }

    private static final Unit B0(UgcFavoriteFragment object, FeedFavorData object2) {
        int n8;
        int n9;
        boolean n92;
        Object object3 = ((UgcFavoriteFragment)object).f;
        int n10 = 1;
        Object object4 = null;
        Object object5 = null;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && !(n92 = object3.isEmpty()) && object2 == null) {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string2 = "UgcFavoriteListFragment";
            String string3 = "feedFavoriteData is null,has no more data ";
            a$a.f(a$a, string2, string3, false, n11, null);
            object = ((UgcFavoriteFragment)object).f;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((f)object, false, n10, null);
            }
            return Unit.a;
        }
        if (object2 != null && (object3 = ((FeedFavorData)object2).getPager()) != null) {
            boolean bl = ((Pager)object3).getHasMore();
            object3 = bl;
        } else {
            boolean bl = false;
            object3 = null;
        }
        ((UgcFavoriteFragment)object).e = object3;
        if (object2 != null && (object3 = ((FeedFavorData)object2).getPager()) != null) {
            object3 = ((Pager)object3).getNextPage();
        } else {
            boolean bl = false;
            object3 = null;
        }
        ((UgcFavoriteFragment)object).b = object3;
        object3 = ((UgcFavoriteFragment)object).f;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n9 = ((f)object3).r()) == n10 && (object3 = ((UgcFavoriteFragment)object).f) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((f)object3).s();
        }
        object3 = lg.a.a;
        Object object6 = ((UgcFavoriteFragment)object).e;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("favorite hasMore:");
        charSequence.append(object6);
        CharSequence charSequence2 = charSequence.toString();
        int n12 = 4;
        object6 = object3;
        a$a.f((a$a)object3, "UgcFavoriteListFragment", (String)charSequence2, false, n12, null);
        object6 = ((UgcFavoriteFragment)object).b;
        charSequence = new StringBuilder();
        charSequence.append("favorite pageNext:");
        charSequence.append((String)object6);
        charSequence2 = charSequence.toString();
        charSequence = "UgcFavoriteListFragment";
        object6 = object3;
        a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n12, null);
        if (object2 != null) {
            object6 = ((FeedFavorData)object2).getItems();
        } else {
            n8 = 0;
            object6 = null;
        }
        if (object6 != null) {
            Object object7;
            object6 = ((FeedFavorData)object2).getItems();
            if (object6 != null) {
                n8 = object6.size();
                object7 = object6 = Integer.valueOf(n8);
            } else {
                object7 = null;
            }
            object6 = ((UgcFavoriteFragment)object).f;
            boolean bl = ((FeedFavorData)object2).getPager().getHasMore();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append("ugcFavoriteBean: received ");
            ((StringBuilder)charSequence2).append(object7);
            ((StringBuilder)charSequence2).append(" items, currentListSize=");
            ((StringBuilder)charSequence2).append(object6);
            ((StringBuilder)charSequence2).append("?.data?.size}, hasMore=");
            ((StringBuilder)charSequence2).append(bl);
            charSequence2 = ((StringBuilder)charSequence2).toString();
            n12 = 4;
            charSequence = "UgcFavoriteListFragment";
            object6 = object3;
            a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n12, null);
            object6 = ((UgcFavoriteFragment)object).e;
            Boolean bl2 = Boolean.TRUE;
            n8 = Intrinsics.c(object6, bl2) ? 1 : 0;
            if (n8 == 0 || (object6 = ((UgcFavoriteFragment)object).e) == null) {
                n12 = 4;
                charSequence = "UgcFavoriteListFragment";
                charSequence2 = "ugcVideoFavoriteBean: no more data, load more end";
                object6 = object3;
                a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n12, null);
                object6 = ((UgcFavoriteFragment)object).f;
                if (object6 != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                    r6.f.u((f)object6, false, n10, null);
                }
                if ((object6 = ((UgcFavoriteFragment)object).f) != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                    ((f)object6).z(false);
                }
                if ((object6 = ((UgcFavoriteFragment)object).f) != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                    ((f)object6).y(false);
                }
            }
            if ((object6 = ((UgcFavoriteFragment)object).f) != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null && (n8 = (int)(object6.isEmpty() ? 1 : 0)) == n10 && object7 != null && (n8 = ((Integer)object7).intValue()) == 0) {
                n12 = 4;
                charSequence = "UgcFavoriteListFragment";
                charSequence2 = "ugcFavoriteLikeBean: empty data";
                object6 = object3;
                a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n12, null);
                object2 = ((UgcFavoriteFragment)object).f;
                if (object2 != null) {
                    object = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object);
                }
            } else {
                boolean bl3;
                boolean bl4;
                int n13;
                object3 = ((UgcFavoriteFragment)object).a;
                if (object3 != null) {
                    boolean bl5 = ((UgcFavoriteViewModel)object3).g();
                    object5 = bl5;
                }
                if (object7 != null && (n13 = ((Integer)object7).intValue()) == 0 && (bl4 = Intrinsics.c(object5, bl2)) && (object3 = ((UgcFavoriteFragment)object).f) != null) {
                    object4 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object3).Y0((View)object4);
                }
                if (bl3 = Intrinsics.c(object3 = ((UgcFavoriteFragment)object).j, bl2)) {
                    long l8 = ((UgcFavoriteFragment)object).k;
                    long l9 = 0L;
                    long l10 = l8 - l9;
                    long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                    if (l11 > 0) {
                        l8 = System.currentTimeMillis();
                        l9 = ((UgcFavoriteFragment)object).k;
                        object3 = String.valueOf(l8 -= l9);
                    } else {
                        object3 = "0";
                    }
                    ((UgcFavoriteFragment)object).i = object3;
                    ((UgcFavoriteFragment)object).j = object3 = Boolean.FALSE;
                    object3 = ((PageStatusFragment)object).getLogViewConfig();
                    if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
                        object4 = "load_duration";
                        object5 = ((UgcFavoriteFragment)object).i;
                        object3 = (String)((HashMap)object3).put(object4, object5);
                    }
                }
                object2 = ((FeedFavorData)object2).getItems();
                Intrinsics.e(object2);
                super.E0((List)object2);
                object = ((PageStatusFragment)object).getLogViewConfig();
                if (object != null) {
                    ((hj.b)object).k(n10 != 0);
                }
            }
        }
        return Unit.a;
    }

    private final void C0() {
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object = "UgcFavoriteListFragment";
        String string2 = "favorite loadFavoriteFeedsData";
        Object object2 = a$a;
        a$a.f(a$a, (String)object, string2, false, n8, null);
        boolean bl = this.d;
        if (bl) {
            return;
        }
        this.d = bl = true;
        n8 = 4;
        object = "UgcFavoriteListFragment";
        string2 = "favorite loadFavoriteFeedsData 11";
        a$a.f(a$a, (String)object, string2, false, n8, null);
        object2 = this.a;
        if (object2 != null) {
            object = String.valueOf(this.b);
            string2 = String.valueOf(this.c);
            ((UgcFavoriteViewModel)object2).f((String)object, string2);
        }
        if ((object2 = (k)this.getMViewBinding()) != null && (object2 = ((k)object2).b()) != null) {
            object = new c(this);
            long l8 = 2000L;
            ((View)object2).postDelayed((Runnable)object, l8);
        }
    }

    private static final void D0(UgcFavoriteFragment object) {
        if ((object = (k)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((k)object).e) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void E0(List object) {
        int n8;
        a$a a$a = lg.a.a;
        int n9 = 4;
        String string2 = "favorite updateData";
        Object object2 = null;
        Object object3 = a$a;
        a$a.f(a$a, "UgcFavoriteListFragment", string2, false, n9, null);
        object3 = this.f;
        int n10 = 0;
        Object object4 = null;
        int n11 = object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null ? (n8 = object3.size()) : 0;
        object3 = this.a;
        if (object3 != null) {
            n8 = ((UgcFavoriteViewModel)object3).g() ? 1 : 0;
            object3 = n8 != 0;
        } else {
            n8 = 0;
            object3 = null;
        }
        Object object5 = object3;
        Boolean bl = Boolean.TRUE;
        n8 = Intrinsics.c(object3, bl);
        string2 = " -> ";
        if (n8 == 0 && n11 != 0) {
            object3 = this.f;
            if (object3 != null) {
                object2 = object;
                object2 = (Collection)object;
                ((BaseQuickAdapter)object3).q((Collection)object2);
            }
            if ((object3 = this.f) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                n10 = object3.size();
            }
            n8 = object.size();
            object2 = new StringBuilder();
            String string3 = "updateData: load more, add ";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(" items, list size: ");
            ((StringBuilder)object2).append(n11);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(n10);
            string2 = ((StringBuilder)object2).toString();
            n9 = 4;
            object4 = "UgcFavoriteListFragment";
            object2 = null;
            object3 = a$a;
            a$a.f(a$a, (String)object4, string2, false, n9, null);
        } else {
            object3 = this.f;
            if (object3 != null) {
                object4 = object;
                object4 = (Collection)object;
                ((BaseQuickAdapter)object3).n1((Collection)object4);
            }
            n8 = object.size();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("updateData: refresh or first load, replace data. size: ");
            ((StringBuilder)object4).append(n11);
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(n8);
            string2 = ((StringBuilder)object4).toString();
            n9 = 4;
            object4 = "UgcFavoriteListFragment";
            object2 = null;
            object3 = a$a;
            a$a.f(a$a, (String)object4, string2, false, n9, null);
        }
        n8 = Intrinsics.c(object5, bl) ? 1 : 0;
        if (n8 != 0 || n11 == 0) {
            object3 = object;
            object3 = (Collection)object;
            n8 = object3.isEmpty() ? 1 : 0;
            if (n8 == 0) {
                object = (UGCVideo)CollectionsKt.k0((List)object);
            }
        }
    }

    public static /* synthetic */ Unit j0(UgcFavoriteFragment ugcFavoriteFragment, FeedFavorData feedFavorData) {
        return UgcFavoriteFragment.B0(ugcFavoriteFragment, feedFavorData);
    }

    public static /* synthetic */ void k0(UgcFavoriteFragment ugcFavoriteFragment) {
        UgcFavoriteFragment.v0(ugcFavoriteFragment);
    }

    public static /* synthetic */ void l0(UgcFavoriteFragment ugcFavoriteFragment) {
        UgcFavoriteFragment.x0(ugcFavoriteFragment);
    }

    public static /* synthetic */ void m0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UgcFavoriteFragment.z0(baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void n0(UgcFavoriteFragment ugcFavoriteFragment, View view) {
        UgcFavoriteFragment.A0(ugcFavoriteFragment, view);
    }

    public static /* synthetic */ void o0(UgcFavoriteFragment ugcFavoriteFragment) {
        UgcFavoriteFragment.D0(ugcFavoriteFragment);
    }

    public static /* synthetic */ void p0(UgcFavoriteFragment ugcFavoriteFragment) {
        UgcFavoriteFragment.y0(ugcFavoriteFragment);
    }

    public static final /* synthetic */ String q0(UgcFavoriteFragment ugcFavoriteFragment) {
        return ugcFavoriteFragment.l;
    }

    public static final /* synthetic */ com.transsion.postdetail.ui.adapter.favorite.b r0(UgcFavoriteFragment ugcFavoriteFragment) {
        return ugcFavoriteFragment.f;
    }

    private final void t0() {
        b b9 = this.g;
        if (b9 == null) {
            UgcFavoriteFragment$b ugcFavoriteFragment$b = new UgcFavoriteFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new b(f9, ugcFavoriteFragment$b, false, n8, null);
            object = (k)this.getMViewBinding();
            if (object != null && (object = ((k)object).g) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.g = b9;
        }
    }

    private final void u0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "UgcFavoriteListFragment";
        Object object3 = "favorite initFavoriteFeedRecyclerView";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = (k)this.getMViewBinding();
        int n9 = 1;
        if (object != null && (object = ((k)object).e) != null) {
            ((SwipeRefreshLayout)object).setEnabled(n9 != 0);
            object3 = new cp.d(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object3);
        }
        this.t0();
        object = this.g;
        if (object != null) {
            ((b)object).f();
        }
        int n10 = 2;
        object = new StaggeredGridLayoutManager(n10, n9);
        object2 = (k)this.getMViewBinding();
        if (object2 != null && (object2 = ((k)object2).g) != null) {
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        this.f = object = this.w0();
        if (object != null) {
            ((com.transsion.postdetail.ui.adapter.favorite.b)object).Q1(this);
        }
        if ((object = (k)this.getMViewBinding()) != null && (object = ((k)object).g) != null) {
            object2 = this.f;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void v0(UgcFavoriteFragment object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "UgcFavoriteListFragment";
        String string3 = "initRecyclerView: user pull to refresh";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object2 = ((UgcFavoriteFragment)object).a;
        if (object2 != null) {
            ((UgcFavoriteViewModel)object2).i();
        }
        if ((object = (k)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((k)object).e) != null) {
            object2 = null;
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    private final com.transsion.postdetail.ui.adapter.favorite.b w0() {
        a$a.f(lg.a.a, "UgcFavoriteListFragment", "favorite initFeedAdapter", false, 4, null);
        Object object = new ArrayList();
        Object object2 = this.g;
        com.transsion.postdetail.ui.adapter.favorite.b b9 = new com.transsion.postdetail.ui.adapter.favorite.b((List)object, (b)object2, false);
        object = b9.h0();
        int n8 = 1;
        ((f)object).z(n8 != 0);
        b9.h0().y(n8 != 0);
        b9.h0().E(n8);
        object = b9.h0();
        object2 = new e(this);
        ((f)object).D((p6.f)object2);
        object = new cp.f();
        b9.w1((d)object);
        this.f = b9;
        Intrinsics.e(b9);
        return b9;
    }

    private static final void x0(UgcFavoriteFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "UgcFavoriteListFragment";
            String string3 = "initUgcFavoriteListAdapter: trigger load more";
            a$a.f(a$a, string2, string3, false, n8, null);
            object2 = ((UgcFavoriteFragment)object).a;
            if (object2 != null) {
                object = ((UgcFavoriteFragment)object).b;
                ((UgcFavoriteViewModel)object2).h((String)object);
            }
        } else {
            Object object3 = lg.a.a;
            int n9 = 4;
            String string4 = "UgcFavoriteListFragment";
            String string5 = "initUgcFavoriteListAdapter: no network, load more failed";
            a$a.z((a$a)object3, string4, string5, false, n9, null);
            object2 = (k)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((k)object2).g) != null) {
                object3 = new g((UgcFavoriteFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
    }

    private static final void y0(UgcFavoriteFragment object) {
        object = ((UgcFavoriteFragment)object).f;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void z0(BaseQuickAdapter hashMap, View view, int n8) {
        Intrinsics.h(hashMap, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        hashMap = ((BaseQuickAdapter)((Object)hashMap)).getItem(n8);
        boolean bl = hashMap instanceof UGCVideo;
        if (bl) {
            hashMap = new HashMap();
        }
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, "item");
        a$a.f(lg.a.a, "UgcFavoriteListFragment", "favorite onClickVideoDetailItem", false, 4, null);
        pv.b.b(uGCVideo, null, 1, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        int n8;
        Object object;
        long l8;
        this.h = l8 = SystemClock.elapsedRealtime();
        this.u0();
        Object object2 = (k)this.getMViewBinding();
        if (object2 != null && (object2 = ((k)object2).c) != null) {
            object = new cp.b(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((n8 = (object2 = this.m).length()) == 0) {
            this.m = object2 = hj.i.a.i();
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object = "page_from";
            String string2 = this.m;
            object2 = ((HashMap)object2).put(object, string2);
        }
    }

    public void initViewModel() {
        Object object = this.a;
        if (object != null && (object = ((UgcFavoriteViewModel)object).e()) != null) {
            a a9 = new a(this);
            UgcFavoriteFragment$c ugcFavoriteFragment$c = new UgcFavoriteFragment$c(a9);
            ((LiveData)object).j(this, ugcFavoriteFragment$c);
        }
    }

    public void loadDefaultData() {
        long l8;
        Boolean bl;
        this.j = bl = Boolean.TRUE;
        this.k = l8 = System.currentTimeMillis();
        this.C0();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.l;
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void retryLoadData() {
        this.C0();
    }

    public k s0(LayoutInflater object) {
        Object object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        object = this.getActivity();
        if (object != null) {
            object2 = new v0((y0)object);
            this.a = object = (UgcFavoriteViewModel)((v0)object2).a(UgcFavoriteViewModel.class);
        }
        a$a.f(lg.a.a, "UgcFavoriteListFragment", "favorite getViewBinding", false, 4, null);
        object = so.k.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

