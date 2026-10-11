/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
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
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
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
import com.transsion.home.bean.RangeValue;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.MovieFragment$a;
import com.transsion.home.fragment.tab.MovieFragment$b;
import com.transsion.home.fragment.tab.MovieFragment$c;
import com.transsion.home.fragment.tab.MovieFragment$d;
import com.transsion.home.fragment.tab.MovieFragment$e;
import com.transsion.home.fragment.tab.MovieFragment$f;
import com.transsion.home.fragment.tab.MovieFragment$g;
import com.transsion.home.fragment.tab.i;
import com.transsion.home.fragment.tab.j;
import com.transsion.home.fragment.tab.k;
import com.transsion.home.fragment.tab.l;
import com.transsion.home.fragment.tab.m;
import com.transsion.home.fragment.tab.n;
import com.transsion.home.fragment.tab.o;
import com.transsion.home.fragment.tab.p;
import com.transsion.home.fragment.tab.q;
import com.transsion.home.fragment.tab.r;
import com.transsion.home.fragment.tab.s;
import com.transsion.home.fragment.tab.t;
import com.transsion.home.fragment.tab.u;
import com.transsion.home.view.filter.popup.PopupFilterView;
import com.transsion.home.view.filter.popup.PopupFilterView$a;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.MovieViewModel;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.Subject;
import g4.a;
import gl.g0;
import hl.b;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import org.json.JSONObject;
import p6.d;
import r6.f;
import rl.h;
import uh.b$a;

public final class MovieFragment
extends BaseHomeSubFragment {
    public static final MovieFragment$a A;
    public static final int B;
    private final Lazy g;
    private com.transsion.home.adapter.a h;
    private MovieViewModel i;
    private View j;
    private int k;
    private FilterItems l;
    private String m;
    private String n;
    private String o;
    private int p;
    private HashMap q;
    private PopupFilterView r;
    private long s;
    private String t;
    private b u;
    private Map v;
    private boolean w;
    private View x;
    private View y;
    private View z;

    static {
        MovieFragment$a movieFragment$a;
        A = movieFragment$a = new MovieFragment$a(null);
        B = 8;
    }

    public MovieFragment() {
        Object object = new p();
        this.g = object = LazyKt.b((Function0)object);
        this.k = 1;
        this.p = 12;
        object = new HashMap();
        this.q = object;
        this.t = object = hj.i.a.i();
    }

    public static /* synthetic */ Unit A0(MovieFragment movieFragment, BaseDto baseDto) {
        return MovieFragment.s1(movieFragment, baseDto);
    }

    private final void A1() {
        PopupFilterView popupFilterView = this.r;
        if (popupFilterView != null) {
            Object object = this.m;
            object = this.Y0((String)object);
            int n8 = 2;
            PopupFilterView.initSelectData$default(popupFilterView, (List)object, null, n8, null);
        }
    }

    public static /* synthetic */ void B0(MovieFragment movieFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        MovieFragment.q1(movieFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void C0(MovieFragment movieFragment) {
        MovieFragment.o1(movieFragment);
    }

    private final void C1() {
        Object object = this.j;
        if (object != null) {
            int n8 = R$id.no_network_stub;
            object = (ViewStub)((View)object).findViewById(n8);
            Object object2 = this.x;
            if (object2 == null) {
                object = ((ViewStub)object).inflate();
                this.x = object;
            }
            if ((object = this.x) != null) {
                c.k((View)object);
                n8 = R$id.state_view;
                object = (NoNetworkBigView)((View)object).findViewById(n8);
                if (object != null) {
                    n8 = 0;
                    int n9 = 2;
                    NoNetworkBigView.showTitle$default((NoNetworkBigView)object, false, null, n9, null);
                    object2 = new k((NoNetworkBigView)object, this);
                    ((NoNetworkBigView)object).retry((Function0)object2);
                    object2 = new l(this);
                    ((NoNetworkBigView)object).goToSetting((Function0)object2);
                }
                object = this.d1();
                com.tn.lib.view.r.a((String)object);
            }
        }
    }

    public static /* synthetic */ IMemberApi D0() {
        return MovieFragment.y1();
    }

    private static final Unit D1(NoNetworkBigView noNetworkBigView, MovieFragment movieFragment) {
        c.g(noNetworkBigView);
        movieFragment.loadData();
        com.tn.lib.view.r.b(movieFragment.d1());
        return Unit.a;
    }

    public static final /* synthetic */ void E0(MovieFragment movieFragment, int n8) {
        movieFragment.V0(n8);
    }

    private static final Unit E1(MovieFragment movieFragment) {
        com.tn.lib.view.r.c(movieFragment.d1());
        return Unit.a;
    }

    public static final /* synthetic */ void F0(MovieFragment movieFragment, String string2, Map map2, boolean bl) {
        movieFragment.X0(string2, map2, bl);
    }

    private final void F1(String string2) {
        View view = this.j;
        if (view != null) {
            int n8 = R$id.no_result_stub;
            view = (ViewStub)view.findViewById(n8);
            Object object = this.z;
            if (object == null) {
                this.z = view = ((ViewStub)view).inflate();
            }
            if ((view = this.z) != null) {
                int n9;
                c.k(view);
                n8 = R$id.tv_no_result;
                object = (TextView)view.findViewById(n8);
                if (object != null) {
                    ((TextView)object).setText(string2);
                }
                if ((string2 = view.findViewById(n9 = R$id.tv_reset)) != null) {
                    object = new s(this, view);
                    ((View)((Object)string2)).setOnClickListener((View.OnClickListener)object);
                }
            }
        }
    }

    public static final /* synthetic */ String G0(MovieFragment movieFragment) {
        return movieFragment.Z0();
    }

    private static final void G1(MovieFragment movieFragment, View view, View object) {
        object = movieFragment.m;
        movieFragment.W0((String)object);
        object = movieFragment.m;
        movieFragment.x1((String)object);
        c.g(view);
        movieFragment.startLoading();
        movieFragment.A1();
    }

    public static final /* synthetic */ com.transsion.home.adapter.a H0(MovieFragment movieFragment) {
        return movieFragment.h;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void H1(MovieBean object, boolean n8) {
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
                            this.p = n11;
                            n11 = 0;
                            serializable = null;
                            n9 = 1;
                            if (n8 == 0) break block12;
                            object2 = (gl.s)this.getMViewBinding();
                            if (object2 != null && (object2 = ((gl.s)object2).g) != null && (n8 = (int)(((SwipeRefreshLayout)object2).isRefreshing() ? 1 : 0)) == n9 && (object2 = (gl.s)this.getMViewBinding()) != null && (object2 = ((gl.s)object2).g) != null) {
                                ((SwipeRefreshLayout)object2).setRefreshing(false);
                            }
                            if ((object2 = this.h) != null) {
                                Collection collection = ((MovieBean)object).getItems();
                                ((BaseQuickAdapter)object2).n1(collection);
                            }
                            if ((object2 = ((MovieBean)object).getItems()) != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == n9) {
                                n8 = R$string.no_filter_result;
                                object2 = this.getString(n8);
                                this.F1((String)object2);
                                break block11;
                            } else {
                                this.j1();
                            }
                            break block11;
                        }
                        object2 = this.h;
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
                object = this.h;
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                r6.f.u((f)object, false, n9, null);
                return;
            }
            object2 = this.h;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).q((Collection)object3);
            }
            if ((object2 = this.h) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = (int)(((f)object2).r() ? 1 : 0)) == n9 && (object2 = (gl.s)this.getMViewBinding()) != null && (object2 = ((gl.s)object2).b()) != null) {
                object3 = new t(this);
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
        object = this.h;
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
        r6.f.u((f)object, false, n9, null);
    }

    public static final /* synthetic */ String I0(MovieFragment movieFragment) {
        return movieFragment.m;
    }

    private static final void I1(MovieFragment object) {
        object = ((MovieFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).s();
        }
    }

    public static final /* synthetic */ b J0(MovieFragment movieFragment) {
        return movieFragment.u;
    }

    private final void J1(HashMap hashMap) {
        PopupFilterView popupFilterView = this.r;
        if (popupFilterView != null) {
            Object object = this.m;
            object = this.Y0((String)object);
            popupFilterView.initSelectData((List)object, hashMap);
        }
    }

    public static final /* synthetic */ FilterItems K0(MovieFragment movieFragment) {
        return movieFragment.l;
    }

    public static final /* synthetic */ Map L0(MovieFragment movieFragment) {
        return movieFragment.v;
    }

    public static final /* synthetic */ View M0(MovieFragment movieFragment) {
        return movieFragment.x;
    }

    public static final /* synthetic */ String N0(MovieFragment movieFragment) {
        return movieFragment.t;
    }

    public static final /* synthetic */ HashMap O0(MovieFragment movieFragment) {
        return movieFragment.q;
    }

    public static final /* synthetic */ long P0(MovieFragment movieFragment) {
        return movieFragment.s;
    }

    public static final /* synthetic */ void Q0(MovieFragment movieFragment) {
        movieFragment.loadData();
    }

    public static final /* synthetic */ void R0(MovieFragment movieFragment, String string2) {
        movieFragment.x1(string2);
    }

    public static final /* synthetic */ void S0(MovieFragment movieFragment, String string2) {
        movieFragment.t = string2;
    }

    public static final /* synthetic */ void T0(MovieFragment movieFragment, long l8) {
        movieFragment.s = l8;
    }

    public static final /* synthetic */ void U0(MovieFragment movieFragment, HashMap hashMap) {
        movieFragment.J1(hashMap);
    }

    private final void V0(int n8) {
        Object object = this.l;
        int n9 = object != null && (object = ((FilterItems)object).getTypeList()) != null ? object.size() : -1;
        if (n8 >= 0 && n8 < n9) {
            Object object2;
            n9 = this.h1() ? 1 : 0;
            RecyclerView$m recyclerView$m = null;
            if (n9 != 0) {
                object2 = this.n;
            } else {
                object = this.l;
                if (object != null && (object = ((FilterItems)object).getTypeList()) != null && (object2 = (Channel)object.get(n8)) != null) {
                    object2 = ((Channel)object2).getChannelId();
                } else {
                    n8 = 0;
                    object2 = null;
                }
            }
            this.m = object2;
            this.n = null;
            View view = this.j;
            if (view != null) {
                com.transsion.home.adapter.a a9;
                object2 = (gl.s)this.getMViewBinding();
                if (object2 != null && (object2 = ((gl.s)object2).c) != null) {
                    recyclerView$m = ((RecyclerView)object2).getLayoutManager();
                }
                if ((n8 = recyclerView$m instanceof OffsetGridLayoutManager) != 0 && (n8 = ((GridLayoutManager)(recyclerView$m = (OffsetGridLayoutManager)recyclerView$m)).U()) == (n9 = this.e1())) {
                    a$a a$a = lg.a.a;
                    n8 = ((GridLayoutManager)recyclerView$m).U();
                    object = new StringBuilder();
                    ((StringBuilder)object).append("span count is same ");
                    ((StringBuilder)object).append(n8);
                    String string2 = ((StringBuilder)object).toString();
                    a$a.f(a$a, "MovieFragment", string2, false, 4, null);
                    return;
                }
                this.n1();
                object2 = view.getParent();
                if (object2 != null && (n9 = object2 instanceof ViewGroup) != 0) {
                    object2 = (ViewGroup)object2;
                    ((ViewGroup)object2).removeView(view);
                }
                if ((a9 = this.h) != null) {
                    int n10 = 6;
                    Object var7_8 = null;
                    BaseQuickAdapter.y(a9, view, 0, 0, n10, null);
                }
                this.showLoadingView();
            }
        }
    }

    private final void W0(String object) {
        HashMap hashMap = this.q;
        if ((object = (HashMap)hashMap.get(object)) != null) {
            ((HashMap)object).clear();
        }
    }

    private final void X0(String string2, Map map2, boolean bl) {
        MovieViewModel movieViewModel = this.i;
        if (movieViewModel != null) {
            int n8;
            int n9 = this.k;
            this.k = n8 = n9 + 1;
            n8 = this.p;
            movieViewModel.k(n9, n8, string2, map2, bl);
        }
        this.v = map2;
        this.q0(map2);
    }

    private final List Y0(String string2) {
        Object object = this.l;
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

    private final String Z0() {
        Object object = this.q;
        CharSequence charSequence = this.m;
        if ((object = (HashMap)((HashMap)object).get(charSequence)) == null || (object = (String)((HashMap)object).get(charSequence = "sort")) == null) {
            object = "";
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("filter_");
        ((StringBuilder)charSequence).append((String)object);
        return ((StringBuilder)charSequence).toString();
    }

    private final LayoutStyle a1(String string2) {
        Object object = this.l;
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

    private final int b1() {
        return R$layout.home_empty_view_loading;
    }

    private final IMemberApi c1() {
        return (IMemberApi)this.g.getValue();
    }

    private final String d1() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof HomeFragment;
        if (bl) {
            return ((HomeFragment)fragment).J0();
        }
        return "";
    }

    private final int e1() {
        int n8;
        Object object = this.m;
        object = this.a1((String)object);
        int n9 = 1;
        if (object == null) {
            object = this.m;
            String string2 = "5";
            int n10 = Intrinsics.c(object, string2);
            n10 = n10 == 0 && (n10 = (int)(Intrinsics.c(object = this.m, string2 = "6") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.m, string2 = "1003") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.m, string2 = "1004") ? 1 : 0)) == 0 ? ((object = this.getActivity()) != null && (n10 = (int)(com.transsion.baseui.util.b.a((Context)object) ? 1 : 0)) == n9 ? 4 : 3) : 2;
            return n10;
        }
        int n11 = ((LayoutStyle)object).getColNum();
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (n8 = com.transsion.baseui.util.b.a(fragmentActivity)) != n9) {
            n9 = 0;
        }
        return n11 + n9;
    }

    private final boolean h1() {
        int n8;
        Object object = this.n;
        if (object != null && (n8 = object.length()) != 0 && (object = this.l) != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                String string2;
                String string3 = ((Channel)object.next()).getChannelId();
                bl = Intrinsics.c(string3, string2 = this.n);
                if (!bl) continue;
                return true;
            }
        }
        return false;
    }

    private final void i1() {
        View view = this.y;
        if (view != null) {
            c.g(view);
        }
    }

    private final void initScrollListener() {
        Object object;
        Object object2 = (gl.s)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.s)object2).g) != null) {
            object = null;
            ((SwipeRefreshLayout)object2).setEnabled(false);
        }
        if ((object2 = (gl.s)this.getMViewBinding()) != null && (object2 = ((gl.s)object2).g) != null) {
            object = new o(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        if ((object2 = (gl.s)this.getMViewBinding()) != null && (object2 = ((gl.s)object2).c) != null) {
            object = new MovieFragment$e(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
    }

    private final void initViewModel() {
        Object object = this.i;
        if (object != null) {
            Object object2 = ((MovieViewModel)object).i();
            Object object3 = new i(this);
            MovieFragment$g movieFragment$g = new MovieFragment$g((Function1)object3);
            ((LiveData)object2).j(this, movieFragment$g);
            object = ((MovieViewModel)object).l();
            object2 = new m(this);
            object3 = new MovieFragment$g((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
            object = this.r;
            if (object != null) {
                object2 = new n(this);
                ((PopupFilterView)object).setOnFilterListener((Function1)object2);
            }
        }
    }

    private final void j1() {
        View view = this.z;
        if (view != null) {
            c.g(view);
        }
    }

    private final void k1() {
        int n8;
        int n9;
        Object object = this.l;
        int n10 = 0;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= 0) {
            return;
        }
        Object object2 = (gl.s)this.getMViewBinding();
        int n11 = 0;
        Object object3 = null;
        object2 = object2 != null && (object2 = ((gl.s)object2).b) != null ? ((g0)object2).d : null;
        a a9 = (gl.s)this.getMViewBinding();
        if (a9 != null && (a9 = a9.b) != null) {
            object3 = ((g0)a9).c;
        }
        if (n9 == (n8 = 1)) {
            if (object3 != null) {
                c.g((View)object3);
            }
            object = this.m;
            this.x1((String)object);
            object = this.q;
            object2 = this.m;
            object = (HashMap)((HashMap)object).get(object2);
            this.J1((HashMap)object);
        } else {
            if (object3 != null) {
                c.k((View)object3);
            }
            if (object2 != null) {
                ((TabLayout)object2).removeAllTabs();
            }
            if (object2 != null) {
                ((TabLayout)object2).clearOnTabSelectedListeners();
            }
            if (object2 != null) {
                object = new MovieFragment$b(this);
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
            }
            if ((object = this.l) != null && (object = ((FilterItems)object).getTypeList()) != null) {
                boolean bl;
                object = ((Iterable)object).iterator();
                n11 = 0;
                object3 = null;
                while (bl = object.hasNext()) {
                    Object object4 = object.next();
                    int n12 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    object4 = (Channel)object4;
                    if (object2 != null) {
                        object3 = ((TabLayout)object2).newTab();
                        String string2 = ((Channel)object4).getChannelName();
                        object3 = ((TabLayout$Tab)object3).setText(string2);
                        object4 = ((Channel)object4).getChannelId();
                        string2 = this.m;
                        bl = Intrinsics.c(object4, string2);
                        ((TabLayout)object2).addTab((TabLayout$Tab)object3, bl);
                    }
                    n11 = n12;
                }
            }
        }
        object = this.getParentFragment();
        n9 = object instanceof HomeFragment;
        if (n9 != 0) {
            object = this.l;
            if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
                n10 = object.size();
            }
            if (n10 <= n8 && (object = (gl.s)this.getMViewBinding()) != null && (object = ((gl.s)object).e) != null) {
                c.k((View)object);
            }
        }
    }

    private final void l1() {
        b b9 = this.u;
        if (b9 == null) {
            MovieFragment$c movieFragment$c = new MovieFragment$c(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new b(f9, movieFragment$c, false, n8, null);
            object = (gl.s)this.getMViewBinding();
            if (object != null && (object = ((gl.s)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.u = b9;
        }
    }

    private final void loadData() {
        this.startLoading();
        MovieViewModel movieViewModel = this.i;
        if (movieViewModel != null) {
            int n8 = this.e0();
            Integer n9 = n8;
            String string2 = "v3";
            movieViewModel.h(n9, string2);
        }
    }

    private final void loadMore() {
        String string2 = this.m;
        Map map2 = (Map)this.q.get(string2);
        this.X0(string2, map2, false);
    }

    private final void m1() {
        this.q.clear();
        Iterator iterator = this.l;
        if (iterator != null && (iterator = ((FilterItems)((Object)iterator)).getTypeList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                Object object = (Channel)iterator.next();
                HashMap hashMap = this.q;
                object = ((Channel)object).getChannelId();
                HashMap hashMap2 = new HashMap();
                hashMap.put(object, hashMap2);
            }
        }
    }

    private final void n1() {
        int n8;
        int n9 = this.e1();
        Object object = this.getContext();
        int n10 = 0;
        b b9 = null;
        int n11 = 1;
        float f9 = Float.MIN_VALUE;
        Object object2 = new OffsetGridLayoutManager((Context)object, n9, n11, false);
        object = (gl.s)this.getMViewBinding();
        if (object != null && (object = ((gl.s)object).c) != null) {
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        object = new ArrayList();
        b9 = this.u;
        Object object3 = this.m;
        object3 = this.a1((String)object3);
        object2 = new com.transsion.home.adapter.a((List)object, b9, (LayoutStyle)object3, n9);
        ((BaseQuickAdapter)object2).h0().z(n11 != 0);
        ((BaseQuickAdapter)object2).h0().y(n11 != 0);
        Object object4 = ((BaseQuickAdapter)object2).h0();
        object = new q(this);
        ((f)object4).D((p6.f)object);
        object4 = new MovieFragment$d();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object4);
        object4 = new r(this);
        ((BaseQuickAdapter)object2).w1((d)object4);
        this.h = object2;
        object4 = (gl.s)this.getMViewBinding();
        if (object4 != null && (object4 = ((gl.s)object4).c) != null && (n9 = ((RecyclerView)object4).getItemDecorationCount()) < (n8 = 2) && (object4 = (gl.s)this.getMViewBinding()) != null && (object4 = ((gl.s)object4).c) != null) {
            float f10 = 4.0f;
            n10 = a0.a(f10);
            int n12 = a0.a(f10);
            f9 = 16.0f;
            int n13 = a0.a(f9);
            n11 = a0.a(f9);
            object2 = new ig.b(n10, n12, n13, n11);
            ((RecyclerView)object4).addItemDecoration((RecyclerView$l)object2);
        }
        if ((object4 = (gl.s)this.getMViewBinding()) != null && (object4 = ((gl.s)object4).c) != null) {
            object2 = this.h;
            ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void o1(MovieFragment movieFragment) {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            movieFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            object = (gl.s)movieFragment.getMViewBinding();
            if (object != null && (object = ((gl.s)object).c) != null) {
                u u8 = new u(movieFragment);
                long l8 = 500L;
                ((View)object).postDelayed(u8, l8);
            }
        }
    }

    private static final void p1(MovieFragment object) {
        object = ((MovieFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void q1(MovieFragment movieFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object = movieFragment;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "adapter");
        String string2 = "<unused var>";
        Object object3 = view;
        Intrinsics.h(view, string2);
        object2 = baseQuickAdapter.getItem(n8);
        boolean bl = object2 instanceof MovieItem;
        if (bl) {
            String string3;
            Object object4;
            Object object5 = ((MovieItem)(object2 = (MovieItem)object2)).getSubjectId();
            if (object5 != null) {
                Subject subject;
                object3 = subject;
                object4 = ((MovieItem)object2).getSubjectType();
                string3 = ((MovieItem)object2).getTitle();
                String string4 = ((MovieItem)object2).getDescription();
                String string5 = ((MovieItem)object2).getGenre();
                String string6 = ((MovieItem)object2).getOps();
                PlayUrl playUrl = ((MovieItem)object2).getPlayUrl();
                int n9 = 0x6FFFFFF;
                Subject subject2 = subject;
                subject = null;
                long l8 = 0L;
                long l9 = 0L;
                int n10 = -524872;
                ((Subject)object3)((String)object5, (Integer)object4, string3, null, null, null, string4, null, null, string5, null, null, null, null, null, null, null, null, null, string6, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, playUrl, null, null, n10, n9, null);
                object3 = movieFragment.Z0();
                object5 = subject2;
                rl.h.f(subject2, (String)object3);
            }
            object3 = new HashMap();
            object5 = ((MovieItem)object2).getSubjectId();
            object4 = "";
            if (object5 == null) {
                object5 = object4;
            }
            string3 = "subject_id";
            object3.put(string3, object5);
            object5 = "sequence";
            string2 = String.valueOf(n8);
            object3.put(object5, string2);
            object2 = ((MovieItem)object2).getOps();
            if (object2 != null) {
                object4 = object2;
            }
            object3.put("ops", object4);
            object2 = movieFragment.Z0();
            string2 = "filter_name";
            object3.put(string2, object2);
            object2 = ((MovieFragment)object).l;
            object = ((MovieFragment)object).f1((FilterItems)object2);
            object2 = com.transsion.baselib.helper.a.a;
            ((com.transsion.baselib.helper.a)object2).f((String)object, (Map)object3);
        }
    }

    public static /* synthetic */ Unit r0(MovieFragment movieFragment) {
        return MovieFragment.E1(movieFragment);
    }

    private static final void r1(MovieFragment movieFragment) {
        movieFragment.c0();
    }

    public static /* synthetic */ Unit s0(MovieFragment movieFragment, Map map2) {
        return MovieFragment.v1(movieFragment, map2);
    }

    private static final Unit s1(MovieFragment object, BaseDto object2) {
        String string2;
        if (object2 == null) {
            return Unit.a;
        }
        Object object3 = ((BaseDto)object2).getCode();
        boolean bl = Intrinsics.c(object3, string2 = "0");
        if (!bl) {
            object2 = (gl.s)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((gl.s)object2).g) != null) {
                object3 = new j((MovieFragment)object);
                long l8 = 200L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
            return Unit.a;
        }
        ((MovieFragment)object).l = object2 = (FilterItems)((BaseDto)object2).getData();
        ((MovieFragment)object).V0(0);
        ((MovieFragment)object).m1();
        ((MovieFragment)object).k1();
        object2 = ((MovieFragment)object).h;
        if (object2 != null) {
            object3 = ((MovieFragment)object).m;
            object = ((MovieFragment)object).a1((String)object3);
            ((com.transsion.home.adapter.a)object2).F1((LayoutStyle)object);
        }
        return Unit.a;
    }

    private final void showLoadingView() {
        View view = this.j;
        if (view != null) {
            View view2;
            int n8 = R$id.loading_stub;
            if ((view = (ViewStub)view.findViewById(n8)) != null) {
                n8 = this.b1();
                ((ViewStub)view).setLayoutResource(n8);
            }
            if ((view2 = this.y) == null) {
                this.y = view = ((ViewStub)view).inflate();
            }
            if ((view = this.y) != null) {
                c.k(view);
            }
        }
    }

    public static /* synthetic */ void t0(MovieFragment movieFragment, View view, View view2) {
        MovieFragment.G1(movieFragment, view, view2);
    }

    private static final void t1(MovieFragment movieFragment) {
        movieFragment.hideLoading();
        movieFragment.C1();
    }

    public static /* synthetic */ void u0(MovieFragment movieFragment) {
        MovieFragment.r1(movieFragment);
    }

    private static final Unit u1(MovieFragment movieFragment, RefreshBaseDto object) {
        String string2;
        int n8;
        if (object == null) {
            return Unit.a;
        }
        Object object2 = (gl.s)movieFragment.getMViewBinding();
        boolean n9 = true;
        if (object2 != null && (object2 = ((gl.s)object2).g) != null) {
            ((SwipeRefreshLayout)object2).setEnabled(n9);
        }
        if ((n8 = Intrinsics.c(object2 = ((BaseDto)object).getCode(), string2 = "0")) == 0) {
            int n10;
            boolean n102 = ((RefreshBaseDto)object).isRefresh();
            if (n102) {
                boolean bl;
                object = (gl.s)movieFragment.getMViewBinding();
                if (object != null && (object = ((gl.s)object).g) != null && (bl = ((SwipeRefreshLayout)object).isRefreshing()) == n9) {
                    object = (gl.s)movieFragment.getMViewBinding();
                    if (object != null && (object = ((gl.s)object).g) != null) {
                        n8 = 0;
                        object2 = null;
                        ((SwipeRefreshLayout)object).setRefreshing(false);
                    }
                    movieFragment.n0();
                }
            } else {
                boolean bl;
                object = movieFragment.h;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl = ((f)object).r()) == n9 && (object = movieFragment.h) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).v();
                }
            }
            if ((object = movieFragment.h) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n10 = object.size()) == 0) {
                object = nh.m.a;
                boolean bl = ((nh.m)object).e();
                if (!bl) {
                    movieFragment.C1();
                } else {
                    int n11 = R$string.home_no_network_content;
                    object = movieFragment.getString(n11);
                    movieFragment.F1((String)object);
                }
                movieFragment.i1();
                return Unit.a;
            }
            object = nh.m.a;
            boolean bl = ((nh.m)object).e();
            if (!bl) {
                object = uh.b.a;
                n8 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object).d(n8);
            } else {
                object = uh.b.a;
                n8 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
                ((b$a)object).d(n8);
            }
            movieFragment.i1();
            return Unit.a;
        }
        object2 = movieFragment.getLogViewConfig();
        if (object2 != null) {
            ((hj.b)object2).k(n9);
        }
        if ((object2 = (MovieBean)((BaseDto)object).getData()) != null) {
            boolean bl = ((RefreshBaseDto)object).isRefresh();
            movieFragment.H1((MovieBean)object2, bl);
            object = movieFragment.x;
            if (object != null) {
                c.g((View)object);
            }
        }
        movieFragment.hideLoading();
        return Unit.a;
    }

    public static /* synthetic */ Unit v0(MovieFragment movieFragment, RefreshBaseDto refreshBaseDto) {
        return MovieFragment.u1(movieFragment, refreshBaseDto);
    }

    private static final Unit v1(MovieFragment object, Map map2) {
        Intrinsics.h(map2, "it");
        ((MovieFragment)object).w1(map2);
        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
        FilterItems filterItems = ((MovieFragment)object).l;
        String string2 = ((MovieFragment)object).f1(filterItems);
        String string3 = map2.toString();
        int n8 = 60;
        com.transsion.baselib.helper.a.j(a9, string2, string3, null, null, null, null, n8, null);
        object = ((MovieFragment)object).u;
        if (object != null) {
            ((b)object).e();
        }
        return Unit.a;
    }

    public static /* synthetic */ void w0(MovieFragment movieFragment) {
        MovieFragment.p1(movieFragment);
    }

    private final void w1(Map object) {
        boolean bl = true;
        this.k = bl;
        HashMap hashMap = this.q;
        String string2 = this.m;
        if ((hashMap = (HashMap)hashMap.get(string2)) != null) {
            hashMap.clear();
        }
        if (hashMap != null) {
            hashMap.putAll(object);
        }
        object = this.m;
        this.X0((String)object, hashMap, bl);
    }

    public static /* synthetic */ void x0(MovieFragment movieFragment) {
        MovieFragment.t1(movieFragment);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void x1(String string2) {
        boolean bl = true;
        this.k = bl;
        Object object = this.l;
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            boolean bl2;
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                Object object2;
                block16: {
                    boolean bl3;
                    Object object3;
                    Object object4;
                    Object object5;
                    int n8;
                    Object object6 = (Channel)object.next();
                    object2 = ((Channel)object6).getChannelId();
                    boolean bl4 = Intrinsics.c(object2, string2);
                    if (!bl4) continue;
                    object2 = (HashMap)this.q.get(string2);
                    Object object7 = this.o;
                    if (object7 != null && (n8 = object7.length()) > 0) {
                        try {
                            boolean bl5;
                            object5 = this.o;
                            if (object5 == null) {
                                object5 = "";
                            }
                            object7 = new JSONObject((String)object5);
                            object5 = ((JSONObject)object7).keys();
                            while (bl5 = object5.hasNext()) {
                                object4 = object5.next();
                                object4 = (String)object4;
                                object3 = ((JSONObject)object7).getString((String)object4);
                                if (object2 == null) continue;
                                object2.put(object4, object3);
                            }
                            object6 = Unit.a;
                        }
                        catch (Exception exception) {
                            object6 = ((Channel)object6).getItems();
                            if (object6 == null) break block16;
                            object6 = ((Iterable)object6).iterator();
                            while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                                object7 = (Item)object6.next();
                                if (object2 != null) {
                                    object5 = ((Item)object7).getFilterType();
                                    object5 = (String)((HashMap)object2).get(object5);
                                } else {
                                    bl3 = false;
                                    object5 = null;
                                }
                                if (object5 != null || object2 == null) continue;
                                object5 = ((Item)object7).getFilterType();
                                object7 = ((FilterVal)((Item)object7).getFilterValsV2().get(0)).getId();
                                object2.put(object5, object7);
                            }
                            object6 = Unit.a;
                        }
                    } else if ((object6 = ((Channel)object6).getItems()) != null) {
                        object6 = ((Iterable)object6).iterator();
                        while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                            object7 = (Item)object6.next();
                            if (object2 != null) {
                                object5 = ((Item)object7).getFilterType();
                                object5 = (String)((HashMap)object2).get(object5);
                            } else {
                                bl3 = false;
                                object5 = null;
                            }
                            if (object5 != null) continue;
                            object5 = ((Item)object7).getRangeVals();
                            if (object5 != null) {
                                object5 = PopupFilterView.Companion;
                                object4 = ((Item)object7).getRangeVals();
                                float f9 = ((RangeValue)object4).getMinVal();
                                object3 = ((Item)object7).getRangeVals();
                                float f10 = ((RangeValue)object3).getMaxVal();
                                object5 = ((PopupFilterView$a)object5).a(f9, f10);
                                if (object2 == null) continue;
                                object7 = ((Item)object7).getFilterType();
                                object2.put(object7, object5);
                                continue;
                            }
                            object5 = ((Item)object7).getFilterValsV2();
                            bl3 = object5.isEmpty();
                            if (bl3 || object2 == null) continue;
                            object5 = ((Item)object7).getFilterType();
                            object7 = ((FilterVal)((Item)object7).getFilterValsV2().get(0)).getId();
                            object2.put(object5, object7);
                        }
                    }
                }
                this.o = null;
                this.X0(string2, (Map)object2, bl);
            }
        }
    }

    public static /* synthetic */ Unit y0(NoNetworkBigView noNetworkBigView, MovieFragment movieFragment) {
        return MovieFragment.D1(noNetworkBigView, movieFragment);
    }

    private static final IMemberApi y1() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    public static /* synthetic */ void z0(MovieFragment movieFragment) {
        MovieFragment.I1(movieFragment);
    }

    private final void z1(boolean bl) {
        HomeTabId homeTabId;
        int n8;
        int n9 = this.e0();
        if (n9 == (n8 = (homeTabId = HomeTabId.Game).getValue())) {
            if (bl) {
                IMemberApi iMemberApi = this.c1();
                if (iMemberApi != null) {
                    iMemberApi.i();
                }
            } else {
                IMemberApi iMemberApi = this.c1();
                if (iMemberApi != null) {
                    iMemberApi.q();
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void B1(TabLayout$Tab object, boolean bl) {
        Exception exception2;
        block3: {
            Object object2 = "<this>";
            Intrinsics.h(object, (String)object2);
            try {
                object2 = object.getClass();
                String string2 = "view";
                object2 = ((Class)object2).getDeclaredField(string2);
                int n8 = 1;
                ((AccessibleObject)object2).setAccessible(n8 != 0);
                object = ((Field)object2).get(object);
                object2 = object.getClass();
                String string3 = "textView";
                object2 = ((Class)object2).getDeclaredField(string3);
                ((AccessibleObject)object2).setAccessible(n8 != 0);
                object = ((Field)object2).get(object);
                object2 = "null cannot be cast to non-null type android.widget.TextView";
                Intrinsics.f(object, (String)object2);
                object = (TextView)object;
                float f9 = 14.0f;
                ((TextView)object).setTextSize(f9);
                if (bl) {
                    Typeface typeface = Typeface.defaultFromStyle(n8);
                    ((TextView)object).setTypeface(typeface);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            bl = false;
            Typeface typeface = null;
            typeface = Typeface.defaultFromStyle(0);
            ((TextView)object).setTypeface(typeface);
            return;
        }
        exception2.printStackTrace();
    }

    public void c0() {
        super.c0();
        boolean bl = true;
        this.k = bl;
        String string2 = this.m;
        Map map2 = (Map)this.q.get(string2);
        this.X0(string2, map2, bl);
        b b9 = this.u;
        if (b9 != null) {
            b9.e();
        }
    }

    public RecyclerView f0() {
        Object object = (gl.s)this.getMViewBinding();
        object = object != null ? ((gl.s)object).c : null;
        return object;
    }

    public final String f1(FilterItems object) {
        int n8;
        Object object2 = this.d0();
        if (object2 != null && (n8 = object2.length()) != 0) {
            object = this.d0();
            if (object == null) {
                object = "";
            }
            return object;
        }
        if (object != null && (object = ((FilterItems)object).getTypeList()) != null) {
            object = ((Iterable)object).iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                String string2 = this.m;
                object2 = (Channel)object.next();
                String string3 = ((Channel)object2).getChannelId();
                boolean bl = Intrinsics.c(string2, string3);
                if (!bl) continue;
                object = ((Channel)object2).getChannelName();
                if (object == null) {
                    object = this.d1();
                }
                return object;
            }
        }
        return this.d1();
    }

    public String g0() {
        int n8;
        int n9 = this.e1();
        String string2 = n9 != (n8 = 2) ? (n9 != (n8 = 3) ? "HomeFragmentListLinearTemplateAd" : "HomeFragmentListGrid3TemplateAd") : "HomeFragmentListGrid2TemplateAd";
        return string2;
    }

    public gl.s g1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.s.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void hideLoading() {
        this.i1();
    }

    public void initView(View object, Bundle clazz) {
        boolean bl;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, (Bundle)((Object)clazz));
        object = (gl.s)this.getMViewBinding();
        if (object != null && (object = ((gl.s)object).f) != null) {
            int n8;
            object = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object).height = n8 = this.h0();
        }
        if ((object = this.getArguments()) != null) {
            clazz = "hide_header_bg";
            string2 = null;
            bl = ((BaseBundle)object).getBoolean((String)((Object)clazz), false);
            if (bl && (object = (gl.s)this.getMViewBinding()) != null && (object = ((gl.s)object).f) != null) {
                c.g((View)object);
            }
        }
        object = new v0(this);
        clazz = MovieViewModel.class;
        this.i = object = (MovieViewModel)((v0)object).a(clazz);
        object = (gl.s)this.getMViewBinding();
        if (object != null) {
            object = ((gl.s)object).d;
        } else {
            bl = false;
            object = null;
        }
        this.r = object;
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        boolean bl;
        boolean bl2;
        MovieFragment movieFragment = this;
        int n9 = n8;
        Object object = biddingNativeManager;
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
        Object object2 = this.getContext();
        if (object2 != null && (bl2 = com.transsion.baseui.util.b.a((Context)object2)) == (bl = true)) {
            return;
        }
        if (object != null) {
            int n10;
            int n11 = -1 >>> 5;
            object2 = new MovieItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n11, null);
            ((MovieItem)object2).setNonAdDelegate((BiddingNativeManager)object);
            object = movieFragment.h;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            if (n9 >= 0 && n9 <= n10) {
                object = movieFragment.h;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object2);
                }
            } else {
                com.transsion.home.adapter.a a9 = movieFragment.h;
                if (a9 != null) {
                    a9.p(object2);
                }
            }
        }
    }

    public void lazyLoadData() {
        boolean bl = this.w;
        if (!bl) {
            int n8;
            Object object;
            View view;
            this.w = bl = true;
            Object object2 = LayoutInflater.from(this.getContext());
            int n9 = R$layout.header_movie;
            String string2 = null;
            this.j = view = ((LayoutInflater)object2).inflate(n9, null);
            if (view != null) {
                this.l1();
                this.n1();
                this.initScrollListener();
                object = this.h;
                if (object != null) {
                    int n10 = 6;
                    n8 = 0;
                    BaseQuickAdapter.y((BaseQuickAdapter)object, view, 0, 0, n10, null);
                }
                this.initViewModel();
                object2 = new MovieFragment$f(this);
                this.setNetListener((nh.n)object2);
            }
            a$a a$a = lg.a.a;
            n8 = 4;
            string2 = "MovieFragment";
            object = "lazyLoadData() --> View\u5ef6\u8fdf\u521d\u59cb\u5316\u5b8c\u6210";
            view = null;
            a$a.f(a$a, string2, (String)object, false, n8, null);
        }
        this.loadData();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.d1();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConfigurationChanged(Configuration object) {
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        object = this.h;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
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
        this.o = object;
    }

    public void onDestroyView() {
        int n8;
        this.k = n8 = 1;
        Object object = this.i;
        if (object != null && (object = ((MovieViewModel)object).j()) != null) {
            ((b0)object).q(null);
        }
        if ((object = this.i) != null && (object = ((MovieViewModel)object).m()) != null) {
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
                bl = false;
                this.z1(false);
                this.logPause();
                this.s = l8 = SystemClock.elapsedRealtime();
            } else {
                this.logResume();
                bl = true;
                this.z1(bl);
            }
        }
    }

    public void onPause() {
        Object object;
        Object object2;
        super.onPause();
        int n8 = this.e0();
        int n9 = 2;
        if (n8 == n9) {
            object2 = com.transsion.baselib.helper.a.a;
            object = this.l;
            object = this.f1((FilterItems)object);
            String string2 = hj.i.a.i();
            long l8 = SystemClock.elapsedRealtime();
            long l9 = this.s;
            String string3 = String.valueOf(l8 -= l9);
            ((com.transsion.baselib.helper.a)object2).k((String)object, string2, string3);
        }
        if ((object2 = this.u) != null) {
            ((b)object2).e();
        }
        n8 = this.e0();
        object = new StringBuilder();
        ((StringBuilder)object).append("tabId=");
        ((StringBuilder)object).append(n8);
        object2 = ((StringBuilder)object).toString();
        com.transsion.baseui.activity.k.l(null, this, (String)object2, 1, null);
        this.z1(false);
    }

    public void onResume() {
        boolean bl;
        boolean bl2;
        boolean bl3;
        long l8;
        super.onResume();
        this.s = l8 = SystemClock.elapsedRealtime();
        Object object = this.x;
        boolean bl22 = true;
        if (object != null && (bl3 = c.i((View)object)) == bl22 && (bl2 = ((nh.m)(object = nh.m.a)).e()) && (object = this.h) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl22) {
            object = this.x;
            if (object != null) {
                c.g((View)object);
            }
            this.loadData();
        }
        int n8 = this.e0();
        boolean bl4 = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(" visible=");
        stringBuilder.append(bl4);
        object = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, (String)object, bl22 ? 1 : 0, null);
        this.z1(bl22);
    }

    public void p0() {
        Object object = (gl.s)this.getMViewBinding();
        if (object != null && (object = ((gl.s)object).c) != null) {
            ((RecyclerView)object).smoothScrollToPosition(0);
        }
    }

    public void startLoading() {
        this.showLoadingView();
    }
}

