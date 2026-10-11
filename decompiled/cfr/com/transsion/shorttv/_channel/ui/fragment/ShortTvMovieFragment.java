/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvChannel;
import com.transsion.shorttv._channel.model.ShortTvFilterItems;
import com.transsion.shorttv._channel.model.ShortTvFilterVal;
import com.transsion.shorttv._channel.model.ShortTvItem;
import com.transsion.shorttv._channel.model.ShortTvLayoutStyle;
import com.transsion.shorttv._channel.model.ShortTvMovieBean;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv._channel.model.ShortTvRangeValue;
import com.transsion.shorttv._channel.model.ShortTvRefreshBaseDto;
import com.transsion.shorttv._channel.ui.ShortTvOffsetGridLayoutManager;
import com.transsion.shorttv._channel.ui.adapter.c;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$a;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$c;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$d;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$e;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment$f;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView;
import com.transsion.shorttv._channel.ui.widget.ShortTvPopupFilterView$a;
import com.transsion.shorttv.base.activity.g;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.Subject;
import fs.b$a;
import g4.a;
import hj.i;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ms.a0;
import ms.d0;
import nh.m;
import or.b;
import org.json.JSONObject;
import p6.d;
import qr.e;
import qr.h;
import qr.j;
import qr.k;
import r6.f;

public final class ShortTvMovieFragment
extends PageStatusFragment {
    public static final ShortTvMovieFragment$a A;
    private c i;
    private ShortTvMovieViewModel j;
    private View k;
    private int l = 1;
    private ShortTvFilterItems m;
    private String n;
    private String o;
    private String p;
    private int q = 12;
    private HashMap r;
    private ShortTvPopupFilterView s;
    private long t;
    private String u;
    private xr.b v;
    private Map w;
    private View x;
    private View y;
    private View z;

    static {
        ShortTvMovieFragment$a shortTvMovieFragment$a;
        A = shortTvMovieFragment$a = new ShortTvMovieFragment$a(null);
    }

    public ShortTvMovieFragment() {
        Object object = new HashMap();
        this.r = object;
        this.u = object = hj.i.a.i();
    }

    public static final /* synthetic */ void A0(ShortTvMovieFragment shortTvMovieFragment, long l8) {
        shortTvMovieFragment.t = l8;
    }

    public static final /* synthetic */ void B0(ShortTvMovieFragment shortTvMovieFragment, HashMap hashMap) {
        shortTvMovieFragment.p1(hashMap);
    }

    private final void C0(int n8) {
        Object object = this.m;
        int n9 = object != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null ? object.size() : -1;
        if (n8 >= 0 && n8 < n9) {
            Object object2;
            n9 = this.O0() ? 1 : 0;
            RecyclerView$m recyclerView$m = null;
            if (n9 != 0) {
                object2 = this.o;
            } else {
                object = this.m;
                if (object != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null && (object2 = (ShortTvChannel)object.get(n8)) != null) {
                    object2 = ((ShortTvChannel)object2).getChannelId();
                } else {
                    n8 = 0;
                    object2 = null;
                }
            }
            this.n = object2;
            this.o = null;
            View view = this.k;
            if (view != null) {
                c c9;
                object2 = (a0)this.getMViewBinding();
                if (object2 != null && (object2 = ((a0)object2).c) != null) {
                    recyclerView$m = ((RecyclerView)object2).getLayoutManager();
                }
                if ((n8 = recyclerView$m instanceof ShortTvOffsetGridLayoutManager) != 0 && (n8 = ((GridLayoutManager)(recyclerView$m = (ShortTvOffsetGridLayoutManager)recyclerView$m)).U()) == (n9 = this.L0())) {
                    a$a a$a = lg.a.a;
                    n8 = ((GridLayoutManager)recyclerView$m).U();
                    object = new StringBuilder();
                    ((StringBuilder)object).append("span count is same ");
                    ((StringBuilder)object).append(n8);
                    String string2 = ((StringBuilder)object).toString();
                    a$a.f(a$a, "MovieFragment", string2, false, 4, null);
                    return;
                }
                this.U0();
                object2 = view.getParent();
                if (object2 != null && (n9 = object2 instanceof ViewGroup) != 0) {
                    object2 = (ViewGroup)object2;
                    ((ViewGroup)object2).removeView(view);
                }
                if ((c9 = this.i) != null) {
                    int n10 = 6;
                    Object var7_8 = null;
                    BaseQuickAdapter.y(c9, view, 0, 0, n10, null);
                }
                this.j1();
            }
        }
    }

    private final void D0(String object) {
        HashMap hashMap = this.r;
        if ((object = (HashMap)hashMap.get(object)) != null) {
            ((HashMap)object).clear();
        }
    }

    private final void E0(String string2, Map map2, boolean bl) {
        ShortTvMovieViewModel shortTvMovieViewModel = this.j;
        if (shortTvMovieViewModel != null) {
            int n8;
            int n9 = this.l;
            this.l = n8 = n9 + 1;
            n8 = this.q;
            shortTvMovieViewModel.k(n9, n8, string2, map2, bl);
        }
        this.w = map2;
    }

    private final void F0() {
        boolean bl = true;
        this.l = bl;
        String string2 = this.n;
        Map map2 = (Map)this.r.get(string2);
        this.E0(string2, map2, bl);
        xr.b b9 = this.v;
        if (b9 != null) {
            b9.e();
        }
    }

    private final List G0(String string2) {
        Object object = this.m;
        if (object != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                ShortTvChannel shortTvChannel = (ShortTvChannel)object.next();
                String string3 = shortTvChannel.getChannelId();
                boolean bl2 = Intrinsics.c(string3, string2);
                if (!bl2) continue;
                return shortTvChannel.getItems();
            }
        }
        return null;
    }

    private final String H0() {
        Object object = this.r;
        CharSequence charSequence = this.n;
        if ((object = (HashMap)((HashMap)object).get(charSequence)) == null || (object = (String)((HashMap)object).get(charSequence = "sort")) == null) {
            object = "";
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("filter_");
        ((StringBuilder)charSequence).append((String)object);
        return ((StringBuilder)charSequence).toString();
    }

    private final ShortTvLayoutStyle I0(String string2) {
        Object object = this.m;
        if (object != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                ShortTvChannel shortTvChannel = (ShortTvChannel)object.next();
                String string3 = shortTvChannel.getChannelId();
                boolean bl2 = Intrinsics.c(string3, string2);
                if (!bl2) continue;
                return shortTvChannel.getStyle();
            }
        }
        return null;
    }

    private final int J0() {
        return R$layout.short_tv_home_empty_view_loading;
    }

    private final String K0() {
        return "movie_filter_page";
    }

    private final int L0() {
        int n8;
        Object object = this.n;
        object = this.I0((String)object);
        int n9 = 1;
        if (object == null) {
            object = this.n;
            String string2 = "5";
            int n10 = Intrinsics.c(object, string2);
            n10 = n10 == 0 && (n10 = (int)(Intrinsics.c(object = this.n, string2 = "6") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.n, string2 = "1003") ? 1 : 0)) == 0 && (n10 = (int)(Intrinsics.c(object = this.n, string2 = "1004") ? 1 : 0)) == 0 ? ((object = this.getActivity()) != null && (n10 = (int)(ds.a.a((Context)object) ? 1 : 0)) == n9 ? 4 : 3) : 2;
            return n10;
        }
        int n11 = ((ShortTvLayoutStyle)object).getColNum();
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (n8 = ds.a.a(fragmentActivity)) != n9) {
            n9 = 0;
        }
        return n11 + n9;
    }

    private final boolean O0() {
        int n8;
        Object object = this.o;
        if (object != null && (n8 = object.length()) != 0 && (object = this.m) != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                String string2;
                String string3 = ((ShortTvChannel)object.next()).getChannelId();
                bl = Intrinsics.c(string3, string2 = this.o);
                if (!bl) continue;
                return true;
            }
        }
        return false;
    }

    private final void P0() {
        View view = this.y;
        if (view != null) {
            yr.b.b(view);
        }
    }

    private final void Q0() {
        View view = this.z;
        if (view != null) {
            yr.b.b(view);
        }
    }

    private final void R0() {
        int n8;
        int n9;
        Iterator iterator = this.m;
        int n10 = 0;
        Object object = null;
        if (iterator != null && (iterator = ((ShortTvFilterItems)((Object)iterator)).getTypeList()) != null) {
            n9 = iterator.size();
        } else {
            n9 = 0;
            iterator = null;
        }
        if (n9 <= 0) {
            return;
        }
        Object object2 = (a0)this.getMViewBinding();
        boolean bl = false;
        Object object3 = null;
        object2 = object2 != null && (object2 = ((a0)object2).b) != null ? ((d0)object2).d : null;
        a a9 = (a0)this.getMViewBinding();
        if (a9 != null && (a9 = a9.b) != null) {
            object3 = ((d0)a9).c;
        }
        if (n9 == (n8 = 1)) {
            if (object3 != null) {
                yr.b.b((View)object3);
            }
            iterator = this.n;
            this.f1((String)((Object)iterator));
            iterator = this.r;
            object = this.n;
            iterator = (HashMap)((HashMap)((Object)iterator)).get(object);
            this.p1((HashMap)((Object)iterator));
        } else {
            if (object3 != null) {
                yr.b.e((View)object3);
            }
            if (object2 != null) {
                ((TabLayout)object2).removeAllTabs();
            }
            if (object2 != null) {
                ((TabLayout)object2).clearOnTabSelectedListeners();
            }
            if (object2 != null) {
                iterator = new Iterator(this);
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)((Object)iterator));
            }
            if ((iterator = this.m) != null && (iterator = ((ShortTvFilterItems)((Object)iterator)).getTypeList()) != null) {
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl = iterator.hasNext()) {
                    object3 = iterator.next();
                    n8 = n10 + 1;
                    if (n10 < 0) {
                        CollectionsKt.u();
                    }
                    object3 = (ShortTvChannel)object3;
                    if (object2 != null) {
                        object = ((TabLayout)object2).newTab();
                        String string2 = ((ShortTvChannel)object3).getChannelName();
                        object = ((TabLayout$Tab)object).setText(string2);
                        object3 = ((ShortTvChannel)object3).getChannelId();
                        string2 = this.n;
                        bl = Intrinsics.c(object3, string2);
                        ((TabLayout)object2).addTab((TabLayout$Tab)object, bl);
                    }
                    n10 = n8;
                }
            }
        }
    }

    private final void S0() {
        xr.b b9 = this.v;
        if (b9 == null) {
            ShortTvMovieFragment$c shortTvMovieFragment$c = new ShortTvMovieFragment$c(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new xr.b(f9, shortTvMovieFragment$c, false, n8, null);
            object = (a0)this.getMViewBinding();
            if (object != null && (object = ((a0)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.v = b9;
        }
    }

    private final void T0() {
        this.r.clear();
        Iterator iterator = this.m;
        if (iterator != null && (iterator = ((ShortTvFilterItems)((Object)iterator)).getTypeList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                Object object = (ShortTvChannel)iterator.next();
                HashMap hashMap = this.r;
                object = ((ShortTvChannel)object).getChannelId();
                HashMap hashMap2 = new HashMap();
                hashMap.put(object, hashMap2);
            }
        }
    }

    private final void U0() {
        int n8;
        int n9 = this.L0();
        Object object = this.getContext();
        int n10 = 0;
        xr.b b9 = null;
        int n11 = 1;
        float f9 = Float.MIN_VALUE;
        Object object2 = new ShortTvOffsetGridLayoutManager((Context)object, n9, n11, false);
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).c) != null) {
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        object = new ArrayList();
        b9 = this.v;
        Object object3 = this.n;
        object3 = this.I0((String)object3);
        object2 = new c((List)object, b9, (ShortTvLayoutStyle)object3, n9);
        ((BaseQuickAdapter)object2).h0().z(n11 != 0);
        ((BaseQuickAdapter)object2).h0().y(n11 != 0);
        Object object4 = ((BaseQuickAdapter)object2).h0();
        object = new j(this);
        ((f)object4).D((p6.f)object);
        object4 = new ShortTvMovieFragment$d();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object4);
        object4 = new k(this);
        ((BaseQuickAdapter)object2).w1((d)object4);
        this.i = object2;
        object4 = (a0)this.getMViewBinding();
        if (object4 != null && (object4 = ((a0)object4).c) != null && (n9 = ((RecyclerView)object4).getItemDecorationCount()) < (n8 = 2) && (object4 = (a0)this.getMViewBinding()) != null && (object4 = ((a0)object4).c) != null) {
            float f10 = 4.0f;
            n10 = com.blankj.utilcode.util.a0.a(f10);
            int n12 = com.blankj.utilcode.util.a0.a(f10);
            f9 = 16.0f;
            int n13 = com.blankj.utilcode.util.a0.a(f9);
            n11 = com.blankj.utilcode.util.a0.a(f9);
            object2 = new b(n10, n12, n13, n11);
            ((RecyclerView)object4).addItemDecoration((RecyclerView$l)object2);
        }
        if ((object4 = (a0)this.getMViewBinding()) != null && (object4 = ((a0)object4).c) != null) {
            object2 = this.i;
            ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void V0(ShortTvMovieFragment shortTvMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Object object2 = "<unused var>";
        HashMap<String, Object> hashMap = view;
        Intrinsics.h(view, (String)object2);
        object = baseQuickAdapter.getItem(n8);
        boolean bl = object instanceof ShortTvMovieItem;
        if (bl) {
            String string2;
            Object object3;
            Object object4 = ((ShortTvMovieItem)(object = (ShortTvMovieItem)object)).getSubjectId();
            if (object4 != null) {
                Subject subject;
                hashMap = subject;
                object3 = ((ShortTvMovieItem)object).getSubjectType();
                string2 = ((ShortTvMovieItem)object).getTitle();
                String string3 = ((ShortTvMovieItem)object).getDescription();
                String string4 = ((ShortTvMovieItem)object).getGenre();
                String string5 = ((ShortTvMovieItem)object).getOps();
                PlayUrl playUrl = ((ShortTvMovieItem)object).getPlayUrl();
                int n9 = 0x3FBFFFFF;
                long l8 = 0L;
                long l9 = 0L;
                int n10 = -524872;
                subject = new Subject((String)object4, (Integer)object3, string2, null, null, null, string3, null, null, string4, null, null, null, null, null, null, null, null, null, string5, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, playUrl, 0, 0, null, 0, null, 0, null, n10, n9, null);
                tr.b.c(subject);
            }
            hashMap = new HashMap<String, Object>();
            object4 = ((ShortTvMovieItem)object).getSubjectId();
            object3 = "";
            if (object4 == null) {
                object4 = object3;
            }
            string2 = "subject_id";
            hashMap.put(string2, object4);
            object4 = "sequence";
            object2 = String.valueOf(n8);
            hashMap.put((String)object4, object2);
            object = ((ShortTvMovieItem)object).getOps();
            if (object != null) {
                object3 = object;
            }
            hashMap.put("ops", object3);
            object = shortTvMovieFragment.H0();
            hashMap.put("filter_name", object);
            object = shortTvMovieFragment.M0();
            object2 = hj.i.a;
            ((i)object2).p((String)object, hashMap);
        }
    }

    private static final void W0(ShortTvMovieFragment shortTvMovieFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            shortTvMovieFragment.loadMore();
        } else {
            object = fs.b.a;
            int n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
            object = (a0)shortTvMovieFragment.getMViewBinding();
            if (object != null && (object = ((a0)object).c) != null) {
                qr.b b9 = new qr.b(shortTvMovieFragment);
                long l8 = 500L;
                ((View)object).postDelayed(b9, l8);
            }
        }
    }

    private static final void X0(ShortTvMovieFragment object) {
        object = ((ShortTvMovieFragment)object).i;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void Y0(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.F0();
    }

    private static final void Z0(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.loadData();
    }

    private static final Unit a1(ShortTvMovieFragment object, BaseDto object2) {
        String string2;
        if (object2 == null) {
            return Unit.a;
        }
        Object object3 = ((BaseDto)object2).getCode();
        boolean bl = Intrinsics.c(object3, string2 = "0");
        if (!bl) {
            object2 = (a0)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((a0)object2).g) != null) {
                object3 = new h((ShortTvMovieFragment)object);
                long l8 = 200L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
            return Unit.a;
        }
        ((ShortTvMovieFragment)object).m = object2 = (ShortTvFilterItems)((BaseDto)object2).getData();
        ((ShortTvMovieFragment)object).C0(0);
        ((ShortTvMovieFragment)object).T0();
        ((ShortTvMovieFragment)object).R0();
        object2 = ((ShortTvMovieFragment)object).i;
        if (object2 != null) {
            object3 = ((ShortTvMovieFragment)object).n;
            object = ((ShortTvMovieFragment)object).I0((String)object3);
            ((c)object2).F1((ShortTvLayoutStyle)object);
        }
        return Unit.a;
    }

    private static final void b1(ShortTvMovieFragment shortTvMovieFragment) {
        shortTvMovieFragment.hideLoading();
        shortTvMovieFragment.k1();
    }

    private static final Unit c1(ShortTvMovieFragment shortTvMovieFragment, ShortTvRefreshBaseDto object) {
        String string2;
        int n8;
        if (object == null) {
            return Unit.a;
        }
        Object object2 = (a0)shortTvMovieFragment.getMViewBinding();
        boolean n9 = true;
        if (object2 != null && (object2 = ((a0)object2).g) != null) {
            ((SwipeRefreshLayout)object2).setEnabled(n9);
        }
        if ((n8 = Intrinsics.c(object2 = ((BaseDto)object).getCode(), string2 = "0")) == 0) {
            int n10;
            boolean n102 = ((ShortTvRefreshBaseDto)object).isRefresh();
            if (n102) {
                boolean bl;
                object = (a0)shortTvMovieFragment.getMViewBinding();
                if (object != null && (object = ((a0)object).g) != null && (bl = ((SwipeRefreshLayout)object).isRefreshing()) == n9 && (object = (a0)shortTvMovieFragment.getMViewBinding()) != null && (object = ((a0)object).g) != null) {
                    n8 = 0;
                    object2 = null;
                    ((SwipeRefreshLayout)object).setRefreshing(false);
                }
            } else {
                boolean bl;
                object = shortTvMovieFragment.i;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl = ((f)object).r()) == n9 && (object = shortTvMovieFragment.i) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).v();
                }
            }
            if ((object = shortTvMovieFragment.i) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n10 = object.size()) == 0) {
                object = nh.m.a;
                boolean bl = ((m)object).e();
                if (!bl) {
                    shortTvMovieFragment.k1();
                } else {
                    int n11 = R$string.short_tv_no_network;
                    object = shortTvMovieFragment.getString(n11);
                    shortTvMovieFragment.l1((String)object);
                }
                shortTvMovieFragment.P0();
                return Unit.a;
            }
            object = nh.m.a;
            boolean bl = ((m)object).e();
            if (!bl) {
                object = fs.b.a;
                n8 = R$string.short_tv_no_network_toast;
                ((b$a)object).d(n8);
            } else {
                object = fs.b.a;
                n8 = R$string.short_tv_str_ad_video_error_tips;
                ((b$a)object).d(n8);
            }
            shortTvMovieFragment.P0();
            return Unit.a;
        }
        object2 = shortTvMovieFragment.getLogViewConfig();
        if (object2 != null) {
            ((hj.b)object2).k(n9);
        }
        if ((object2 = (ShortTvMovieBean)((BaseDto)object).getData()) != null) {
            boolean bl = ((ShortTvRefreshBaseDto)object).isRefresh();
            shortTvMovieFragment.n1((ShortTvMovieBean)object2, bl);
            object = shortTvMovieFragment.x;
            if (object != null) {
                yr.b.b((View)object);
            }
        }
        shortTvMovieFragment.hideLoading();
        return Unit.a;
    }

    private static final Unit d1(ShortTvMovieFragment object, Map map2) {
        String string2 = "it";
        Intrinsics.h(map2, string2);
        ((ShortTvMovieFragment)object).e1(map2);
        String string3 = ((ShortTvMovieFragment)object).M0();
        String string4 = map2.toString();
        int n8 = 60;
        tr.b.e(string3, string4, null, null, null, null, n8, null);
        object = ((ShortTvMovieFragment)object).v;
        if (object != null) {
            ((xr.b)object).e();
        }
        return Unit.a;
    }

    private final void e1(Map object) {
        boolean bl = true;
        this.l = bl;
        HashMap hashMap = this.r;
        String string2 = this.n;
        if ((hashMap = (HashMap)hashMap.get(string2)) != null) {
            hashMap.clear();
        }
        if (hashMap != null) {
            hashMap.putAll(object);
        }
        object = this.n;
        this.E0((String)object, hashMap, bl);
    }

    public static /* synthetic */ void f0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.W0(shortTvMovieFragment);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void f1(String string2) {
        boolean bl = true;
        this.l = bl;
        Object object = this.m;
        if (object != null && (object = ((ShortTvFilterItems)object).getTypeList()) != null) {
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
                    Object object6 = (ShortTvChannel)object.next();
                    object2 = ((ShortTvChannel)object6).getChannelId();
                    boolean bl4 = Intrinsics.c(object2, string2);
                    if (!bl4) continue;
                    object2 = (HashMap)this.r.get(string2);
                    Object object7 = this.p;
                    if (object7 != null && (n8 = object7.length()) > 0) {
                        try {
                            boolean bl5;
                            object5 = this.p;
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
                            object6 = ((ShortTvChannel)object6).getItems();
                            if (object6 == null) break block16;
                            object6 = ((Iterable)object6).iterator();
                            while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                                object7 = (ShortTvItem)object6.next();
                                if (object2 != null) {
                                    object5 = ((ShortTvItem)object7).getFilterType();
                                    object5 = (String)((HashMap)object2).get(object5);
                                } else {
                                    bl3 = false;
                                    object5 = null;
                                }
                                if (object5 != null || object2 == null) continue;
                                object5 = ((ShortTvItem)object7).getFilterType();
                                object7 = ((ShortTvFilterVal)((ShortTvItem)object7).getFilterValsV2().get(0)).getId();
                                object2.put(object5, object7);
                            }
                            object6 = Unit.a;
                        }
                    } else if ((object6 = ((ShortTvChannel)object6).getItems()) != null) {
                        object6 = ((Iterable)object6).iterator();
                        while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                            object7 = (ShortTvItem)object6.next();
                            if (object2 != null) {
                                object5 = ((ShortTvItem)object7).getFilterType();
                                object5 = (String)((HashMap)object2).get(object5);
                            } else {
                                bl3 = false;
                                object5 = null;
                            }
                            if (object5 != null) continue;
                            object5 = ((ShortTvItem)object7).getRangeVals();
                            if (object5 != null) {
                                object5 = ShortTvPopupFilterView.Companion;
                                object4 = ((ShortTvItem)object7).getRangeVals();
                                float f9 = ((ShortTvRangeValue)object4).getMinVal();
                                object3 = ((ShortTvItem)object7).getRangeVals();
                                float f10 = ((ShortTvRangeValue)object3).getMaxVal();
                                object5 = ((ShortTvPopupFilterView$a)object5).a(f9, f10);
                                if (object2 == null) continue;
                                object7 = ((ShortTvItem)object7).getFilterType();
                                object2.put(object7, object5);
                                continue;
                            }
                            object5 = ((ShortTvItem)object7).getFilterValsV2();
                            bl3 = object5.isEmpty();
                            if (bl3 || object2 == null) continue;
                            object5 = ((ShortTvItem)object7).getFilterType();
                            object7 = ((ShortTvFilterVal)((ShortTvItem)object7).getFilterValsV2().get(0)).getId();
                            object2.put(object5, object7);
                        }
                    }
                }
                this.p = null;
                this.E0(string2, (Map)object2, bl);
            }
        }
    }

    public static /* synthetic */ Unit g0(ShortTvMovieFragment shortTvMovieFragment, Map map2) {
        return ShortTvMovieFragment.d1(shortTvMovieFragment, map2);
    }

    private final void g1(boolean bl) {
    }

    public static /* synthetic */ void h0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.X0(shortTvMovieFragment);
    }

    private final void h1() {
        ShortTvPopupFilterView shortTvPopupFilterView = this.s;
        if (shortTvPopupFilterView != null) {
            Object object = this.n;
            object = this.G0((String)object);
            int n8 = 2;
            ShortTvPopupFilterView.initSelectData$default(shortTvPopupFilterView, (List)object, null, n8, null);
        }
    }

    private final void hideLoading() {
        this.P0();
    }

    public static /* synthetic */ void i0(ShortTvMovieFragment shortTvMovieFragment, View view, View view2) {
        ShortTvMovieFragment.m1(shortTvMovieFragment, view, view2);
    }

    private final void initScrollListener() {
        Object object;
        Object object2 = (a0)this.getMViewBinding();
        if (object2 != null && (object2 = ((a0)object2).g) != null) {
            object = null;
            ((SwipeRefreshLayout)object2).setEnabled(false);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).g) != null) {
            object = new qr.i(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).c) != null) {
            object = new ShortTvMovieFragment$e(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
    }

    private final void initView(View object, Bundle object2) {
        boolean bl;
        int n8;
        int n9;
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).f) != null) {
            object = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object).height = n9 = com.blankj.utilcode.util.d.c();
        }
        if ((object = this.getArguments()) != null) {
            object2 = "hide_header_bg";
            n8 = 0;
            bl = ((BaseBundle)object).getBoolean((String)object2, false);
            if (bl && (object = (a0)this.getMViewBinding()) != null && (object = ((a0)object).f) != null) {
                yr.b.b((View)object);
            }
        }
        object = new v0(this);
        this.j = object = (ShortTvMovieViewModel)((v0)object).a(ShortTvMovieViewModel.class);
        object = (a0)this.getMViewBinding();
        n9 = 0;
        object2 = null;
        if (object != null) {
            object = ((a0)object).d;
        } else {
            bl = false;
            object = null;
        }
        this.s = object;
        object = LayoutInflater.from(this.getContext());
        n8 = R$layout.short_tv_header_movie;
        this.k = object = ((LayoutInflater)object).inflate(n8, null);
        if (object != null) {
            this.S0();
            this.U0();
            this.initScrollListener();
            c c9 = this.i;
            if (c9 != null) {
                int n10 = 6;
                BaseQuickAdapter.y(c9, (View)object, 0, 0, n10, null);
            }
            this.initViewModel();
            object2 = new e(this);
            ((View)object).post((Runnable)object2);
        }
    }

    public static /* synthetic */ void j0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.b1(shortTvMovieFragment);
    }

    private final void j1() {
        View view = this.k;
        if (view != null) {
            View view2;
            int n8 = R$id.loading_stub;
            if ((view = (ViewStub)view.findViewById(n8)) != null) {
                n8 = this.J0();
                ((ViewStub)view).setLayoutResource(n8);
            }
            if ((view2 = this.y) == null) {
                this.y = view = ((ViewStub)view).inflate();
            }
            if ((view = this.y) != null) {
                yr.b.e(view);
            }
        }
    }

    public static /* synthetic */ void k0(ShortTvMovieFragment shortTvMovieFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvMovieFragment.V0(shortTvMovieFragment, baseQuickAdapter, view, n8);
    }

    private final void k1() {
        this.showNoNetworkView(false);
    }

    public static /* synthetic */ void l0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.Z0(shortTvMovieFragment);
    }

    private final void l1(String string2) {
        View view = this.k;
        if (view != null) {
            int n8 = R$id.no_result_stub;
            view = (ViewStub)view.findViewById(n8);
            Object object = this.z;
            if (object == null) {
                this.z = view = ((ViewStub)view).inflate();
            }
            if ((view = this.z) != null) {
                int n9;
                yr.b.e(view);
                n8 = R$id.tv_no_result;
                object = (TextView)view.findViewById(n8);
                if (object != null) {
                    ((TextView)object).setText(string2);
                }
                if ((string2 = view.findViewById(n9 = R$id.tv_reset)) != null) {
                    object = new qr.g(this, view);
                    ((View)((Object)string2)).setOnClickListener((View.OnClickListener)object);
                }
            }
        }
    }

    private final void loadData() {
        this.startLoading();
        ShortTvMovieViewModel shortTvMovieViewModel = this.j;
        if (shortTvMovieViewModel != null) {
            String string2 = "v3";
            shortTvMovieViewModel.h(string2);
        }
    }

    private final void loadMore() {
        String string2 = this.n;
        Map map2 = (Map)this.r.get(string2);
        this.E0(string2, map2, false);
    }

    public static /* synthetic */ Unit m0(ShortTvMovieFragment shortTvMovieFragment, ShortTvRefreshBaseDto shortTvRefreshBaseDto) {
        return ShortTvMovieFragment.c1(shortTvMovieFragment, shortTvRefreshBaseDto);
    }

    private static final void m1(ShortTvMovieFragment shortTvMovieFragment, View view, View object) {
        object = shortTvMovieFragment.n;
        shortTvMovieFragment.D0((String)object);
        object = shortTvMovieFragment.n;
        shortTvMovieFragment.f1((String)object);
        yr.b.b(view);
        shortTvMovieFragment.startLoading();
        shortTvMovieFragment.h1();
    }

    public static /* synthetic */ void n0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.Y0(shortTvMovieFragment);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void n1(ShortTvMovieBean object, boolean n8) {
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
                            Serializable serializable = ((ShortTvMovieBean)object).getPager();
                            int n11 = serializable != null && (serializable = ((Pager)serializable).getPerPage()) != null ? (Integer)serializable : 10;
                            this.q = n11;
                            n11 = 0;
                            serializable = null;
                            n9 = 1;
                            if (n8 == 0) break block12;
                            object2 = (a0)this.getMViewBinding();
                            if (object2 != null && (object2 = ((a0)object2).g) != null && (n8 = (int)(((SwipeRefreshLayout)object2).isRefreshing() ? 1 : 0)) == n9 && (object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).g) != null) {
                                ((SwipeRefreshLayout)object2).setRefreshing(false);
                            }
                            if ((object2 = this.i) != null) {
                                Collection collection = ((ShortTvMovieBean)object).getItems();
                                ((BaseQuickAdapter)object2).n1(collection);
                            }
                            if ((object2 = ((ShortTvMovieBean)object).getItems()) != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == n9) {
                                n8 = R$string.short_tv_no_filter_result;
                                object2 = this.getString(n8);
                                this.l1((String)object2);
                                break block11;
                            } else {
                                this.Q0();
                            }
                            break block11;
                        }
                        object2 = this.i;
                        if (object2 != null) {
                            object2 = ((BaseQuickAdapter)object2).getData();
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        object3 = new ArrayList();
                        object5 = ((ShortTvMovieBean)object).getItems();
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
                    object4 = (ShortTvMovieItem)object5.next();
                    boolean bl = object2.contains(object4);
                    if (bl) continue;
                    object3.add(object4);
                }
            }
            if ((n8 = (int)(object3.isEmpty() ? 1 : 0)) != 0) {
                object = this.i;
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                f.u((f)object, false, n9, null);
                return;
            }
            object2 = this.i;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).q((Collection)object3);
            }
            if ((object2 = this.i) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = (int)(((f)object2).r() ? 1 : 0)) == n9 && (object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).b()) != null) {
                object3 = new qr.f(this);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object3, l8);
            }
        }
        object = ((ShortTvMovieBean)object).getPager();
        if (object == null) return;
        object = ((Pager)object).getHasMore();
        object2 = Boolean.FALSE;
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) return;
        object = this.i;
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
        f.u((f)object, false, n9, null);
    }

    public static /* synthetic */ Unit o0(ShortTvMovieFragment shortTvMovieFragment, BaseDto baseDto) {
        return ShortTvMovieFragment.a1(shortTvMovieFragment, baseDto);
    }

    private static final void o1(ShortTvMovieFragment object) {
        object = ((ShortTvMovieFragment)object).i;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).s();
        }
    }

    public static /* synthetic */ void p0(ShortTvMovieFragment shortTvMovieFragment) {
        ShortTvMovieFragment.o1(shortTvMovieFragment);
    }

    private final void p1(HashMap hashMap) {
        ShortTvPopupFilterView shortTvPopupFilterView = this.s;
        if (shortTvPopupFilterView != null) {
            Object object = this.n;
            object = this.G0((String)object);
            shortTvPopupFilterView.initSelectData((List)object, hashMap);
        }
    }

    public static final /* synthetic */ void q0(ShortTvMovieFragment shortTvMovieFragment, int n8) {
        shortTvMovieFragment.C0(n8);
    }

    public static final /* synthetic */ String r0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.H0();
    }

    public static final /* synthetic */ c s0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.i;
    }

    private final void startLoading() {
        this.j1();
    }

    public static final /* synthetic */ String t0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.n;
    }

    public static final /* synthetic */ xr.b u0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.v;
    }

    public static final /* synthetic */ String v0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.u;
    }

    public static final /* synthetic */ HashMap w0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.r;
    }

    public static final /* synthetic */ long x0(ShortTvMovieFragment shortTvMovieFragment) {
        return shortTvMovieFragment.t;
    }

    public static final /* synthetic */ void y0(ShortTvMovieFragment shortTvMovieFragment, String string2) {
        shortTvMovieFragment.f1(string2);
    }

    public static final /* synthetic */ void z0(ShortTvMovieFragment shortTvMovieFragment, String string2) {
        shortTvMovieFragment.u = string2;
    }

    public final String M0() {
        return "movie_filter_page";
    }

    public a0 N0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = a0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void i1(TabLayout$Tab object, boolean bl) {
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

    public void initListener() {
    }

    public void initViewData() {
    }

    public void initViewModel() {
        Object object = this.j;
        if (object != null) {
            Object object2 = ((ShortTvMovieViewModel)object).i();
            Object object3 = new qr.a(this);
            ShortTvMovieFragment$f shortTvMovieFragment$f = new ShortTvMovieFragment$f((Function1)object3);
            ((LiveData)object2).j(this, shortTvMovieFragment$f);
            object = ((ShortTvMovieViewModel)object).l();
            object2 = new qr.c(this);
            object3 = new ShortTvMovieFragment$f((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
            object = this.s;
            if (object != null) {
                object2 = new qr.d(this);
                ((ShortTvPopupFilterView)object).setOnFilterListener((Function1)object2);
            }
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.K0();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConfigurationChanged(Configuration object) {
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        object = this.i;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        void var4_8;
        boolean bl;
        Intrinsics.h(object, "network");
        Object object2 = "networkCapabilities";
        Intrinsics.h(networkCapabilities, (String)object2);
        super.onConnected((Network)object, networkCapabilities);
        boolean bl2 = this.isResumed();
        if (!bl2) {
            return;
        }
        object = this.i;
        boolean bl3 = true;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl3) {
            object = this.x;
            if (object != null) {
                yr.b.b((View)object);
            }
            this.loadData();
            return;
        }
        object = this.i;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n8 = object.size();
        } else {
            boolean bl4 = false;
            object = null;
        }
        if (var4_8 <= 0) {
            object = this.n;
            object2 = this.w;
            this.E0((String)object, (Map)object2, bl3);
            return;
        }
        object2 = this.i;
        Map map2 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            void var4_9 = var4_8 - bl3;
            object = (ShortTvMovieItem)object2.get((int)var4_9);
        } else {
            boolean bl5 = false;
            object = null;
        }
        object2 = this.n;
        String string2 = object != null ? ((ShortTvMovieItem)object).getChannelId() : null;
        boolean bl6 = Intrinsics.c(object2, string2);
        if (bl6) {
            boolean bl7;
            object2 = this.w;
            if (object != null) {
                map2 = ((ShortTvMovieItem)object).getSelectItems();
            }
            if (bl7 = Intrinsics.c(object2, map2)) {
                object = this.i;
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                ((f)object).w();
                return;
            }
        }
        object = this.n;
        object2 = this.w;
        this.E0((String)object, (Map)object2, bl3);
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
        this.p = object;
    }

    public void onDestroyView() {
        int n8;
        this.l = n8 = 1;
        Object object = this.j;
        if (object != null && (object = ((ShortTvMovieViewModel)object).j()) != null) {
            ((b0)object).q(null);
        }
        if ((object = this.j) != null && (object = ((ShortTvMovieViewModel)object).m()) != null) {
            ((b0)object).q(null);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        int n8 = 1;
        String string2 = "";
        g.d(null, this, bl, string2, n8, null);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                long l8;
                bl = false;
                this.g1(false);
                this.logPause();
                this.t = l8 = SystemClock.elapsedRealtime();
            } else {
                this.logResume();
                bl = true;
                this.g1(bl);
            }
        }
    }

    public void onPause() {
        super.onPause();
        xr.b b9 = this.v;
        if (b9 != null) {
            b9.e();
        }
        g.h(null, this, "", 1, null);
        this.g1(false);
    }

    public void onResume() {
        boolean bl;
        long l8;
        super.onResume();
        this.t = l8 = SystemClock.elapsedRealtime();
        Object object = this.x;
        boolean bl2 = true;
        if (object != null && (bl = yr.b.d((View)object)) == bl2 && (bl = ((m)(object = nh.m.a)).e()) && (object = this.i) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = (boolean)object.isEmpty()) == bl2) {
            object = this.x;
            if (object != null) {
                yr.b.b((View)object);
            }
            this.loadData();
        }
        bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        object = stringBuilder.toString();
        g.l(null, this, (String)object, bl2 ? 1 : 0, null);
        this.g1(bl2);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initView(view, bundle);
    }

    public void retryLoadData() {
    }
}

