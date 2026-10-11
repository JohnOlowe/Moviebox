/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import bq.p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.moviedetailapi.bean.RoomFilterClasses;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomFilterTabListAdapter;
import com.transsion.room.fragment.RoomFilterListFragment$a;
import com.transsion.room.fragment.RoomFilterListFragment$b;
import com.transsion.room.fragment.RoomFilterListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.room.fragment.RoomFilterListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.room.fragment.RoomListFragment;
import com.transsion.room.fragment.RoomListFragment$a;
import com.transsion.room.fragment.h0;
import com.transsion.room.fragment.i0;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.usercenter.R$string;
import hj.b;
import java.util.Collection;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;
import nh.m;
import p6.d;

public final class RoomFilterListFragment
extends LazyFragment {
    public static final RoomFilterListFragment$a f;
    private RoomFilterTabListAdapter a;
    private final Lazy b;
    private Integer c;
    private boolean d;
    private View e;

    static {
        RoomFilterListFragment$a roomFilterListFragment$a;
        f = roomFilterListFragment$a = new RoomFilterListFragment$a(null);
    }

    public RoomFilterListFragment() {
        Object object = Reflection.b(RoomViewModel.class);
        RoomFilterListFragment$special$$inlined$activityViewModels$default$1 roomFilterListFragment$special$$inlined$activityViewModels$default$1 = new RoomFilterListFragment$special$$inlined$activityViewModels$default$1(this);
        RoomFilterListFragment$special$$inlined$activityViewModels$default$2 roomFilterListFragment$special$$inlined$activityViewModels$default$2 = new RoomFilterListFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, roomFilterListFragment$special$$inlined$activityViewModels$default$1, roomFilterListFragment$special$$inlined$activityViewModels$default$2);
    }

    private final void checkToShowEmptyView() {
        m m8 = m.a;
        boolean bl = m8.e();
        if (!bl) {
            this.showLocalNoNetworkView(false);
        } else {
            this.showEmptyView(false);
        }
    }

    public static /* synthetic */ void k0(RoomFilterListFragment roomFilterListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomFilterListFragment.q0(roomFilterListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit l0(RoomFilterListFragment roomFilterListFragment, RoomFilterClasses roomFilterClasses) {
        return RoomFilterListFragment.r0(roomFilterListFragment, roomFilterClasses);
    }

    private final void loadData() {
        this.n0().E();
    }

    private final Fragment m0(Integer n8) {
        RoomListFragment$a roomListFragment$a = RoomListFragment.v;
        boolean bl = this.d;
        return roomListFragment$a.a(n8, bl);
    }

    private final RoomViewModel n0() {
        return (RoomViewModel)this.b.getValue();
    }

    private final void p0() {
        boolean bl;
        Object object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            w w8 = this.getChildFragmentManager().p();
            object2 = w8.p((Fragment)object2);
            ((w)object2).l();
        }
    }

    private static final void q0(RoomFilterListFragment roomFilterListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object = ((BaseQuickAdapter)object).getItem(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.RoomFilter");
        object = (RoomFilter)object;
        roomFilterListFragment.s0((RoomFilter)object);
    }

    private static final Unit r0(RoomFilterListFragment object, RoomFilterClasses object2) {
        boolean bl;
        Object object3;
        if (object2 != null && (object3 = (Collection)((RoomFilterClasses)object2).getClasses()) != null && !(bl = object3.isEmpty())) {
            boolean bl2;
            object3 = ((RoomFilterClasses)object2).getClasses();
            Intrinsics.e(object3);
            object3 = object3.iterator();
            while (bl2 = object3.hasNext()) {
                int n8;
                Integer n9;
                int n10;
                RoomFilter roomFilter = (RoomFilter)object3.next();
                Integer n11 = ((RoomFilterListFragment)object).c;
                if (!(n11 != null && (n10 = Intrinsics.c(n11, n9 = roomFilter.getCid())) != 0 || (n11 = ((RoomFilterClasses)object2).getDefCid()) != null && (n10 = (int)(Intrinsics.c(n11 = roomFilter.getCid(), n9 = ((RoomFilterClasses)object2).getDefCid()) ? 1 : 0)) != 0) && ((n11 = roomFilter.getCid()) == null || (n10 = n11.intValue()) != (n8 = -1))) continue;
                bl = true;
                roomFilter.setSelected(bl);
                ((RoomFilterListFragment)object).c = object3 = roomFilter.getCid();
                super.u0(roomFilter);
                break;
            }
            ((PageStatusFragment)object).showContentView();
            object3 = (p)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((p)object3).c) != null) {
                jg.c.k((View)object3);
            }
            if ((object = ((RoomFilterListFragment)object).a) != null) {
                object2 = ((RoomFilterClasses)object2).getClasses();
                ((BaseQuickAdapter)object).n1((Collection)object2);
            }
        } else {
            ((RoomFilterListFragment)object).checkToShowEmptyView();
        }
        return Unit.a;
    }

    private final void s0(RoomFilter roomFilter) {
        Integer n8 = this.c;
        Integer n9 = roomFilter.getCid();
        boolean bl = Intrinsics.c(n8, n9);
        if (bl) {
            return;
        }
        this.t0(roomFilter);
        this.c = n8 = roomFilter.getCid();
        this.u0(roomFilter);
    }

    private final void t0(RoomFilter object) {
        Object object2;
        boolean bl;
        Object object3;
        Object object4;
        int n8;
        Object var6_6;
        int n9;
        Object object5 = this.a;
        Object object6 = null;
        int n10 = -1;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
            object5 = object5.iterator();
            n9 = 0;
            var6_6 = null;
            while ((n8 = object5.hasNext()) != 0) {
                object4 = (RoomFilter)object5.next();
                object3 = this.c;
                n8 = Intrinsics.c(object3, object4 = ((RoomFilter)object4).getCid());
                if (n8 == 0) {
                    ++n9;
                    continue;
                }
                break;
            }
        } else {
            n9 = n10;
        }
        object5 = this.a;
        if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
            object5 = object5.iterator();
            n8 = 0;
            object4 = null;
            while (bl = object5.hasNext()) {
                object3 = (RoomFilter)object5.next();
                object2 = ((RoomFilter)object).getCid();
                bl = Intrinsics.c(object2, object3 = ((RoomFilter)object3).getCid());
                if (bl) {
                    n10 = n8;
                    break;
                }
                ++n8;
            }
        }
        object5 = null;
        if (n9 >= 0) {
            object4 = this.a;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                block17: {
                    object4 = ((Iterable)object4).iterator();
                    while (bl = object4.hasNext()) {
                        object2 = object3 = object4.next();
                        object2 = (RoomFilter)object3;
                        Integer n11 = this.c;
                        boolean bl2 = Intrinsics.c(n11, object2 = ((RoomFilter)object2).getCid());
                        if (!bl2) continue;
                        break block17;
                    }
                    bl = false;
                    object3 = null;
                }
                object3 = (RoomFilter)object3;
                if (object3 != null) {
                    ((RoomFilter)object3).setSelected(false);
                }
            }
            if ((object6 = this.a) != null) {
                object4 = Boolean.FALSE;
                ((RecyclerView$Adapter)object6).notifyItemChanged(n9, object4);
            }
        }
        if (n10 >= 0) {
            object6 = this.a;
            if (object6 != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null) {
                object6 = ((Iterable)object6).iterator();
                while ((n9 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                    var6_6 = object6.next();
                    object4 = var6_6;
                    object4 = var6_6;
                    object3 = ((RoomFilter)object).getCid();
                    n8 = Intrinsics.c(object3, object4 = ((RoomFilter)object4).getCid()) ? 1 : 0;
                    if (n8 == 0) continue;
                    object5 = var6_6;
                    break;
                }
                if ((object5 = (RoomFilter)object5) != null) {
                    boolean bl3 = true;
                    ((RoomFilter)object5).setSelected(bl3);
                }
            }
            if ((object = this.a) != null) {
                object5 = Boolean.TRUE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n10, object5);
            }
        }
    }

    private final void u0(RoomFilter object) {
        boolean bl;
        String string2 = ((RoomFilter)object).getTitle();
        Object object2 = ((RoomFilter)object).getCid();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(object2);
        string2 = charSequence.toString();
        object2 = lg.a.a;
        charSequence = new StringBuilder();
        charSequence.append("showFragment tag = ");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n8 = 4;
        charSequence = "RoomFilter";
        a$a.f((a$a)object2, (String)charSequence, string3, false, n8, null);
        this.p0();
        object2 = this.getChildFragmentManager().k0(string2);
        if (object2 == null) {
            object = ((RoomFilter)object).getCid();
            object2 = this.m0((Integer)object);
        }
        if (bl = ((Fragment)object2).isAdded()) {
            object = this.getChildFragmentManager().p().y((Fragment)object2);
            ((w)object).l();
        } else {
            object = this.getChildFragmentManager().p();
            int n9 = R$id.fl_container;
            object = ((w)object).c(n9, (Fragment)object2, string2);
            ((w)object).l();
        }
    }

    public String getEmptyDescText() {
        int n8 = R$string.profile_not_content;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public View getLoadingView() {
        Object object = this.e;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.layout_room_list_filter_loading;
            FrameLayout frameLayout = this.getFlStateView();
            this.e = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
        }
        return this.e;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        boolean bl;
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "is_select_room";
            bl = ((BaseBundle)object2).getBoolean((String)object);
        } else {
            bl = false;
            object2 = null;
        }
        this.d = bl;
        object2 = new RoomFilterTabListAdapter();
        object = new h0(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.a = object2;
        object2 = (p)this.getMViewBinding();
        if (object2 != null && (object2 = ((p)object2).c) != null) {
            Context context = this.requireContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.a;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public void initViewModel() {
        Object object = this.n0().I();
        i0 i02 = new i0(this);
        RoomFilterListFragment$b roomFilterListFragment$b = new RoomFilterListFragment$b(i02);
        ((LiveData)object).j(this, roomFilterListFragment$b);
        object = m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            bl = false;
            object = null;
            this.showNoNetworkView(false);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        this.showLoadingView();
        this.loadData();
    }

    public b newLogViewConfig() {
        b b9 = new b("room_list", false, 2, null);
        return b9;
    }

    public p o0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
        this.loadData();
    }
}

