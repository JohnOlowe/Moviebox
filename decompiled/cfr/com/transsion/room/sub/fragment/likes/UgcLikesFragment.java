/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.likes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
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
import bq.l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.adapter.likes.a;
import com.transsion.room.sub.adapter.likes.c;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean;
import com.transsion.room.sub.bean.likes.PagerInfoLikes;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment$a;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment$b;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment$c;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import hj.i;
import hq.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import p6.d;
import r6.f;
import sj.b;

public final class UgcLikesFragment
extends PageStatusFragment
implements a {
    public static final UgcLikesFragment$a m;
    private UgcLikesViewModel a;
    private String b;
    private String c;
    private Boolean d;
    private b e;
    private c f;
    private boolean g;
    private Boolean h;
    private long i;
    private String j;
    private Boolean k;
    private String l;

    static {
        UgcLikesFragment$a ugcLikesFragment$a;
        m = ugcLikesFragment$a = new UgcLikesFragment$a(null);
    }

    public UgcLikesFragment() {
        Boolean bl;
        String string2;
        this.b = string2 = "";
        this.c = string2;
        this.d = bl = Boolean.FALSE;
        this.h = bl;
        this.i = -1;
        this.j = "0";
        this.k = bl;
        this.l = string2;
    }

    private static final void A0(UgcLikesFragment object) {
        if ((object = (l)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((l)object).b) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    private final void B0(List object) {
        boolean bl;
        int n8;
        a$a a$a = lg.a.a;
        int n9 = 4;
        Object object2 = "Likes updateData";
        Object object3 = null;
        Object object4 = a$a;
        a$a.f(a$a, "UgcLikesListFragment", (String)object2, false, n9, null);
        object4 = this.f;
        int n10 = 0;
        Object object5 = null;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            n8 = object4.size();
        } else {
            n8 = 0;
            object4 = null;
        }
        object2 = this.a;
        if (object2 != null) {
            bl = ((UgcLikesViewModel)object2).h();
            object2 = bl;
        } else {
            bl = false;
            object2 = null;
        }
        object3 = Boolean.TRUE;
        bl = Intrinsics.c(object2, object3);
        object3 = " -> ";
        if (!bl && n8 != 0) {
            Object object6;
            object2 = this.f;
            if (object2 != null) {
                object6 = object;
                object6 = (Collection)object;
                ((BaseQuickAdapter)object2).q((Collection)object6);
            }
            if ((object2 = this.f) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            }
            int n11 = object.size();
            object2 = new StringBuilder();
            object6 = "updateData: load more, add ";
            ((StringBuilder)object2).append((String)object6);
            ((StringBuilder)object2).append(n11);
            object = " items, list size: ";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(n10);
            object2 = ((StringBuilder)object2).toString();
            n9 = 4;
            object5 = "UgcLikesListFragment";
            object3 = null;
            object4 = a$a;
            a$a.f(a$a, (String)object5, (String)object2, false, n9, null);
        } else {
            object5 = this.f;
            if (object5 != null) {
                object2 = object;
                object2 = (Collection)object;
                ((BaseQuickAdapter)object5).n1((Collection)object2);
            }
            int n12 = object.size();
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("updateData: refresh or first load, replace data. size: ");
            ((StringBuilder)object5).append(n8);
            ((StringBuilder)object5).append((String)object3);
            ((StringBuilder)object5).append(n12);
            object2 = ((StringBuilder)object5).toString();
            n9 = 4;
            object5 = "UgcLikesListFragment";
            object3 = null;
            object4 = a$a;
            a$a.f(a$a, (String)object5, (String)object2, false, n9, null);
        }
    }

    public static /* synthetic */ void j0(UgcLikesFragment ugcLikesFragment) {
        UgcLikesFragment.A0(ugcLikesFragment);
    }

    public static /* synthetic */ void k0(UgcLikesFragment ugcLikesFragment) {
        UgcLikesFragment.x0(ugcLikesFragment);
    }

    public static /* synthetic */ void l0(UgcLikesFragment ugcLikesFragment) {
        UgcLikesFragment.t0(ugcLikesFragment);
    }

    public static /* synthetic */ Unit m0(UgcLikesFragment ugcLikesFragment, GetUgcVideoLikesBean getUgcVideoLikesBean2) {
        return UgcLikesFragment.y0(ugcLikesFragment, getUgcVideoLikesBean2);
    }

    public static /* synthetic */ void n0(UgcLikesFragment ugcLikesFragment) {
        UgcLikesFragment.u0(ugcLikesFragment);
    }

    public static /* synthetic */ void o0(UgcLikesFragment ugcLikesFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UgcLikesFragment.v0(ugcLikesFragment, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ c p0(UgcLikesFragment ugcLikesFragment) {
        return ugcLikesFragment.f;
    }

    private final void r0() {
        b b9 = this.e;
        if (b9 == null) {
            UgcLikesFragment$b ugcLikesFragment$b = new UgcLikesFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new b(f9, ugcLikesFragment$b, false, n8, null);
            object = (l)this.getMViewBinding();
            if (object != null && (object = ((l)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.e = b9;
        }
    }

    private final c s0() {
        a$a.f(lg.a.a, "UgcLikesListFragment", "Likes initFeedAdapter", false, 4, null);
        Object object = new ArrayList();
        Object object2 = this.e;
        c c9 = new c((List)object, (b)object2, false);
        object = c9.h0();
        boolean bl = true;
        ((f)object).z(bl);
        c9.h0().y(bl);
        object = c9.h0();
        object2 = new hq.d(this);
        ((f)object).D((p6.f)object2);
        object = new e(this);
        c9.w1((d)object);
        this.f = c9;
        return c9;
    }

    private static final void t0(UgcLikesFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            object2 = ((UgcLikesFragment)object).a;
            if (object2 != null) {
                object = ((UgcLikesFragment)object).b;
                ((UgcLikesViewModel)object2).i((String)object);
            }
        } else {
            Object object3 = lg.a.a;
            int n8 = 4;
            String string2 = "UgcLikesListFragment";
            String string3 = "initFilmListAdapter: no network, load more failed";
            a$a.z((a$a)object3, string2, string3, false, n8, null);
            object2 = (l)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((l)object2).c) != null) {
                object3 = new hq.f((UgcLikesFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
    }

    private static final void u0(UgcLikesFragment object) {
        object = ((UgcLikesFragment)object).f;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void v0(UgcLikesFragment hashMap, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        int n9 = object instanceof UGCVideo;
        if (n9 != 0) {
            object2 = TheRouter.c("/ugc_video/detail");
            object = (UGCVideo)object;
            Object object3 = ((UGCVideo)object).getUgcVideoId();
            object2 = ((Navigator)object2).K("id", (String)object3);
            object3 = ((UGCVideo)object).getBelongToCollection();
            string2 = null;
            if (object3 != null) {
                object3 = ((UGCVideoBelongToCollection)object3).getCollectionId();
            } else {
                n8 = 0;
                object3 = null;
            }
            String string3 = "collection_id";
            object2 = ((Navigator)object2).K(string3, (String)object3);
            object = ((UGCVideo)object).getOps();
            object = ((Navigator)object2).K("ops", (String)object);
            object2 = "page_from";
            object3 = "UgcLike Page";
            object = ((Navigator)object).K((String)object2, (String)object3);
            hashMap = ((Fragment)((Object)hashMap)).getActivity();
            n9 = 2;
            Navigator.x((Navigator)object, (Context)((Object)hashMap), null, n9, null);
            hashMap = new HashMap();
        }
    }

    private final void w0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "UgcLikesListFragment";
        Object object3 = "Likes initLikesFeedRecyclerView";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = (l)this.getMViewBinding();
        int n9 = 1;
        if (object != null && (object = ((l)object).b) != null) {
            ((SwipeRefreshLayout)object).setEnabled(n9 != 0);
            object3 = new hq.b(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object3);
        }
        this.r0();
        object = this.e;
        if (object != null) {
            ((b)object).f();
        }
        int n10 = 2;
        object = new StaggeredGridLayoutManager(n10, n9);
        object2 = (l)this.getMViewBinding();
        if (object2 != null && (object2 = ((l)object2).c) != null) {
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        this.f = object = this.s0();
        if (object != null) {
            ((c)object).Q1(this);
        }
        if ((object = (l)this.getMViewBinding()) != null && (object = ((l)object).c) != null) {
            object2 = this.f;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void x0(UgcLikesFragment object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "UgcLikesListFragment";
        String string3 = "initRecyclerView: user pull to refresh";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = ((UgcLikesFragment)object).a;
        if (object != null) {
            ((UgcLikesViewModel)object).k();
        }
    }

    private static final Unit y0(UgcLikesFragment object, GetUgcVideoLikesBean object2) {
        Object object3;
        boolean bl;
        a$a a$a = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("ugcVideoLikeBean:: ");
        ((StringBuilder)object4).append(object2);
        CharSequence charSequence = ((StringBuilder)object4).toString();
        int n8 = 4;
        CharSequence charSequence2 = "UgcLikesListFragment";
        object4 = a$a;
        a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
        object4 = ((UgcLikesFragment)object).a;
        if (object4 != null) {
            bl = ((UgcLikesViewModel)object4).h();
            object3 = object4 = Boolean.valueOf(bl);
        } else {
            object3 = null;
        }
        Boolean bl2 = Boolean.FALSE;
        bl = Intrinsics.c(object3, bl2);
        boolean bl3 = true;
        if (bl && (object4 = ((UgcLikesFragment)object).f) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && !(bl = object4.isEmpty()) && object2 == null) {
            n8 = 4;
            charSequence2 = "UgcLikesListFragment";
            charSequence = "ugcVideoLikeBean is null,has no more data ";
            object4 = a$a;
            a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
            object = ((UgcLikesFragment)object).f;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((f)object, false, bl3 ? 1 : 0, null);
            }
            return Unit.a;
        }
        if (object2 != null && (object4 = ((GetUgcVideoLikesBean)object2).getPager()) != null) {
            bl = ((PagerInfoLikes)object4).getHasMore();
            object4 = bl;
        } else {
            bl = false;
            object4 = null;
        }
        ((UgcLikesFragment)object).h = object4;
        if (object2 != null && (object4 = ((GetUgcVideoLikesBean)object2).getPager()) != null) {
            object4 = ((PagerInfoLikes)object4).getNextPage();
        } else {
            bl = false;
            object4 = null;
        }
        ((UgcLikesFragment)object).b = object4;
        object4 = ((UgcLikesFragment)object).h;
        charSequence2 = new StringBuilder();
        ((StringBuilder)charSequence2).append("hasMoreFeedLikes ");
        ((StringBuilder)charSequence2).append(object4);
        charSequence = ((StringBuilder)charSequence2).toString();
        n8 = 4;
        charSequence2 = "UgcLikesListFragment";
        object4 = a$a;
        a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
        object4 = ((UgcLikesFragment)object).f;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (bl = ((f)object4).r()) == bl3 && (object4 = ((UgcLikesFragment)object).f) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((f)object4).s();
        }
        if (object2 != null) {
            object4 = ((GetUgcVideoLikesBean)object2).getItems();
        } else {
            bl = false;
            object4 = null;
        }
        if (object4 != null) {
            object4 = ((GetUgcVideoLikesBean)object2).getItems();
            if (object4 != null) {
                bl = object4.size();
                object3 = object4 = Integer.valueOf(bl ? 1 : 0);
            } else {
                object3 = null;
            }
            object4 = ((UgcLikesFragment)object).f;
            boolean bl4 = ((GetUgcVideoLikesBean)object2).getPager().getHasMore();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("ugcVideoLikeBean: received ");
            ((StringBuilder)charSequence).append(object3);
            ((StringBuilder)charSequence).append(" items, currentListSize=");
            ((StringBuilder)charSequence).append(object4);
            ((StringBuilder)charSequence).append("?.data?.size}, hasMore=");
            ((StringBuilder)charSequence).append(bl4);
            charSequence = ((StringBuilder)charSequence).toString();
            n8 = 4;
            charSequence2 = "UgcLikesListFragment";
            object4 = a$a;
            a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
            object4 = ((UgcLikesFragment)object).d;
            Boolean bl5 = Boolean.TRUE;
            bl = Intrinsics.c(object4, bl5);
            if (!bl) {
                n8 = 4;
                charSequence2 = "UgcLikesListFragment";
                charSequence = "ugcVideoLikeBean: no more data, load more end";
                object4 = a$a;
                a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
                object4 = ((UgcLikesFragment)object).f;
                if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    r6.f.u((f)object4, false, bl3 ? 1 : 0, null);
                }
            }
            if ((object4 = ((UgcLikesFragment)object).f) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null && (bl = (boolean)object4.isEmpty()) == bl3 && object3 != null && !(bl = ((Integer)object3).intValue())) {
                n8 = 4;
                charSequence2 = "UgcLikesListFragment";
                charSequence = "ugcVideoLikeBean: empty data";
                object4 = a$a;
                a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
                object2 = ((UgcLikesFragment)object).f;
                if (object2 != null) {
                    object4 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object4);
                }
            } else {
                object4 = ((UgcLikesFragment)object).k;
                bl = Intrinsics.c(object4, bl5);
                if (bl) {
                    long l8 = ((UgcLikesFragment)object).i;
                    long l9 = 0L;
                    long l10 = l8 - l9;
                    bl = (l10 == 0L ? 0 : (l10 < 0L ? -1 : 1)) != 0;
                    if (bl > false) {
                        l8 = System.currentTimeMillis();
                        l9 = ((UgcLikesFragment)object).i;
                        object4 = String.valueOf(l8 -= l9);
                    } else {
                        object4 = "0";
                    }
                    ((UgcLikesFragment)object).j = object4;
                    ((UgcLikesFragment)object).k = bl2;
                    object4 = ((PageStatusFragment)object).getLogViewConfig();
                    if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
                        charSequence2 = "load_duration";
                        charSequence = ((UgcLikesFragment)object).j;
                        object4 = (String)((HashMap)object4).put(charSequence2, charSequence);
                    }
                }
                object2 = ((GetUgcVideoLikesBean)object2).getItems();
                Intrinsics.e(object2);
                super.B0((List)object2);
                object2 = ((PageStatusFragment)object).getLogViewConfig();
                if (object2 != null) {
                    ((hj.b)object2).k(bl3);
                }
            }
        } else {
            object2 = Boolean.TRUE;
            boolean bl6 = Intrinsics.c(object3, object2);
            if (bl6 || (object2 = ((UgcLikesFragment)object).f) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (bl6 = object2.isEmpty()) == bl3) {
                n8 = 4;
                charSequence2 = "UgcLikesListFragment";
                charSequence = "ugcVideoLikeBean: empty data";
                object4 = a$a;
                a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n8, null);
                object2 = ((UgcLikesFragment)object).f;
                if (object2 != null) {
                    object4 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object2).Y0((View)object4);
                }
                if ((object2 = ((UgcLikesFragment)object).f) != null) {
                    ((BaseQuickAdapter)object2).n1(null);
                }
            }
        }
        if ((object = (l)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((l)object).b) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        return Unit.a;
    }

    private final void z0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "UgcLikesListFragment";
        String string2 = "Likes loadLikesFeedsData";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        boolean bl = this.g;
        if (bl) {
            return;
        }
        this.g = bl = true;
        object = this.a;
        if (object != null) {
            object2 = String.valueOf(this.c);
            string2 = "1";
            ((UgcLikesViewModel)object).g(string2, (String)object2);
        }
        if ((object = (l)this.getMViewBinding()) != null && (object = ((l)object).b()) != null) {
            object2 = new hq.a(this);
            long l8 = 2000L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
    }

    public void a(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, "item");
        a$a.f(lg.a.a, "UgcLikesListFragment", " Likes lazyLoadData", false, 4, null);
        pv.b.b(uGCVideo, null, 1, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        this.w0();
        Object object = this.l;
        int n8 = object.length();
        if (n8 == 0) {
            this.l = object = hj.i.a.i();
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "page_from";
            String string3 = this.l;
            object = ((HashMap)object).put(string2, string3);
        }
    }

    public void initViewModel() {
        Object object = this.a;
        if (object != null && (object = ((UgcLikesViewModel)object).f()) != null) {
            hq.c c9 = new hq.c(this);
            UgcLikesFragment$c ugcLikesFragment$c = new UgcLikesFragment$c(c9);
            ((LiveData)object).j(this, ugcLikesFragment$c);
        }
    }

    public void loadDefaultData() {
        long l8;
        Boolean bl;
        this.k = bl = Boolean.TRUE;
        this.i = l8 = System.currentTimeMillis();
        this.z0();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/ugc/likes", false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public l q0(LayoutInflater object) {
        Object object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "UgcLikesListFragment";
        String string3 = "Likes getViewBinding";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = this.getActivity();
        if (object != null) {
            object2 = new v0((y0)object);
            this.a = object = (UgcLikesViewModel)((v0)object2).a(UgcLikesViewModel.class);
        }
        object = bq.l.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
        this.z0();
    }
}

