/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import bq.m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.AdvRecyclerView;
import com.tn.lib.view.AdvRecyclerView$a;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$string;
import com.transsion.room.activity.RoomDetailActivity;
import com.transsion.room.fragment.RoomFragment$a;
import com.transsion.room.fragment.RoomFragment$b;
import com.transsion.room.fragment.RoomFragment$c;
import com.transsion.room.fragment.RoomFragment$d;
import com.transsion.room.fragment.RoomFragment$e;
import com.transsion.room.fragment.RoomFragment$f;
import com.transsion.room.fragment.RoomFragment$observerPublishEvent$1;
import com.transsion.room.fragment.j0;
import com.transsion.room.fragment.k0;
import com.transsion.room.fragment.l0;
import com.transsion.room.fragment.m0;
import com.transsion.room.fragment.n0;
import com.transsion.room.viewmodel.RoomViewModel;
import f.j;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.n;
import p6.d;
import r6.f;
import uh.b$a;

public final class RoomFragment
extends BaseFragment {
    public static final RoomFragment$a i;
    private final int a;
    private boolean b = true;
    private com.transsion.room.adapter.d c;
    private RoomViewModel d;
    private String e;
    private String f;
    private int g;
    private androidx.activity.result.b h;

    static {
        RoomFragment$a roomFragment$a;
        i = roomFragment$a = new RoomFragment$a(null);
    }

    public RoomFragment() {
        String string2;
        this.a = 100;
        this.e = string2 = "";
        this.f = string2;
        this.g = 20;
    }

    public static /* synthetic */ void a0(RoomFragment roomFragment) {
        RoomFragment.l0(roomFragment);
    }

    public static /* synthetic */ Unit b0(RoomFragment roomFragment, RoomBean roomBean) {
        return RoomFragment.o0(roomFragment, roomBean);
    }

    public static /* synthetic */ void c0(RoomFragment roomFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomFragment.k0(roomFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void d0(RoomFragment roomFragment) {
        RoomFragment.j0(roomFragment);
    }

    public static /* synthetic */ void e0(ActivityResult activityResult) {
        RoomFragment.n0(activityResult);
    }

    public static final /* synthetic */ com.transsion.room.adapter.d f0(RoomFragment roomFragment) {
        return roomFragment.c;
    }

    public static final /* synthetic */ void g0(RoomFragment roomFragment) {
        roomFragment.loadData();
    }

    private final void i0() {
        Object object;
        Object object2;
        Object object3 = (m)this.getMViewBinding();
        object3 = object3 != null && (object3 = ((m)object3).b) != null ? ((AdvRecyclerView)object3).getRecyclerView() : null;
        Object object4 = (m)this.getMViewBinding();
        if (object4 != null && (object4 = ((m)object4).b) != null) {
            object2 = "rooms";
            ((AdvRecyclerView)object4).setPageName((String)object2);
        }
        boolean bl = true;
        if (object3 != null) {
            object = this.requireContext();
            object2 = new LinearLayoutManager((Context)object, bl ? 1 : 0, false);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object2);
        }
        object = new ArrayList();
        object2 = new com.transsion.room.adapter.d((List)object);
        ((BaseQuickAdapter)object2).h0().z(bl);
        ((BaseQuickAdapter)object2).h0().y(bl);
        object4 = ((BaseQuickAdapter)object2).h0();
        int n8 = 4;
        ((f)object4).E(n8);
        object4 = ((BaseQuickAdapter)object2).h0();
        object = new k0(this);
        ((f)object4).D((p6.f)object);
        object4 = new RoomFragment$b();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object4);
        object4 = new l0(this);
        ((BaseQuickAdapter)object2).w1((d)object4);
        this.c = object2;
        if (object3 != null) {
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((object3 = (m)this.getMViewBinding()) != null && (object3 = ((m)object3).c) != null) {
            object4 = new m0(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object4);
        }
        if ((object3 = (m)this.getMViewBinding()) != null && (object3 = ((m)object3).b) != null) {
            object4 = new RoomFragment$c(this);
            ((AdvRecyclerView)object3).setOnStateClickListener((AdvRecyclerView$a)object4);
        }
        if ((object3 = (m)this.getMViewBinding()) != null && (object3 = ((m)object3).b) != null) {
            object4 = new RoomFragment$d(this);
            ((AdvRecyclerView)object3).addOnScrollListener((RecyclerView$r)object4);
        }
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (RoomViewModel)((v0)object).a(RoomViewModel.class);
        LiveData liveData = ((RoomViewModel)object).x();
        n0 n02 = new n0(this);
        RoomFragment$f roomFragment$f = new RoomFragment$f(n02);
        liveData.j(this, roomFragment$f);
        this.d = object;
    }

    private static final void j0(RoomFragment roomFragment) {
        roomFragment.loadMore();
    }

    private static final void k0(RoomFragment roomFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        object = ((BaseQuickAdapter)object).getItem(n8);
        roomFragment.p0(object, n8);
    }

    private static final void l0(RoomFragment roomFragment) {
        roomFragment.loadData();
    }

    private final void loadData() {
        boolean bl;
        this.b = bl = true;
        Object object = "";
        this.f = object;
        this.e = object;
        object = nh.m.a;
        boolean bl2 = ((nh.m)object).e();
        if (bl2) {
            RoomViewModel roomViewModel = this.d;
            if (roomViewModel != null) {
                object = this.f;
                int n8 = this.g;
                roomViewModel.w((String)object, n8);
            }
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n9);
            object = (m)this.getMViewBinding();
            if (object != null && (object = ((m)object).c) != null && (bl2 = ((SwipeRefreshLayout)object).isRefreshing()) == bl && (object = (m)this.getMViewBinding()) != null && (object = ((m)object).c) != null) {
                n9 = 0;
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
            if ((object = this.c) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == bl) {
                this.s0();
            }
        }
    }

    private final void loadMore() {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            object = this.d;
            if (object != null) {
                String string2 = this.f;
                int n8 = this.g;
                ((RoomViewModel)object).w(string2, n8);
            }
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n9);
            object = this.c;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).v();
            }
        }
    }

    private final void m0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).d) != null) {
            int n8 = R$string.str_hot_room;
            ((TitleLayout)object).setTitleText(n8);
        }
    }

    private static final void n0(ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        activityResult.getResultCode();
    }

    private static final Unit o0(RoomFragment object, RoomBean roomBean) {
        ((BaseFragment)object).hideLoading();
        if (roomBean == null) {
            object = ((RoomFragment)object).c;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).v();
            }
        } else {
            ((RoomFragment)object).u0(roomBean);
        }
        return Unit.a;
    }

    private final void p0(Object object, int n8) {
        boolean bl = object instanceof RoomItem;
        if (bl) {
            Object object2 = this.requireActivity();
            Cloneable cloneable = new Intent((Context)object2, RoomDetailActivity.class);
            Object object3 = object;
            object3 = (Parcelable)object;
            ((Intent)cloneable).putExtra("item", (Parcelable)object3);
            object2 = this.h;
            if (object2 != null) {
                ((androidx.activity.result.b)object2).a(cloneable);
            }
            cloneable = new HashMap();
            if ((object = ((RoomItem)object).getGroupId()) == null) {
                object = "";
            }
            object2 = "group_id";
            cloneable.put(object2, object);
            String string2 = String.valueOf(n8);
            cloneable.put("sequence", string2);
            object = com.transsion.baselib.helper.a.a;
            string2 = "rooms";
            ((a)object).b(string2, (Map)((Object)cloneable));
        }
    }

    private final void q0() {
        kotlinx.coroutines.n0 n02 = o0.a(y0.c());
        RoomFragment$observerPublishEvent$1 roomFragment$observerPublishEvent$1 = new RoomFragment$observerPublishEvent$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, roomFragment$observerPublishEvent$1, 3, null);
    }

    private final void s0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).b) != null) {
            ((AdvRecyclerView)object).showError();
        }
    }

    private final void t0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).b) != null) {
            ((AdvRecyclerView)object).showEmpty();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void u0(RoomBean object) {
        boolean bl;
        int n8;
        int n9;
        Object object2;
        block10: {
            ArrayList<Object> arrayList;
            block13: {
                boolean bl2;
                Object object3;
                Object object4;
                block12: {
                    block11: {
                        object2 = ((RoomBean)object).getPager();
                        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
                            object2 = "";
                        }
                        this.f = object2;
                        this.r0();
                        boolean bl3 = this.b;
                        com.transsion.room.adapter.d d9 = null;
                        n9 = 1;
                        if (bl3) {
                            int n10;
                            this.b = false;
                            object2 = (m)this.getMViewBinding();
                            if (object2 != null && (object2 = ((m)object2).c) != null && (n10 = ((SwipeRefreshLayout)object2).isRefreshing()) == n9 && (object2 = (m)this.getMViewBinding()) != null && (object2 = ((m)object2).c) != null) {
                                ((SwipeRefreshLayout)object2).setRefreshing(false);
                            }
                            if ((object2 = ((RoomBean)object).getItems()) != null && (d9 = this.c) != null) {
                                object2 = (Collection)object2;
                                d9.n1((Collection)object2);
                            }
                            if ((object = ((RoomBean)object).getItems()) == null) return;
                            boolean bl4 = object.isEmpty();
                            if (bl4 != n9) return;
                            this.t0();
                            return;
                        }
                        object2 = ((RoomBean)object).getItems();
                        if (object2 == null) break block10;
                        object4 = this.c;
                        object4 = object4 != null ? ((BaseQuickAdapter)object4).getData() : null;
                        arrayList = new ArrayList<Object>();
                        if (object4 == null) break block11;
                        object3 = object4;
                        object3 = (Collection)object4;
                        bl2 = object3.isEmpty() ^ n9;
                        if (bl2 != n9) break block11;
                        object2 = object2.iterator();
                        break block12;
                    }
                    object2 = (Collection)object2;
                    arrayList.addAll((Collection<Object>)object2);
                    break block13;
                }
                while (bl2 = object2.hasNext()) {
                    object3 = (RoomItem)object2.next();
                    boolean bl5 = object4.contains(object3);
                    if (bl5) {
                        a$a a$a = lg.a.a;
                        object3 = ((RoomItem)object3).getName();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("find same item name...");
                        stringBuilder.append((String)object3);
                        String string2 = stringBuilder.toString();
                        int n11 = 4;
                        String string3 = "room";
                        a$a.f(a$a, string3, string2, false, n11, null);
                        continue;
                    }
                    arrayList.add(object3);
                }
            }
            if ((object2 = this.c) != null) {
                ((BaseQuickAdapter)object2).q(arrayList);
            }
        }
        if ((object2 = this.c) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = ((f)object2).r()) == n9 && (object2 = this.c) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((f)object2).s();
        }
        if ((object = ((RoomBean)object).getPager()) != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.FALSE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (!bl) return;
        object = this.c;
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
        r6.f.u((f)object, false, n9, null);
    }

    public m h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = m.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        jg.c.e((View)object);
        this.m0();
        this.i0();
        this.initViewModel();
        object = new RoomFragment$e(this);
        this.setNetListener((n)object);
        object = new j();
        object2 = new j0();
        this.h = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        this.q0();
    }

    public void lazyLoadData() {
        this.startLoading();
        this.loadData();
    }

    public b newLogViewConfig() {
        b b9 = new b("rooms", false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        super.onDestroyView();
        androidx.activity.result.b b9 = this.h;
        if (b9 != null) {
            b9.c();
        }
    }

    public void onResume() {
        super.onResume();
    }

    public final void r0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).b) != null) {
            ((AdvRecyclerView)object).showData();
        }
        if ((object = this.getLogViewConfig()) != null) {
            boolean bl = true;
            ((b)object).k(bl);
        }
    }

    public void startLoading() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).b) != null) {
            ((AdvRecyclerView)object).showProgress();
        }
    }
}

