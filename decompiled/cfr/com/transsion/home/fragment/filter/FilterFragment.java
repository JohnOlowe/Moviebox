/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.Channel;
import com.transsion.home.bean.FilterItems;
import com.transsion.home.bean.FilterVal;
import com.transsion.home.bean.Item;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.MovieBean;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.filter.FilterFragment$a;
import com.transsion.home.fragment.filter.FilterFragment$b;
import com.transsion.home.fragment.filter.FilterFragment$c;
import com.transsion.home.fragment.filter.FilterFragment$d;
import com.transsion.home.fragment.filter.FilterFragment$e;
import com.transsion.home.fragment.filter.FilterFragment$f;
import com.transsion.home.fragment.filter.FilterFragment$initFilter$1;
import com.transsion.home.fragment.filter.a;
import com.transsion.home.fragment.filter.b;
import com.transsion.home.fragment.filter.c;
import com.transsion.home.fragment.filter.d;
import com.transsion.home.fragment.filter.e;
import com.transsion.home.fragment.filter.f;
import com.transsion.home.fragment.filter.g;
import com.transsion.home.fragment.filter.h;
import com.transsion.home.fragment.filter.i;
import com.transsion.home.fragment.filter.j;
import com.transsion.home.fragment.filter.k;
import com.transsion.home.fragment.filter.l;
import com.transsion.home.fragment.filter.m;
import com.transsion.home.fragment.filter.n;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.view.filter.expand.FilterExpandView;
import com.transsion.home.view.filter.expand.TabExpandView;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.MovieViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import gl.e0;
import gl.f0;
import gl.o;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import org.json.JSONObject;
import uh.b$a;

public final class FilterFragment
extends BaseHomeSubFragment {
    public static final int A;
    public static final FilterFragment$a z;
    private com.transsion.home.adapter.a g;
    private MovieViewModel h;
    private View i;
    private e0 j;
    private TabExpandView k;
    private FilterExpandView l;
    private int m;
    private volatile String n;
    private FilterItems o;
    private String p;
    private int q;
    private boolean r;
    private HashMap s;
    private long t;
    private hl.b u;
    private HashMap v;
    private View w;
    private View x;
    private View y;

    static {
        FilterFragment$a filterFragment$a;
        z = filterFragment$a = new FilterFragment$a(null);
        A = 8;
    }

    public FilterFragment() {
        long l8;
        HashMap hashMap;
        int n8;
        this.m = n8 = 1;
        this.q = 12;
        this.r = n8;
        this.s = hashMap = new HashMap();
        this.t = l8 = SystemClock.elapsedRealtime();
    }

    public static /* synthetic */ void A0(FilterFragment filterFragment, com.transsion.home.adapter.a a9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        FilterFragment.j1(filterFragment, a9, baseQuickAdapter, view, n8);
    }

    private static final Unit A1(NoNetworkBigView noNetworkBigView, FilterFragment filterFragment) {
        jg.c.g(noNetworkBigView);
        filterFragment.loadData();
        com.tn.lib.view.r.b(filterFragment.X0());
        return Unit.a;
    }

    public static /* synthetic */ void B0(FilterFragment filterFragment, View view) {
        FilterFragment.o1(filterFragment, view);
    }

    private static final Unit B1(FilterFragment filterFragment) {
        com.tn.lib.view.r.c(filterFragment.X0());
        return Unit.a;
    }

    public static /* synthetic */ void C0(FilterFragment filterFragment) {
        FilterFragment.n1(filterFragment);
    }

    private final void C1(String string2) {
        Object object = this.y;
        if (object == null) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("headerBinding");
                object = null;
            }
            this.y = object = ((e0)object).g.inflate();
        }
        if ((object = this.y) != null) {
            int n8;
            jg.c.k((View)object);
            int n9 = R$id.tv_no_result;
            Object object2 = (TextView)((View)object).findViewById(n9);
            if (object2 != null) {
                ((TextView)object2).setText(string2);
            }
            if ((string2 = ((View)object).findViewById(n8 = R$id.tv_reset)) != null) {
                object2 = new m(this, (View)object);
                ((View)((Object)string2)).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    public static /* synthetic */ void D0(FilterFragment filterFragment) {
        FilterFragment.G1(filterFragment);
    }

    private static final void D1(FilterFragment filterFragment, View view, View object) {
        object = filterFragment.p;
        filterFragment.Q0((String)object);
        filterFragment.n = null;
        jg.c.g(view);
        filterFragment.r = true;
        filterFragment.loadData();
    }

    public static /* synthetic */ Unit E0(FilterFragment filterFragment, BaseDto baseDto) {
        return FilterFragment.q1(filterFragment, baseDto);
    }

    private final void E1() {
        boolean bl = this.r;
        if (!bl) {
            return;
        }
        Object object = this.p;
        if ((object = this.S0((String)object)) != null) {
            boolean bl2;
            FilterExpandView filterExpandView = this.l;
            String string2 = "filterView";
            Object object2 = null;
            if (filterExpandView == null) {
                Intrinsics.z(string2);
                bl2 = false;
                filterExpandView = null;
            }
            bl2 = filterExpandView.getHasInit();
            int n8 = 2;
            if (!bl2) {
                filterExpandView = this.l;
                if (filterExpandView == null) {
                    Intrinsics.z(string2);
                    bl2 = false;
                    filterExpandView = null;
                }
                FilterExpandView.updateList$default(filterExpandView, (List)object, null, n8, null);
            } else {
                filterExpandView = this.l;
                if (filterExpandView == null) {
                    Intrinsics.z(string2);
                    bl2 = false;
                    filterExpandView = null;
                }
                FilterExpandView.updateList$default(filterExpandView, (List)object, null, n8, null);
            }
            object = this.l;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            object = this.h;
            ((FilterExpandView)object2).setMovieModel((MovieViewModel)object);
            bl = false;
            object = null;
            this.r = false;
        }
    }

    public static final /* synthetic */ void F0(FilterFragment filterFragment, String string2, HashMap hashMap, boolean bl) {
        filterFragment.R0(string2, hashMap, bl);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void F1(MovieBean object, boolean n8) {
        Object object2;
        int n9;
        block11: {
            Object object3;
            block15: {
                int n10;
                Object object4;
                Object object5;
                block14: {
                    block13: {
                        block12: {
                            if (object == null) return;
                            Serializable serializable = ((MovieBean)object).getPager();
                            int n11 = serializable != null && (serializable = ((Pager)serializable).getPerPage()) != null ? (Integer)serializable : 10;
                            this.q = n11;
                            n11 = 0;
                            serializable = null;
                            n9 = 1;
                            if (n8 == 0) break block12;
                            object2 = (o)this.getMViewBinding();
                            if (object2 != null && (object2 = ((o)object2).d) != null && (n8 = (int)(((SwipeRefreshLayout)object2).isRefreshing() ? 1 : 0)) == n9 && (object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).d) != null) {
                                ((SwipeRefreshLayout)object2).setRefreshing(false);
                            }
                            if ((object2 = this.g) != null) {
                                Collection collection = ((MovieBean)object).getItems();
                                ((BaseQuickAdapter)object2).n1(collection);
                            }
                            if ((object2 = ((MovieBean)object).getItems()) != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == n9) {
                                n8 = R$string.no_filter_result;
                                object2 = this.getString(n8);
                                this.C1((String)object2);
                                break block11;
                            } else {
                                this.c1();
                            }
                            break block11;
                        }
                        object2 = this.g;
                        if (object2 != null) {
                            object2 = ((BaseQuickAdapter)object2).getData();
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        object3 = new ArrayList();
                        object5 = ((MovieBean)object).getItems();
                        if (object5 == null) {
                            object5 = CollectionsKt.l();
                        }
                        if (object2 == null) break block13;
                        object4 = object2;
                        object4 = (Collection)object2;
                        n10 = object4.isEmpty() ^ n9;
                        if (n10 != n9) break block13;
                        object5 = object5.iterator();
                        break block14;
                    }
                    object5 = (Collection)object5;
                    object3.addAll(object5);
                    break block15;
                }
                while ((n10 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
                    object4 = (MovieItem)object5.next();
                    boolean bl = object2.contains(object4);
                    if (bl) continue;
                    object3.add(object4);
                }
            }
            if ((n8 = (int)(object3.isEmpty() ? 1 : 0)) != 0) {
                object = this.g;
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                r6.f.u((r6.f)object, false, n9, null);
                return;
            }
            object2 = this.g;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).q((Collection)object3);
            }
            if ((object2 = this.g) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = (int)(((r6.f)object2).r() ? 1 : 0)) == n9 && (object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).b()) != null) {
                object3 = new e(this);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
        object = ((MovieBean)object).getPager();
        if (object == null) return;
        object = ((Pager)object).getHasMore();
        object2 = Boolean.FALSE;
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) return;
        object = this.g;
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
        r6.f.u((r6.f)object, false, n9, null);
    }

    public static final /* synthetic */ TabExpandView G0(FilterFragment filterFragment) {
        return filterFragment.k;
    }

    private static final void G1(FilterFragment object) {
        object = ((FilterFragment)object).g;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).s();
        }
    }

    public static final /* synthetic */ com.transsion.home.adapter.a H0(FilterFragment filterFragment) {
        return filterFragment.g;
    }

    private final void H1() {
        int n8;
        Object object;
        boolean bl;
        CharSequence charSequence = new StringBuilder();
        Object object2 = this.s;
        String string2 = this.p;
        object2 = (HashMap)((HashMap)object2).get(string2);
        string2 = " \u2022 ";
        if (object2 != null) {
            object2 = object2.entrySet().iterator();
            while (bl = object2.hasNext()) {
                int n9;
                String string3;
                object = (Map.Entry)object2.next();
                Object v8 = object.getValue();
                n8 = Intrinsics.c(v8, string3 = this.getString(n9 = com.tn.lib.widget.R$string.all)) ? 1 : 0;
                if (n8 != 0) continue;
                object = (String)object.getValue();
                ((StringBuilder)charSequence).append((String)object);
                ((StringBuilder)charSequence).append(string2);
            }
        }
        object2 = null;
        bl = false;
        object = null;
        n8 = 2;
        int n10 = StringsKt.c0(charSequence, string2, false, n8, null);
        if (n10 != 0) {
            n10 = ((StringBuilder)charSequence).length() - n8;
            charSequence = ((StringBuilder)charSequence).substring(0, n10);
        }
        object2 = charSequence;
        object2 = charSequence;
        n10 = object2.length();
        if (n10 == 0) {
            int n11 = com.tn.lib.widget.R$string.all;
            charSequence = this.getString(n11);
        }
        if ((object2 = (o)this.getMViewBinding()) != null && (object2 = ((o)object2).b) != null && (object2 = ((f0)object2).b) != null) {
            ((TextView)object2).setText(charSequence);
            jg.c.k((View)object2);
        }
    }

    public static final /* synthetic */ String I0(FilterFragment filterFragment) {
        return filterFragment.p;
    }

    private final void I1(HashMap hashMap) {
        Object object;
        this.r = false;
        Object object2 = this.l;
        Object object3 = null;
        String string2 = "filterView";
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        if ((object2 = ((FilterExpandView)object2).getMovieModel()) == null) {
            object2 = this.l;
            if (object2 == null) {
                Intrinsics.z(string2);
                object2 = null;
            }
            object = this.h;
            ((FilterExpandView)object2).setMovieModel((MovieViewModel)object);
        }
        object2 = this.p;
        if ((object2 = this.S0((String)object2)) != null) {
            object = this.l;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object;
            }
            ((FilterExpandView)object3).updateList((List)object2, hashMap);
        }
    }

    public static final /* synthetic */ FilterItems J0(FilterFragment filterFragment) {
        return filterFragment.o;
    }

    public static final /* synthetic */ HashMap K0(FilterFragment filterFragment) {
        return filterFragment.v;
    }

    public static final /* synthetic */ View L0(FilterFragment filterFragment) {
        return filterFragment.w;
    }

    public static final /* synthetic */ void M0(FilterFragment filterFragment) {
        filterFragment.loadData();
    }

    public static final /* synthetic */ void N0(FilterFragment filterFragment, tl.a a9) {
        filterFragment.y1(a9);
    }

    public static final /* synthetic */ void O0(FilterFragment filterFragment) {
        filterFragment.H1();
    }

    private final void P0(int n8) {
        Object object = this.o;
        int n9 = object != null && (object = ((FilterItems)object).getTypeList()) != null ? object.size() : -1;
        if (n8 >= 0 && n8 < n9) {
            com.transsion.home.adapter.a a9;
            int n10;
            Object object2;
            object = this.o;
            if (object != null && (object = ((FilterItems)object).getTypeList()) != null && (object2 = (Channel)object.get(n8)) != null) {
                object2 = ((Channel)object2).getChannelId();
            } else {
                n8 = 0;
                object2 = null;
            }
            this.p = object2;
            object2 = (o)this.getMViewBinding();
            if (object2 != null && (object2 = ((o)object2).c) != null) {
                object2 = ((RecyclerView)object2).getLayoutManager();
            } else {
                n8 = 0;
                object2 = null;
            }
            n9 = object2 instanceof OffsetGridLayoutManager;
            if (n9 != 0 && (n9 = ((GridLayoutManager)(object2 = (OffsetGridLayoutManager)object2)).U()) == (n10 = this.Y0())) {
                a$a a$a = lg.a.a;
                n8 = ((GridLayoutManager)object2).U();
                object = new StringBuilder();
                ((StringBuilder)object).append("span count is same ");
                ((StringBuilder)object).append(n8);
                String string2 = ((StringBuilder)object).toString();
                a$a.f(a$a, "MovieFragment", string2, false, 4, null);
                return;
            }
            this.i1();
            object2 = this.i;
            object = "header";
            if (object2 == null) {
                Intrinsics.z((String)object);
                n8 = 0;
                object2 = null;
            }
            if ((object2 = ((View)object2).getParent()) != null && (n10 = object2 instanceof ViewGroup) != 0) {
                object2 = (ViewGroup)object2;
                View view = this.i;
                if (view == null) {
                    Intrinsics.z((String)object);
                    n10 = 0;
                    view = null;
                }
                ((ViewGroup)object2).removeView(view);
            }
            if ((a9 = this.g) != null) {
                Object object3;
                object2 = this.i;
                if (object2 == null) {
                    Intrinsics.z((String)object);
                    object3 = null;
                } else {
                    object3 = object2;
                }
                int n11 = 6;
                Object var7_9 = null;
                BaseQuickAdapter.y(a9, (View)object3, 0, 0, n11, null);
            }
            this.showLoadingView();
        }
    }

    private final void Q0(String object) {
        HashMap hashMap = this.s;
        if ((object = (HashMap)hashMap.get(object)) != null) {
            ((HashMap)object).clear();
        }
    }

    private final void R0(String string2, HashMap hashMap, boolean bl) {
        MovieViewModel movieViewModel = this.h;
        if (movieViewModel != null) {
            int n8;
            int n9 = this.m;
            this.m = n8 = n9 + 1;
            n8 = this.q;
            movieViewModel.k(n9, n8, string2, hashMap, bl);
        }
        this.v = hashMap;
    }

    private final List S0(String string2) {
        Object object = this.o;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Channel channel = (Channel)object.next();
                String string3 = channel.getChannelId();
                boolean bl2 = Intrinsics.c(string3, string2);
                if (!bl2) continue;
                return channel.getItems();
            }
        }
        return null;
    }

    private final List T0() {
        ArrayList<tl.a> arrayList = new ArrayList<tl.a>();
        Object object = this.o;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                tl.a a9;
                Object object2 = (Channel)object.next();
                String string2 = String.valueOf(((Channel)object2).getChannelId());
                String string3 = String.valueOf(((Channel)object2).getChannelName());
                int n8 = ((Channel)object2).getSubjectType();
                String string4 = String.valueOf(n8);
                object2 = ((Channel)object2).getChannelId();
                Object object3 = this.p;
                boolean bl2 = Intrinsics.c(object2, object3);
                int n9 = 16;
                object3 = a9;
                a9 = new tl.a(string2, string3, string4, bl2, null, n9, null);
                arrayList.add(a9);
            }
        }
        return arrayList;
    }

    private final Map U0(tl.a object, String string2) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", string2);
        string2 = ((tl.a)object).a();
        hashMap.put("title", string2);
        object = ((tl.a)object).b();
        hashMap.put("type", object);
        object = String.valueOf(this.e0());
        hashMap.put("tabId", object);
        return hashMap;
    }

    private final LayoutStyle V0(String string2) {
        Object object = this.o;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Channel channel = (Channel)object.next();
                String string3 = channel.getChannelId();
                boolean bl2 = Intrinsics.c(string3, string2);
                if (!bl2) continue;
                return channel.getStyle();
            }
        }
        return null;
    }

    private final int W0() {
        return R$layout.home_empty_view_loading;
    }

    private final String X0() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof HomeFragment;
        if (bl) {
            return ((HomeFragment)fragment).J0();
        }
        return "";
    }

    private final int Y0() {
        int n8;
        Object object = this.p;
        object = this.V0((String)object);
        int n9 = 1;
        if (object == null) {
            object = this.p;
            String string2 = "5";
            int n10 = Intrinsics.c(object, string2);
            n10 = n10 == 0 && (n10 = (int)(Intrinsics.c(object = this.p, string2 = "6") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.p, string2 = "1003") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.p, string2 = "1004") ? 1 : 0)) == 0 ? ((object = this.getActivity()) != null && (n10 = (int)(com.transsion.baseui.util.b.a((Context)object) ? 1 : 0)) == n9 ? 4 : 3) : 2;
            return n10;
        }
        int n11 = ((LayoutStyle)object).getColNum();
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (n8 = com.transsion.baseui.util.b.a(fragmentActivity)) != n9) {
            n9 = 0;
        }
        return n11 + n9;
    }

    private final void b1() {
        View view = this.x;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void c1() {
        View view = this.y;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void d1() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.o;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((FilterItems)object2).getTypeList();
        } else {
            n9 = 0;
            object2 = null;
        }
        object2 = this.e1((List)object2);
        Object object4 = this.o;
        if (object4 != null && (object4 = ((FilterItems)object4).getTypeList()) != null) {
            n8 = object4.size();
        } else {
            n8 = 0;
            object4 = null;
        }
        if (n8 <= 0) {
            return;
        }
        int n10 = 1;
        String string2 = "channelView";
        if (n8 == n10) {
            object4 = this.k;
            if (object4 == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object4 = null;
            }
            jg.c.g((View)object4);
        } else {
            object4 = this.k;
            if (object4 == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object4 = null;
            }
            jg.c.k((View)object4);
            object4 = this.T0();
            object = this.k;
            if (object == null) {
                Intrinsics.z(string2);
                object = null;
            }
            ((TabExpandView)object).updateData((List)object4);
            this.x1((List)object4);
        }
        object4 = this.p;
        this.v1((String)object4, (HashMap)object2);
        object4 = this.s;
        object = this.p;
        object4 = (HashMap)((HashMap)object4).get(object);
        this.I1((HashMap)object4);
        n8 = object2.isEmpty() ? 1 : 0;
        if (n8 == 0) {
            object4 = this.k;
            if (object4 == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object4 = null;
            }
            ((TabExpandView)object4).collapse();
            object4 = this.l;
            if (object4 == null) {
                object4 = "filterView";
                Intrinsics.z((String)object4);
            } else {
                object3 = object4;
            }
            n9 = ((HashMap)object2).size() - n10;
            ((FilterExpandView)object3).expandFilter(n9);
        } else {
            object2 = this.k;
            if (object2 == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object2;
            }
            ((TabExpandView)object3).expand();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final HashMap e1(List hashMap) {
        boolean bl;
        Object object;
        Object object2;
        HashMap hashMap2;
        block8: {
            if (hashMap == null) {
                return new HashMap();
            }
            hashMap2 = new HashMap();
            object2 = this.n;
            if (object2 == null) return hashMap2;
            int n8 = object2.length();
            if (n8 == 0) {
                return hashMap2;
            }
            try {
                object = this.n;
                object2 = new JSONObject((String)object);
                object = ((JSONObject)object2).keys();
                break block8;
            }
            catch (Exception exception) {}
            exception.printStackTrace();
            return hashMap2;
        }
        while (bl = object.hasNext()) {
            Object object3 = object.next();
            object3 = (String)object3;
            String string2 = ((JSONObject)object2).getString((String)object3);
            Object object4 = "channelId";
            boolean bl2 = Intrinsics.c(object3, object4);
            if (bl2) {
                block9: {
                    object3 = hashMap;
                    object3 = (Iterable)((Object)hashMap);
                    object3 = object3.iterator();
                    while (bl2 = object3.hasNext()) {
                        Object object5 = object4 = object3.next();
                        object5 = (Channel)object4;
                        boolean bl3 = Intrinsics.c(object5 = ((Channel)object5).getChannelId(), string2);
                        if (!bl3) continue;
                        break block9;
                    }
                    bl2 = false;
                    object4 = null;
                }
                object4 = (Channel)object4;
                if (object4 == null) {
                    return new HashMap();
                }
                this.p = string2;
                continue;
            }
            hashMap2.put(object3, string2);
        }
        return hashMap2;
    }

    private final void f1() {
        hl.b b9 = this.u;
        if (b9 == null) {
            FilterFragment$b filterFragment$b = new FilterFragment$b(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new hl.b(f9, filterFragment$b, false, n8, null);
            object = (o)this.getMViewBinding();
            if (object != null && (object = ((o)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.u = b9;
        }
    }

    private final void g1() {
        FilterExpandView filterExpandView = this.l;
        if (filterExpandView == null) {
            Intrinsics.z("filterView");
            filterExpandView = null;
        }
        FilterFragment$initFilter$1 filterFragment$initFilter$1 = new FilterFragment$initFilter$1(this);
        filterExpandView.setReportEvent(filterFragment$initFilter$1);
    }

    private final void h1() {
        this.s.clear();
        Iterator iterator = this.o;
        if (iterator != null && (iterator = ((FilterItems)((Object)iterator)).getTypeList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                Object object = (Channel)iterator.next();
                HashMap hashMap = this.s;
                object = ((Channel)object).getChannelId();
                HashMap hashMap2 = new HashMap();
                hashMap.put(object, hashMap2);
            }
        }
    }

    private final void i1() {
        int n8 = this.Y0();
        Object object = this.getContext();
        int n9 = 0;
        hl.b b9 = null;
        int n10 = 1;
        float f9 = Float.MIN_VALUE;
        Object object2 = new OffsetGridLayoutManager((Context)object, n8, n10, false);
        object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).c) != null) {
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        object = new ArrayList();
        b9 = this.u;
        Object object3 = this.p;
        object3 = this.V0((String)object3);
        object2 = new com.transsion.home.adapter.a((List)object, b9, (LayoutStyle)object3, n8);
        ((BaseQuickAdapter)object2).h0().z(n10 != 0);
        ((BaseQuickAdapter)object2).h0().y(n10 != 0);
        Object object4 = ((BaseQuickAdapter)object2).h0();
        object = new k(this);
        ((r6.f)object4).D((p6.f)object);
        object4 = new FilterFragment$c();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object4);
        object4 = new l(this, (com.transsion.home.adapter.a)object2);
        ((BaseQuickAdapter)object2).w1((p6.d)object4);
        this.g = object2;
        object4 = (o)this.getMViewBinding();
        if (object4 != null && (object4 = ((o)object4).c) != null && (n8 = ((RecyclerView)object4).getItemDecorationCount()) < n10 && (object4 = (o)this.getMViewBinding()) != null && (object4 = ((o)object4).c) != null) {
            float f10 = 4.0f;
            n9 = a0.a(f10);
            int n11 = a0.a(f10);
            f9 = 16.0f;
            int n12 = a0.a(f9);
            n10 = a0.a(f9);
            object2 = new ig.b(n9, n11, n12, n10);
            ((RecyclerView)object4).addItemDecoration((RecyclerView$l)object2);
        }
        if ((object4 = (o)this.getMViewBinding()) != null && (object4 = ((o)object4).c) != null) {
            object2 = this.g;
            ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private final void initViewModel() {
        Object object = this.h;
        if (object != null) {
            Object object2 = ((MovieViewModel)object).i();
            Object object3 = new h(this);
            FilterFragment$f filterFragment$f = new FilterFragment$f((Function1)object3);
            ((LiveData)object2).j(this, filterFragment$f);
            object2 = ((MovieViewModel)object).l();
            object3 = new i(this);
            filterFragment$f = new FilterFragment$f((Function1)object3);
            ((LiveData)object2).j(this, filterFragment$f);
            object = ((MovieViewModel)object).n();
            object2 = new j(this);
            object3 = new FilterFragment$f((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static final void j1(FilterFragment filterFragment, com.transsion.home.adapter.a a9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object = filterFragment;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "adapter");
        String string2 = "<unused var>";
        Object object3 = view;
        Intrinsics.h(view, string2);
        object2 = baseQuickAdapter.getItem(n8);
        boolean bl = object2 instanceof MovieItem;
        if (bl) {
            void var13_20;
            String string3;
            object3 = filterFragment.p;
            Object object4 = filterFragment.o;
            object3 = filterFragment.Z0((String)object3, (FilterItems)object4);
            object2 = (MovieItem)object2;
            String string4 = ((MovieItem)object2).getSubjectId();
            String string5 = "ops";
            if (string4 != null) {
                int n9;
                object4 = ((MovieItem)object2).getSubjectType();
                SubjectType subjectType = SubjectType.SHORT_TV;
                int n10 = subjectType.getValue();
                if (object4 != null && (n9 = ((Integer)object4).intValue()) == n10) {
                    Subject subject;
                    DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
                    object4 = a9.getContext();
                    Intrinsics.f(object4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    Object object5 = object4;
                    object5 = (FragmentActivity)object4;
                    object4 = filterFragment.p;
                    FilterItems filterItems = filterFragment.o;
                    object = filterFragment.Z0((String)object4, filterItems);
                    String string6 = ((MovieItem)object2).getOps();
                    object4 = subject;
                    Integer n11 = ((MovieItem)object2).getSubjectType();
                    string3 = ((MovieItem)object2).getTitle();
                    String string7 = ((MovieItem)object2).getDescription();
                    String string8 = ((MovieItem)object2).getGenre();
                    String string9 = ((MovieItem)object2).getOps();
                    int n12 = -1 >>> 5;
                    String string10 = string5;
                    string5 = null;
                    long l8 = 0L;
                    long l9 = 0L;
                    int n13 = -524872;
                    subject = new Subject(string4, n11, string3, null, null, null, string7, null, null, string8, null, null, null, null, null, null, null, null, null, string9, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n13, n12, null);
                    int n14 = 384;
                    string9 = null;
                    String string11 = "";
                    String string12 = "download_subject";
                    DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object5, (String)object, string11, string6, string12, false, subject, null, null, n14, null);
                    string4 = string10;
                } else {
                    String string13 = string5;
                    object = TheRouter.c("/movie/detail");
                    object4 = ((MovieItem)object2).getSubjectType();
                    if (object4 != null) {
                        n9 = (Integer)object4;
                    } else {
                        object4 = SubjectType.MOVIE;
                        n9 = ((SubjectType)((Object)object4)).getValue();
                    }
                    String string14 = "subject_type";
                    object = ((Navigator)object).F(string14, n9).K("id", string4);
                    object4 = ((MovieItem)object2).getOps();
                    string4 = string13;
                    object = ((Navigator)object).K(string13, (String)object4);
                    object4 = a9.getContext();
                    n10 = 2;
                    string3 = null;
                    Navigator.x((Navigator)object, (Context)object4, null, n10, null);
                }
            } else {
                string4 = string5;
            }
            object = new HashMap();
            object4 = ((MovieItem)object2).getSubjectId();
            String string15 = "";
            if (object4 == null) {
                object4 = string15;
            }
            string3 = "subject_id";
            object.put(string3, object4);
            object4 = "sequence";
            string2 = String.valueOf(n8);
            object.put(object4, string2);
            object2 = ((MovieItem)object2).getOps();
            if (object2 != null) {
                Object object6 = object2;
            }
            object.put(string4, var13_20);
            object2 = com.transsion.baselib.helper.a.a;
            ((com.transsion.baselib.helper.a)object2).f((String)object3, (Map)object);
        }
    }

    private static final void k1(FilterFragment filterFragment) {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            filterFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            object = (o)filterFragment.getMViewBinding();
            if (object != null && (object = ((o)object).c) != null) {
                n n9 = new n(filterFragment);
                long l8 = 500L;
                ((View)object).postDelayed(n9, l8);
            }
        }
    }

    private static final void l1(FilterFragment object) {
        object = ((FilterFragment)object).g;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private final void loadData() {
        this.startLoading();
        MovieViewModel movieViewModel = this.h;
        if (movieViewModel != null) {
            int n8 = this.e0();
            Integer n9 = n8;
            String string2 = "v2";
            movieViewModel.h(n9, string2);
        }
    }

    private final void loadMore() {
        String string2 = this.p;
        HashMap hashMap = (HashMap)this.s.get(string2);
        this.R0(string2, hashMap, false);
    }

    private final void m1(View object) {
        Object object2;
        Object object3 = (o)this.getMViewBinding();
        if (object3 != null && (object3 = ((o)object3).d) != null) {
            object2 = null;
            ((SwipeRefreshLayout)object3).setEnabled(false);
        }
        if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).d) != null) {
            object2 = new f(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        if ((object3 = (o)this.getMViewBinding()) != null && (object3 = ((o)object3).c) != null) {
            object2 = new FilterFragment$d(this, (View)object);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object2);
        }
        if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).b) != null && (object = ((f0)object).c) != null) {
            object3 = new g(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
    }

    private static final void n1(FilterFragment filterFragment) {
        filterFragment.c0();
    }

    private static final void o1(FilterFragment object, View view) {
        if ((object = (o)((BaseFragment)object).getMViewBinding()) != null && (object = ((o)object).c) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit p1(FilterFragment object, tl.a object2) {
        Intrinsics.h(object2, "data");
        a$a a$a = lg.a.a;
        Object object3 = ((tl.a)object2).c();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("selected tab ");
        charSequence.append((String)object3);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "MovieFragment";
        boolean bl3 = false;
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        object3 = ((FilterFragment)object).o;
        a$a = null;
        if (object3 != null && (object3 = ((FilterItems)object3).getTypeList()) != null) {
            boolean bl;
            object3 = ((Iterable)object3).iterator();
            boolean bl2 = false;
            charSequence = null;
            while (bl = object3.hasNext()) {
                String string3;
                void var8_10;
                string2 = object3.next();
                void var7_8 = var8_10 + true;
                if (var8_10 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(string2 = ((Channel)((Object)string2)).getChannelId(), string3 = ((tl.a)object2).c())) {
                    super.P0((int)var8_10);
                }
                var8_10 = var7_8;
            }
        }
        super.y1((tl.a)object2);
        object2 = ((FilterFragment)object).u;
        if (object2 != null) {
            ((hl.b)object2).e();
        }
        object2 = ((FilterFragment)object).p;
        object3 = null;
        int n9 = 2;
        FilterFragment.w1((FilterFragment)object, (String)object2, null, n9, null);
        object2 = ((FilterFragment)object).s;
        string2 = ((FilterFragment)object).p;
        object2 = (HashMap)((HashMap)object2).get(string2);
        super.I1((HashMap)object2);
        object2 = (o)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((o)object2).c) != null) {
            ((RecyclerView)object2).scrollToPosition(0);
        }
        if ((object2 = ((FilterFragment)object).k) == null) {
            Intrinsics.z("channelView");
            boolean bl = false;
            object2 = null;
        }
        ((TabExpandView)object2).collapse();
        object2 = ((FilterFragment)object).l;
        if (object2 == null) {
            object2 = "filterView";
            Intrinsics.z((String)object2);
        } else {
            object3 = object2;
        }
        ((FilterExpandView)object3).expandFilter(0);
        int n10 = super.Y0();
        if (n10 > n9) {
            if ((object = ((BaseHomeSubFragment)object).i0()) != null) {
                ((BiddingListManager)object).C(false);
            }
        } else if ((object = ((BaseHomeSubFragment)object).i0()) != null) {
            boolean bl = true;
            ((BiddingListManager)object).C(bl);
        }
        return Unit.a;
    }

    private static final Unit q1(FilterFragment object, BaseDto object2) {
        String string2;
        if (object2 == null) {
            return Unit.a;
        }
        Object object3 = ((BaseDto)object2).getCode();
        boolean bl = Intrinsics.c(object3, string2 = "0");
        if (!bl) {
            object2 = (o)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((o)object2).d) != null) {
                object3 = new b((FilterFragment)object);
                long l8 = 200L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
            return Unit.a;
        }
        ((FilterFragment)object).o = object2 = (FilterItems)((BaseDto)object2).getData();
        ((FilterFragment)object).P0(0);
        ((FilterFragment)object).h1();
        ((FilterFragment)object).d1();
        object2 = ((FilterFragment)object).g;
        if (object2 != null) {
            object3 = ((FilterFragment)object).p;
            object = ((FilterFragment)object).V0((String)object3);
            ((com.transsion.home.adapter.a)object2).F1((LayoutStyle)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(FilterFragment filterFragment, tl.a a9) {
        return FilterFragment.t1(filterFragment, a9);
    }

    private static final void r1(FilterFragment filterFragment) {
        filterFragment.hideLoading();
        filterFragment.z1();
    }

    public static /* synthetic */ void s0(FilterFragment filterFragment, View view, View view2) {
        FilterFragment.D1(filterFragment, view, view2);
    }

    private static final Unit s1(FilterFragment object, RefreshBaseDto object2) {
        String string2;
        boolean bl;
        if (object2 == null) {
            return Unit.a;
        }
        Object object3 = (o)((BaseFragment)object).getMViewBinding();
        boolean n8 = true;
        if (object3 != null && (object3 = ((o)object3).d) != null) {
            ((SwipeRefreshLayout)object3).setEnabled(n8);
        }
        if (!(bl = Intrinsics.c(object3 = ((BaseDto)object2).getCode(), string2 = "0"))) {
            int n9;
            boolean n92 = ((RefreshBaseDto)object2).isRefresh();
            if (n92) {
                boolean bl3;
                object2 = (o)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((o)object2).d) != null && (bl3 = ((SwipeRefreshLayout)object2).isRefreshing()) == n8) {
                    object2 = (o)((BaseFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((o)object2).d) != null) {
                        bl = false;
                        object3 = null;
                        ((SwipeRefreshLayout)object2).setRefreshing(false);
                    }
                    ((BaseHomeSubFragment)object).n0();
                }
            } else {
                boolean bl2;
                object2 = ((FilterFragment)object).g;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (bl2 = ((r6.f)object2).r()) == n8 && (object2 = ((FilterFragment)object).g) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).v();
                }
            }
            if ((object2 = ((FilterFragment)object).g) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = object2.size()) == 0) {
                object2 = nh.m.a;
                boolean bl3 = ((nh.m)object2).e();
                if (!bl3) {
                    super.z1();
                } else {
                    int n10 = R$string.home_no_network_content;
                    object2 = ((Fragment)object).getString(n10);
                    super.C1((String)object2);
                }
                return Unit.a;
            }
            object = nh.m.a;
            boolean bl4 = ((nh.m)object).e();
            if (!bl4) {
                object = uh.b.a;
                int n11 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object).d(n11);
            } else {
                object = uh.b.a;
                int n12 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
                ((b$a)object).d(n12);
            }
            return Unit.a;
        }
        object3 = ((BaseFragment)object).getLogViewConfig();
        if (object3 != null) {
            ((hj.b)object3).k(n8);
        }
        if ((object3 = (MovieBean)((BaseDto)object2).getData()) != null) {
            boolean bl5 = ((RefreshBaseDto)object2).isRefresh();
            super.F1((MovieBean)object3, bl5);
            super.E1();
            object2 = ((FilterFragment)object).w;
            if (object2 != null) {
                jg.c.g((View)object2);
            }
        }
        ((FilterFragment)object).hideLoading();
        return Unit.a;
    }

    private final void showLoadingView() {
        Object object = this.j;
        if (object == null) {
            Intrinsics.z("headerBinding");
            object = null;
        }
        object = ((e0)object).e;
        Intrinsics.g(object, "loadingStub");
        int n8 = this.W0();
        ((ViewStub)object).setLayoutResource(n8);
        View view = this.x;
        if (view == null) {
            this.x = object = ((ViewStub)object).inflate();
        }
        if ((object = this.x) != null) {
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ Unit t0(FilterFragment filterFragment, RefreshBaseDto refreshBaseDto) {
        return FilterFragment.s1(filterFragment, refreshBaseDto);
    }

    private static final Unit t1(FilterFragment object, tl.a a9) {
        if (a9 != null) {
            String string2 = a9.b();
            Object object2 = a9.c();
            ((FilterFragment)object).u1(string2, (String)object2);
            com.transsion.baselib.helper.a a10 = com.transsion.baselib.helper.a.a;
            string2 = ((FilterFragment)object).p;
            object2 = ((FilterFragment)object).o;
            String string3 = ((FilterFragment)object).Z0(string2, (FilterItems)object2);
            String string4 = a9.a();
            int n8 = 60;
            com.transsion.baselib.helper.a.j(a10, string3, string4, null, null, null, null, n8, null);
            object = ((FilterFragment)object).u;
            if (object != null) {
                ((hl.b)object).e();
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void u0(FilterFragment filterFragment) {
        FilterFragment.r1(filterFragment);
    }

    private final void u1(String string2, String string3) {
        boolean bl = true;
        this.m = bl;
        HashMap hashMap = this.s;
        String string4 = this.p;
        if ((hashMap = (HashMap)hashMap.get(string4)) != null) {
            hashMap.put(string2, string3);
        }
        string2 = this.p;
        this.R0(string2, hashMap, bl);
    }

    public static /* synthetic */ Unit v0(NoNetworkBigView noNetworkBigView, FilterFragment filterFragment) {
        return FilterFragment.A1(noNetworkBigView, filterFragment);
    }

    private final void v1(String string2, HashMap hashMap) {
        boolean bl = true;
        this.m = bl;
        Object object = this.o;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl2;
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                boolean bl3;
                Object object2 = (Channel)object.next();
                String string3 = ((Channel)object2).getChannelId();
                boolean bl4 = Intrinsics.c(string3, string2);
                if (!bl4) continue;
                if (hashMap != null && !(bl3 = hashMap.isEmpty())) {
                    object = this.s;
                    object.put(string2, hashMap);
                } else {
                    hashMap = (HashMap)this.s.get(string2);
                    object = ((Channel)object2).getItems();
                    if (object != null) {
                        object = ((Iterable)object).iterator();
                        while (bl2 = object.hasNext()) {
                            object2 = (Item)object.next();
                            if (hashMap != null) {
                                string3 = ((Item)object2).getFilterType();
                                string3 = (String)hashMap.get(string3);
                            } else {
                                bl4 = false;
                                string3 = null;
                            }
                            if (string3 != null || hashMap == null) continue;
                            string3 = ((Item)object2).getFilterType();
                            object2 = ((FilterVal)((Item)object2).getFilterValsV2().get(0)).getName();
                            hashMap.put(string3, object2);
                        }
                    }
                }
                this.R0(string2, hashMap, bl);
                break;
            }
        }
    }

    public static /* synthetic */ void w0(FilterFragment filterFragment) {
        FilterFragment.k1(filterFragment);
    }

    static /* synthetic */ void w1(FilterFragment filterFragment, String string2, HashMap hashMap, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            hashMap = null;
        }
        filterFragment.v1(string2, hashMap);
    }

    public static /* synthetic */ Unit x0(FilterFragment filterFragment, tl.a a9) {
        return FilterFragment.p1(filterFragment, a9);
    }

    private final void x1(List object) {
        boolean bl;
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object2 = (tl.a)object.next();
            com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
            object2 = this.U0((tl.a)object2, "browse_filter");
            String string2 = "home_filter_page";
            a9.a(string2, (Map)object2);
        }
    }

    public static /* synthetic */ void y0(FilterFragment filterFragment) {
        FilterFragment.l1(filterFragment);
    }

    private final void y1(tl.a object) {
        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
        object = this.U0((tl.a)object, "click_filter");
        a9.i("home_filter_page", (Map)object);
    }

    public static /* synthetic */ Unit z0(FilterFragment filterFragment) {
        return FilterFragment.B1(filterFragment);
    }

    private final void z1() {
        Object object = this.w;
        Function0 function0 = null;
        if (object == null) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("headerBinding");
                object = null;
            }
            this.w = object = ((e0)object).f.inflate();
        }
        if ((object = this.w) != null) {
            jg.c.k((View)object);
            int n8 = R$id.state_view;
            object = (NoNetworkBigView)((View)object).findViewById(n8);
            if (object != null) {
                n8 = 0;
                int n9 = 2;
                NoNetworkBigView.showTitle$default((NoNetworkBigView)object, false, null, n9, null);
                function0 = new c((NoNetworkBigView)object, this);
                ((NoNetworkBigView)object).retry(function0);
                function0 = new d(this);
                ((NoNetworkBigView)object).goToSetting(function0);
            }
            object = this.X0();
            com.tn.lib.view.r.a((String)object);
        }
    }

    public final String Z0(String string2, FilterItems iterator) {
        int n8;
        Object object = this.d0();
        if (object != null && (n8 = object.length()) != 0) {
            string2 = this.d0();
            if (string2 == null) {
                string2 = "";
            }
            return string2;
        }
        if (iterator != null && (iterator = ((FilterItems)((Object)iterator)).getTypeList()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = (Channel)iterator.next();
                String string3 = ((Channel)object).getChannelId();
                boolean bl = Intrinsics.c(string2, string3);
                if (!bl) continue;
                string2 = ((Channel)object).getChannelName();
                if (string2 == null) {
                    string2 = this.X0();
                }
                return string2;
            }
        }
        return this.X0();
    }

    public o a1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void c0() {
        super.c0();
        boolean bl = true;
        this.m = bl;
        String string2 = this.p;
        HashMap hashMap = (HashMap)this.s.get(string2);
        this.R0(string2, hashMap, bl);
        hl.b b9 = this.u;
        if (b9 != null) {
            b9.e();
        }
    }

    public RecyclerView f0() {
        Object object = (o)this.getMViewBinding();
        object = object != null ? ((o)object).c : null;
        return object;
    }

    public String g0() {
        int n8;
        int n9 = this.Y0();
        String string2 = n9 != (n8 = 2) ? (n9 != (n8 = 3) ? "HomeFragmentListLinearTemplateAd" : "HomeFragmentListGrid3TemplateAd") : "HomeFragmentListGrid2TemplateAd";
        return string2;
    }

    public void hideLoading() {
        this.b1();
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initView((View)object, (Bundle)object2);
        object = new v0(this);
        this.h = object = (MovieViewModel)((v0)object).a(MovieViewModel.class);
        object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.header_filter;
        Object object3 = null;
        object = ((LayoutInflater)object).inflate(n8, null);
        this.j = object2 = e0.a((View)object);
        Object object4 = "headerBinding";
        if (object2 == null) {
            Intrinsics.z((String)object4);
            n8 = 0;
            object2 = null;
        }
        this.k = object2 = ((e0)object2).b;
        object2 = this.j;
        if (object2 == null) {
            Intrinsics.z((String)object4);
            n8 = 0;
            object2 = null;
        }
        this.l = object2 = ((e0)object2).c;
        this.g1();
        this.f1();
        this.i1();
        Intrinsics.e(object);
        this.m1((View)object);
        object4 = this.g;
        if (object4 != null) {
            int n9 = 6;
            BaseQuickAdapter.y((BaseQuickAdapter)object4, (View)object, 0, 0, n9, null);
        }
        this.initViewModel();
        object2 = new FilterFragment$e(this);
        this.setNetListener((nh.n)object2);
        object2 = this.k;
        if (object2 == null) {
            object2 = "channelView";
            Intrinsics.z((String)object2);
        } else {
            object3 = object2;
        }
        object2 = new a(this);
        ((TabExpandView)object3).setOnItemClickListener((Function1)object2);
        this.i = object;
        object = this.requireContext();
        n8 = R$color.module_01;
        int n10 = androidx.core.content.b.getColor((Context)object, n8);
        object2 = (o)this.getMViewBinding();
        if (object2 != null && (object2 = ((o)object2).b) != null && (object2 = ((f0)object2).c) != null) {
            ((View)object2).setBackgroundColor(n10);
        }
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        FilterFragment filterFragment = this;
        int n9 = n8;
        Object object = biddingNativeManager;
        Object object2 = "wrapperNativeManager";
        Intrinsics.h(biddingNativeManager, (String)object2);
        if (biddingNativeManager != null) {
            int n10;
            int n11 = -1 >>> 5;
            object2 = new MovieItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n11, null);
            ((MovieItem)object2).setNonAdDelegate(biddingNativeManager);
            object = this.g;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            if (n9 >= 0 && n9 <= n10) {
                object = filterFragment.g;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object2);
                }
            } else {
                com.transsion.home.adapter.a a9 = filterFragment.g;
                if (a9 != null) {
                    a9.p(object2);
                }
            }
        }
    }

    public void lazyLoadData() {
        this.loadData();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.X0();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "filter_json";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.n = object;
    }

    public void onDestroyView() {
        int n8;
        this.m = n8 = 1;
        Object object = this.h;
        if (object != null && (object = ((MovieViewModel)object).j()) != null) {
            ((b0)object).q(null);
        }
        if ((object = this.h) != null && (object = ((MovieViewModel)object).m()) != null) {
            ((b0)object).q(null);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        int n8 = this.e0();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "tabId=";
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        int n9 = 1;
        com.transsion.baseui.activity.k.h(null, this, bl, string3, n9, null);
        n8 = this.isResumed() ? 1 : 0;
        if (n8 != 0) {
            if (bl) {
                long l8;
                this.logPause();
                this.t = l8 = SystemClock.elapsedRealtime();
            } else {
                this.logResume();
            }
        }
    }

    public void onPause() {
        super.onPause();
        Object object = com.transsion.baselib.helper.a.a;
        CharSequence charSequence = this.p;
        Object object2 = this.o;
        charSequence = this.Z0((String)charSequence, (FilterItems)object2);
        object2 = hj.i.a.i();
        long l8 = SystemClock.elapsedRealtime();
        long l9 = this.t;
        String string2 = String.valueOf(l8 -= l9);
        ((com.transsion.baselib.helper.a)object).k((String)charSequence, (String)object2, string2);
        object = this.u;
        if (object != null) {
            ((hl.b)object).e();
        }
        int n8 = this.e0();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("tabId=");
        ((StringBuilder)charSequence).append(n8);
        object = ((StringBuilder)charSequence).toString();
        com.transsion.baseui.activity.k.l(null, this, (String)object, 1, null);
    }

    public void onResume() {
        int n8;
        long l8;
        super.onResume();
        this.t = l8 = SystemClock.elapsedRealtime();
        Object object = this.w;
        int n9 = 1;
        if (object != null && (n8 = jg.c.i((View)object)) == n9 && (n8 = (int)(((nh.m)(object = nh.m.a)).e() ? 1 : 0)) != 0 && (object = this.g) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = (int)(object.isEmpty() ? 1 : 0)) == n9) {
            object = this.w;
            if (object != null) {
                jg.c.g((View)object);
            }
            this.loadData();
        }
        n8 = this.e0();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(" visible=");
        stringBuilder.append(bl);
        object = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, (String)object, n9, null);
    }

    public void startLoading() {
        this.showLoadingView();
    }
}

