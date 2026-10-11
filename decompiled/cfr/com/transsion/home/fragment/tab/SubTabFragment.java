/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import ak.g;
import ak.o;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.b;
import com.transsion.home.activity.OperateActivity;
import com.transsion.home.adapter.suboperate.SubTabAdapter;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.home.fragment.tab.SubTabFragment$b;
import com.transsion.home.fragment.tab.SubTabFragment$c;
import com.transsion.home.fragment.tab.SubTabFragment$d;
import com.transsion.home.fragment.tab.SubTabFragment$e;
import com.transsion.home.fragment.tab.SubTabFragment$f;
import com.transsion.home.fragment.tab.a0;
import com.transsion.home.fragment.tab.b0;
import com.transsion.home.fragment.tab.c0;
import com.transsion.home.fragment.tab.d0;
import com.transsion.home.fragment.tab.e0;
import com.transsion.home.fragment.tab.f0;
import com.transsion.home.fragment.tab.g0;
import com.transsion.home.fragment.tab.h0;
import com.transsion.home.fragment.tab.i0;
import com.transsion.home.fragment.tab.j0;
import com.transsion.home.fragment.tab.k0;
import com.transsion.home.fragment.tab.l0;
import com.transsion.home.fragment.tab.m0;
import com.transsion.home.fragment.tab.n0;
import com.transsion.home.fragment.tab.o0;
import com.transsion.home.fragment.tab.p0;
import com.transsion.home.fragment.tab.q0;
import com.transsion.home.fragment.tab.r0;
import com.transsion.home.fragment.tab.s0;
import com.transsion.home.fragment.tab.t0;
import com.transsion.home.fragment.tab.y;
import com.transsion.home.fragment.tab.z;
import com.transsion.home.preload.a;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.SubTabViewModel;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostItemType;
import ig.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import r6.f;
import uh.b$a;

public final class SubTabFragment
extends BaseHomeSubFragment {
    public static final SubTabFragment$a u;
    public static final int v;
    private static final Map w;
    private SubTabViewModel g;
    private SubTabAdapter h;
    private final Lazy i;
    private boolean j;
    private int k;
    private Function1 l;
    private androidx.activity.result.b m;
    private boolean n;
    private long o;
    private View p;
    private final boolean q;
    private boolean r;
    private final Function1 s;
    private final SubTabFragment$d t;

    static {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<Integer, String>(null);
        u = linkedHashMap;
        v = 8;
        linkedHashMap = new LinkedHashMap<Integer, String>();
        Integer n8 = HomeTabId.Trending.getValue();
        linkedHashMap.put(n8, "Trending");
        n8 = HomeTabId.UGC_Trending.getValue();
        linkedHashMap.put(n8, "UgcTrending");
        w = linkedHashMap;
    }

    public SubTabFragment() {
        boolean bl;
        Object object = new p0(this);
        this.i = object = LazyKt.b((Function0)object);
        this.n = true;
        this.o = -1;
        this.q = bl = ak.g.a.b();
        this.s = object = new q0(this);
        this.t = object = new SubTabFragment$d(this);
    }

    public static /* synthetic */ int A0(SubTabFragment subTabFragment) {
        return SubTabFragment.k1(subTabFragment);
    }

    private final void A1(float f9) {
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).b) != null) {
            ((View)object).setAlpha(f9);
        }
    }

    public static /* synthetic */ void B0(SubTabFragment subTabFragment) {
        SubTabFragment.i1(subTabFragment);
    }

    private final void B1() {
        Object object = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object);
        object = new e0(this);
        handler.postDelayed((Runnable)object, 200L);
    }

    public static /* synthetic */ Unit C0(SubTabFragment subTabFragment, Function1 function1, SubOperateData subOperateData) {
        return SubTabFragment.f1(subTabFragment, function1, subOperateData);
    }

    private static final void C1(SubTabFragment object) {
        Object object2;
        boolean bl = ((Fragment)object).isDetached();
        if (!bl && (bl = ((Fragment)object).isAdded()) && (object2 = ((Fragment)object).getContext()) != null) {
            object2 = nh.m.a;
            bl = ((m)object2).e();
            object2 = bl ? ((SubTabFragment)object).V0() : ((SubTabFragment)object).getNoNetworkView();
            SubTabAdapter subTabAdapter = ((SubTabFragment)object).h;
            if (subTabAdapter != null) {
                subTabAdapter.Y0((View)object2);
            }
            ((SubTabFragment)object).U0();
            object = (gl.y)((BaseFragment)object).getMViewBinding();
            if (object != null && (object = ((gl.y)object).f) != null) {
                bl = false;
                object2 = null;
                ((SwipeRefreshLayout)object).setEnabled(false);
            }
        }
    }

    public static /* synthetic */ Unit D0() {
        return SubTabFragment.z1();
    }

    public static /* synthetic */ void E0(SubTabFragment subTabFragment, Ref$BooleanRef ref$BooleanRef) {
        SubTabFragment.x1(subTabFragment, ref$BooleanRef);
    }

    public static /* synthetic */ Unit F0(IMemberApi iMemberApi, SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        return SubTabFragment.q1(iMemberApi, subTabFragment, memberRemindData);
    }

    public static /* synthetic */ void G0(SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        SubTabFragment.r1(subTabFragment, memberRemindData);
    }

    public static /* synthetic */ Unit H0(SubTabFragment subTabFragment, int n8) {
        return SubTabFragment.n1(subTabFragment, n8);
    }

    public static /* synthetic */ void I0(SubTabFragment subTabFragment, Map map2) {
        SubTabFragment.w1(subTabFragment, map2);
    }

    public static /* synthetic */ void J0(SubTabFragment subTabFragment) {
        SubTabFragment.m1(subTabFragment);
    }

    public static /* synthetic */ Unit K0(SubTabFragment subTabFragment) {
        return SubTabFragment.b1(subTabFragment);
    }

    public static /* synthetic */ Unit L0(SubTabFragment subTabFragment, TrendingRespData trendingRespData) {
        return SubTabFragment.h1(subTabFragment, trendingRespData);
    }

    public static /* synthetic */ void M0(SubTabFragment subTabFragment) {
        SubTabFragment.C1(subTabFragment);
    }

    public static final /* synthetic */ Map N0() {
        return w;
    }

    public static final /* synthetic */ float O0(SubTabFragment subTabFragment) {
        return subTabFragment.X0();
    }

    public static final /* synthetic */ boolean P0(SubTabFragment subTabFragment) {
        return subTabFragment.j;
    }

    public static final /* synthetic */ int Q0(SubTabFragment subTabFragment) {
        return subTabFragment.k;
    }

    public static final /* synthetic */ SubTabAdapter R0(SubTabFragment subTabFragment) {
        return subTabFragment.h;
    }

    public static final /* synthetic */ void S0(SubTabFragment subTabFragment) {
        subTabFragment.t1();
    }

    public static final /* synthetic */ void T0(SubTabFragment subTabFragment, float f9) {
        subTabFragment.A1(f9);
    }

    private final void U0() {
        float f9;
        int n8;
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).d) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        Object object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object, (String)object2);
        object = (ConstraintLayout$b)object;
        int n9 = this.j;
        int n10 = 1112014848;
        float f10 = 50.0f;
        if (n9 != 0) {
            ((ConstraintLayout$b)object).a = 0;
            object2 = (gl.y)this.getMViewBinding();
            if (object2 != null && (object2 = ((gl.y)object2).d) != null) {
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            }
            if ((object = (gl.y)this.getMViewBinding()) != null && (object = ((gl.y)object).f) != null) {
                ((View)object).invalidate();
            }
            this.A1(0.0f);
            n8 = 1;
            f9 = Float.MIN_VALUE;
            this.b0(n8 != 0);
            object = (gl.y)this.getMViewBinding();
            if (object != null && (object = ((gl.y)object).e) != null) {
                object2 = this.t;
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
            if ((object = (gl.y)this.getMViewBinding()) != null && (object = ((gl.y)object).f) != null) {
                n9 = this.k;
                n10 = com.blankj.utilcode.util.a0.a(f10) + n9;
                ((SwipeRefreshLayout)object).setProgressViewOffset(false, n9, n10);
            }
        } else {
            object2 = (gl.y)this.getMViewBinding();
            if (object2 != null && (object2 = ((gl.y)object2).b) != null) {
                n9 = ((View)object2).getHeight();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n9 <= 0) {
                n9 = this.k;
            }
            ((ConstraintLayout$b)object).a = n9;
            object2 = (gl.y)this.getMViewBinding();
            if (object2 != null && (object2 = ((gl.y)object2).d) != null) {
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            }
            if ((object = (gl.y)this.getMViewBinding()) != null && (object = ((gl.y)object).f) != null) {
                ((View)object).invalidate();
            }
            n8 = 1065353216;
            f9 = 1.0f;
            this.A1(f9);
            this.b0(false);
            object = (gl.y)this.getMViewBinding();
            if (object != null && (object = ((gl.y)object).e) != null) {
                object2 = this.t;
                ((RecyclerView)object).removeOnScrollListener((RecyclerView$r)object2);
            }
            if ((object = (gl.y)this.getMViewBinding()) != null && (object = ((gl.y)object).f) != null) {
                n9 = com.blankj.utilcode.util.a0.a(f10);
                ((SwipeRefreshLayout)object).setProgressViewOffset(false, 0, n9);
            }
        }
    }

    private final View V0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView;
        stateView.showData(3, 1, false, "", "");
        object = new h0(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    private static final Unit W0(SubTabFragment subTabFragment) {
        subTabFragment.t1();
        return Unit.a;
    }

    private final float X0() {
        float f9;
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).b) != null) {
            f9 = ((View)object).getAlpha();
        } else {
            f9 = 0.0f;
            object = null;
        }
        return f9;
    }

    private final int Y0() {
        int n8;
        Object object = this.getParentFragment();
        int n9 = object instanceof HomeFragment;
        if (n9 != 0) {
            n8 = this.h0();
        } else {
            n8 = object instanceof BottomOpFragment;
            if (n8 != 0) {
                object = this.getParentFragment();
                String string2 = "null cannot be cast to non-null type com.transsion.home.fragment.bottom.BottomOpFragment";
                Intrinsics.f(object, string2);
                object = (BottomOpFragment)object;
                n8 = ((BottomOpFragment)object).c0();
            } else {
                object = this.getActivity();
                n8 = object instanceof OperateActivity;
                if (n8 != 0) {
                    object = this.requireContext();
                    n9 = R$color.bg_02;
                    n8 = androidx.core.content.b.getColor((Context)object, n9);
                    Object object2 = (gl.y)this.getMViewBinding();
                    if (object2 != null && (object2 = ((gl.y)object2).b) != null) {
                        ((View)object2).setBackgroundColor(n8);
                    }
                    object = this.getActivity();
                    object2 = "null cannot be cast to non-null type com.transsion.home.activity.OperateActivity";
                    Intrinsics.f(object, (String)object2);
                    object = (OperateActivity)object;
                    n8 = ((OperateActivity)object).e0();
                } else {
                    object = (gl.y)this.getMViewBinding();
                    if (object != null && (object = ((gl.y)object).b) != null) {
                        c.h((View)object);
                    }
                    n8 = 1;
                }
            }
        }
        return n8;
    }

    private final HomePreferencesViewModel Z0() {
        return (HomePreferencesViewModel)this.i.getValue();
    }

    private static final Unit a1(NoNetworkBigView noNetworkBigView, SubTabFragment subTabFragment) {
        c.g(noNetworkBigView);
        subTabFragment.t1();
        com.tn.lib.view.r.b(subTabFragment.getPageName());
        return Unit.a;
    }

    private static final Unit b1(SubTabFragment subTabFragment) {
        com.tn.lib.view.r.c(subTabFragment.getPageName());
        return Unit.a;
    }

    private static final HomePreferencesViewModel d1(SubTabFragment fragment) {
        fragment = fragment.requireParentFragment();
        Intrinsics.g(fragment, "requireParentFragment(...)");
        v0 v02 = new v0(fragment);
        return (HomePreferencesViewModel)v02.a(HomePreferencesViewModel.class);
    }

    private static final Unit e1(SubTabFragment subTabFragment, SubOperateData object) {
        boolean bl;
        Object object2 = (gl.y)subTabFragment.getMViewBinding();
        boolean bl2 = true;
        if (object2 != null && (object2 = ((gl.y)object2).f) != null) {
            ((SwipeRefreshLayout)object2).setEnabled(bl2);
        }
        if ((object2 = subTabFragment.h) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((f)object2).z(bl2);
        }
        if (object == null || (object2 = ((SubOperateData)object).getItems()) == null || (object2 = CollectionsKt.U0((Collection)object2)) == null) {
            object2 = new ArrayList();
        }
        bl2 = false;
        String string2 = null;
        if (object != null) {
            object = ((SubOperateData)object).getOps();
        } else {
            bl = false;
            object = null;
        }
        rl.h.c(object2, (String)object);
        object = subTabFragment.d0();
        Object object3 = subTabFragment.Z0();
        HomePreferencesUiHelperKt.f((String)object, (HomePreferencesViewModel)object3, object2);
        object = subTabFragment.h;
        if (object != null) {
            object3 = object2;
            object3 = (Collection)object2;
            ((SubTabAdapter)object).n1((Collection)object3);
        }
        subTabFragment.p1();
        object = PostItemType.BANNER.getValue();
        object3 = null;
        object2 = (OperateItem)CollectionsKt.l0(object2, 0);
        if (object2 != null) {
            string2 = ((OperateItem)object2).getType();
        }
        subTabFragment.j = bl = Intrinsics.c(object, string2);
        bl = subTabFragment.n;
        if (bl) {
            subTabFragment.U0();
            subTabFragment.n = false;
        }
        return Unit.a;
    }

    private static final Unit f1(SubTabFragment object, Function1 function1, SubOperateData subOperateData) {
        int n8;
        Object object2;
        ((SubTabFragment)object).hideLoading();
        boolean bl = false;
        Object object3 = null;
        if (subOperateData != null && (object2 = subOperateData.getItems()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 <= 0) {
            ((SubTabFragment)object).B1();
            return Unit.a;
        }
        object2 = ((BaseFragment)object).getLogViewConfig();
        boolean bl2 = true;
        if (object2 != null && (n8 = (int)(((hj.b)object2).i() ? 1 : 0)) == 0) {
            bl = bl2;
        }
        if (bl) {
            object3 = ((BaseFragment)object).getLogViewConfig();
            if (object3 != null) {
                ((hj.b)object3).k(bl2);
            }
            if ((object3 = ((BaseFragment)object).getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
                long l8 = System.currentTimeMillis();
                long l9 = ((SubTabFragment)object).o;
                object = String.valueOf(l8 -= l9);
                object2 = "load_duration";
                object = (String)((HashMap)object3).put(object2, object);
            }
        }
        function1.invoke(subOperateData);
        return Unit.a;
    }

    private static final Unit g1(SubTabFragment subTabFragment, Function1 function1, SubOperateData subOperateData) {
        int n8;
        List list2;
        subTabFragment.hideLoading();
        if (subOperateData != null && (list2 = subOperateData.getItems()) != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        if (n8 > 0) {
            subTabFragment.n0();
            function1.invoke(subOperateData);
        }
        return Unit.a;
    }

    private final View getNoNetworkView() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object);
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        noNetworkBigView.setLayoutParams((ViewGroup.LayoutParams)object);
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, null, 2, null);
        object = new i0(noNetworkBigView, this);
        noNetworkBigView.retry((Function0)object);
        object = new k0(this);
        noNetworkBigView.goToSetting((Function0)object);
        com.tn.lib.view.r.a(this.getPageName());
        this.p = noNetworkBigView;
        Intrinsics.e(noNetworkBigView);
        return noNetworkBigView;
    }

    private static final Unit h1(SubTabFragment object, TrendingRespData object2) {
        int n8;
        Object object3;
        Object object4 = null;
        if (object2 != null && (object3 = ((TrendingRespData)object2).getItems()) != null) {
            n8 = object3.size();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (n8 > 0) {
            object4 = ((SubTabFragment)object).h;
            if (object4 != null) {
                object2 = object2 != null && (object2 = ((TrendingRespData)object2).getTransferData()) != null ? (Collection)object2 : new ArrayList();
                ((BaseQuickAdapter)object4).q((Collection)object2);
            }
            if ((object2 = (gl.y)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((gl.y)object2).b()) != null) {
                object4 = new f0((SubTabFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed((Runnable)object4, l8);
            }
        } else {
            int n9;
            if (object2 != null && (object2 = ((TrendingRespData)object2).getPager()) != null) {
                object2 = ((Pager)object2).getHasMore();
                object3 = Boolean.FALSE;
                n9 = Intrinsics.c(object2, object3);
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n9 != 0) {
                object = ((SubTabFragment)object).h;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    n9 = 1;
                    n8 = 0;
                    object3 = null;
                    r6.f.u((f)object, false, n9, null);
                }
            } else {
                object = ((SubTabFragment)object).h;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).v();
                }
            }
        }
        return Unit.a;
    }

    private static final void i1(SubTabFragment object) {
        object = ((SubTabFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).s();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void j1() {
        SubTabAdapter subTabAdapter;
        int n8;
        r0 r02 = new r0(this);
        Object object = this.getActivity();
        int n9 = 1;
        if (object != null && (n8 = (int)(b.a((Context)object) ? 1 : 0)) == n9) {
            int n10;
            n8 = com.blankj.utilcode.util.y.e();
            if (n8 > (n10 = com.blankj.utilcode.util.y.c())) {
                n8 = 4;
                float f9 = 5.6E-45f;
            } else {
                n8 = 3;
                float f10 = 4.2E-45f;
            }
        } else {
            n8 = 2;
            float f11 = 2.8E-45f;
        }
        int n11 = n8;
        Object object2 = new ArrayList();
        Object object3 = this.s;
        int n12 = this.e0();
        object = this.getActivity();
        Object object4 = "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload";
        Intrinsics.f(object, (String)object4);
        Object object5 = ((a)object).d();
        object = this.getActivity();
        int n13 = object != null && (n8 = (int)(b.a((Context)object) ? 1 : 0)) == n9 ? n9 : 0;
        boolean bl = this.q;
        object = subTabAdapter;
        object4 = this;
        this.h = subTabAdapter = new SubTabAdapter((List)object2, (Function1)object3, this, n12, (com.transsion.home.preload.b)object5, r02, n13 != 0, n11, bl);
        n8 = this.q ? 1 : 0;
        if (n8 == 0 && ((object = this.getActivity()) == null || (n8 = (int)(b.a((Context)object) ? 1 : 0)) != n9)) {
            object2 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object2, n9, false);
        } else {
            object2 = this.requireContext();
            object = new NpaGridLayoutManager((Context)object2, n11);
            object2 = new SubTabFragment$c(this, n11);
            ((GridLayoutManager$c)object2).i(n9 != 0);
            ((GridLayoutManager)object).d0((GridLayoutManager$c)object2);
        }
        object2 = (gl.y)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.y)object2).e) != null) {
            object3 = this.h;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            ((LinearLayoutManager)object).setInitialPrefetchItemCount(6);
            object3 = null;
            ((RecyclerView)object2).setItemAnimator(null);
            boolean bl2 = this.q;
            if (bl2) {
                int n14 = com.blankj.utilcode.util.a0.a(16.0f);
                object3 = new h(n14, n11);
                float f12 = 8.0f;
                n14 = com.blankj.utilcode.util.a0.a(f12);
                ((h)object3).d(n14);
                ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
            } else {
                int n15 = com.blankj.utilcode.util.a0.a(12.0f);
                object3 = new h(n15, n9);
                float f13 = 6.0f;
                n15 = com.blankj.utilcode.util.a0.a(f13);
                ((h)object3).d(n15);
                ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
            }
        }
        if ((object2 = this.h) != null && (object2 = ((SubTabAdapter)object2).T1()) != null) {
            object3 = this.Z0();
            object4 = this.h;
            Intrinsics.e(object4);
            n12 = this.e0();
            object5 = this.d0();
            if (object5 == null) {
                object5 = "";
            }
            HomePreferencesUiHelperKt.j((e)object2, (HomePreferencesViewModel)object3, (BaseProviderMultiAdapter)object4, n12, (String)object5);
        }
        if ((object2 = (gl.y)this.getMViewBinding()) != null && (object2 = ((gl.y)object2).e) != null) {
            object3 = this.Z0();
            object4 = new s0(this);
            HomePreferencesUiHelperKt.h(this, (RecyclerView)object2, (RecyclerView$m)object, (HomePreferencesViewModel)object3, (Function0)object4);
        }
        if ((object = this.h) != null) {
            ((BaseQuickAdapter)object).h0().z(n9 != 0);
            ((BaseQuickAdapter)object).h0().z(n9 != 0);
            ((BaseQuickAdapter)object).h0().y(n9 != 0);
            object2 = ((BaseQuickAdapter)object).h0();
            object3 = new t0(this);
            ((f)object2).D((p6.f)object3);
            object2 = new SubTabFragment$b();
            ((BaseQuickAdapter)object).R0((DiffUtil$e)object2);
        }
    }

    private static final int k1(SubTabFragment object) {
        int n8;
        object = ((SubTabFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    private static final void l1(SubTabFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            object2 = ((SubTabFragment)object).g;
            if (object2 != null) {
                int n8 = ((BaseHomeSubFragment)object).e0();
                object = ((BaseHomeSubFragment)object).d0();
                ((SubTabViewModel)object2).t(n8, (String)object, false);
            }
        } else {
            object2 = uh.b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object2).d(n9);
            object2 = (gl.y)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((gl.y)object2).e) != null) {
                d0 d02 = new d0((SubTabFragment)object);
                long l8 = 500L;
                ((View)object2).postDelayed(d02, l8);
            }
        }
    }

    private final void m0() {
        String string2;
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof HomeFragment;
        fragment = bl ? (HomeFragment)fragment : null;
        if ((fragment == null || (string2 = ((HomeFragment)fragment).J0()) == null) && (string2 = this.d0()) == null) {
            string2 = "";
        }
        if (fragment != null) {
            boolean bl2 = true;
            ((HomeFragment)fragment).b1(string2, bl2);
        }
    }

    private static final void m1(SubTabFragment object) {
        object = ((SubTabFragment)object).h;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final Unit n1(SubTabFragment object, int n8) {
        int n9;
        Object object2 = ((BaseFragment)object).getLogViewConfig();
        String string2 = "scrollPosition";
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null && (object2 = (String)((HashMap)object2).get(string2)) != null && (object2 = StringsKt.v((String)object2)) != null) {
            n9 = (Integer)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        object = ((BaseFragment)object).getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            n8 = RangesKt.f(n9, n8);
            String string3 = String.valueOf(n8);
            object.put(string2, string3);
        }
        return Unit.a;
    }

    private static final void o1(SubTabFragment subTabFragment) {
        subTabFragment.c0();
    }

    private final void p1() {
        Boolean bl;
        boolean bl2;
        Object object = new Object[]{};
        object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object);
        c0 c02 = null;
        if (object != null) {
            bl2 = object.c();
            bl = bl2;
        } else {
            bl2 = false;
            bl = null;
        }
        Boolean bl3 = Boolean.FALSE;
        bl2 = Intrinsics.c(bl, bl3);
        if (bl2) {
            this.s1(null);
        } else if (object != null) {
            c02 = new c0((IMemberApi)object, this);
            object.m(c02);
        }
    }

    private static final Unit q1(IMemberApi object, SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        boolean bl = object.F(memberRemindData);
        if (bl && (object = (gl.y)subTabFragment.getMViewBinding()) != null && (object = ((gl.y)object).e) != null) {
            l0 l02 = new l0(subTabFragment, memberRemindData);
            ((View)object).post(l02);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(SubTabFragment subTabFragment) {
        return SubTabFragment.W0(subTabFragment);
    }

    private static final void r1(SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        FragmentActivity fragmentActivity = subTabFragment.getActivity();
        if (fragmentActivity != null) {
            boolean bl = fragmentActivity.isDestroyed();
            if (bl || (bl = fragmentActivity.isFinishing())) {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                subTabFragment.s1(memberRemindData);
            }
        }
    }

    public static /* synthetic */ void s0(SubTabFragment subTabFragment) {
        SubTabFragment.o1(subTabFragment);
    }

    private final void s1(MemberRemindData memberRemindData) {
        int n8;
        int n9;
        OperateItem operateItem;
        SubTabFragment subTabFragment = this;
        Object object = operateItem;
        Object object2 = PostItemType.MEMBER_BANNER.getValue();
        int n10 = 2130706429;
        int n11 = 0;
        Object object3 = null;
        OperateItem operateItem2 = operateItem;
        operateItem = null;
        ((OperateItem)object)(null, (String)object2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, memberRemindData, null, null, null, null, null, null, n10, null);
        object = this.h;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n11 = object.size()) >= (n8 = 6)) {
            object = subTabFragment.h;
            if (object != null) {
                n11 = 5;
                object2 = operateItem2;
                ((BaseQuickAdapter)object).n(n11, operateItem2);
            }
        } else {
            object2 = operateItem2;
            if (object != null) {
                object3 = object;
                object3 = (Collection)object;
                n11 = object3.isEmpty() ? 1 : 0;
                if (n11 == 0 && (object3 = subTabFragment.h) != null) {
                    n9 = object.size();
                    ((BaseQuickAdapter)object3).n(n9, operateItem2);
                }
            }
        }
    }

    public static /* synthetic */ Unit t0(SubTabFragment subTabFragment, Function1 function1) {
        return SubTabFragment.u1(subTabFragment, function1);
    }

    private final void t1() {
        this.startLoading();
        String string2 = ak.o.a.e();
        SubTabViewModel subTabViewModel = this.g;
        if (subTabViewModel != null) {
            int n8 = this.e0();
            subTabViewModel.n(n8, false, string2);
        }
    }

    public static /* synthetic */ HomePreferencesViewModel u0(SubTabFragment subTabFragment) {
        return SubTabFragment.d1(subTabFragment);
    }

    private static final Unit u1(SubTabFragment object, Function1 stringArray) {
        String string2 = "callback";
        Intrinsics.h(stringArray, string2);
        ((SubTabFragment)object).l = stringArray;
        object = ((SubTabFragment)object).m;
        if (object != null) {
            string2 = "android.permission.WRITE_CALENDAR";
            stringArray = new String[]{"android.permission.READ_CALENDAR", string2};
            ((androidx.activity.result.b)object).a(stringArray);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit v0() {
        return SubTabFragment.y1();
    }

    private final void v1() {
        SubTabFragment$e subTabFragment$e = new SubTabFragment$e(this);
        this.setNetListener(subTabFragment$e);
    }

    public static /* synthetic */ void w0(SubTabFragment subTabFragment) {
        SubTabFragment.l1(subTabFragment);
    }

    private static final void w1(SubTabFragment subTabFragment, Map object) {
        Object object2;
        boolean bl;
        Intrinsics.h(object, "permissions");
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = bl = true;
        object = object.entrySet().iterator();
        while (bl = object.hasNext()) {
            object2 = (Boolean)((Map.Entry)object.next()).getValue();
            bl = (Boolean)object2;
            if (bl) continue;
            bl = false;
            object2 = null;
            ref$BooleanRef.element = false;
        }
        object = (gl.y)subTabFragment.getMViewBinding();
        if (object != null && (object = ((gl.y)object).e) != null) {
            object2 = new g0(subTabFragment, ref$BooleanRef);
            ((View)object).post((Runnable)object2);
        }
    }

    public static /* synthetic */ Unit x0(NoNetworkBigView noNetworkBigView, SubTabFragment subTabFragment) {
        return SubTabFragment.a1(noNetworkBigView, subTabFragment);
    }

    private static final void x1(SubTabFragment object, Ref$BooleanRef serializable) {
        object = ((SubTabFragment)object).l;
        if (object != null) {
            boolean bl = serializable.element;
            serializable = Boolean.valueOf(bl);
            object.invoke(serializable);
        }
    }

    public static /* synthetic */ Unit y0(SubTabFragment subTabFragment, Function1 function1, SubOperateData subOperateData) {
        return SubTabFragment.g1(subTabFragment, function1, subOperateData);
    }

    private static final Unit y1() {
        return Unit.a;
    }

    public static /* synthetic */ Unit z0(SubTabFragment subTabFragment, SubOperateData subOperateData) {
        return SubTabFragment.e1(subTabFragment, subOperateData);
    }

    private static final Unit z1() {
        return Unit.a;
    }

    public void c0() {
        String string2 = ak.o.a.e();
        SubTabViewModel subTabViewModel = this.g;
        if (subTabViewModel != null) {
            int n8 = this.e0();
            boolean bl = true;
            subTabViewModel.n(n8, bl, string2);
        }
        this.m0();
    }

    public gl.y c1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.y.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public RecyclerView f0() {
        Object object = (gl.y)this.getMViewBinding();
        object = object != null ? ((gl.y)object).e : null;
        return object;
    }

    public String g0() {
        boolean bl = this.q;
        String string2 = bl ? "HomeFragmentListGrid2TemplateAd" : "HomeFragmentListLinearTemplateAd";
        return string2;
    }

    public final String getPageName() {
        SubTabFragment$a subTabFragment$a = u;
        int n8 = this.e0();
        return subTabFragment$a.a(n8);
    }

    public void hideLoading() {
        boolean bl;
        boolean bl2;
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).f) != null && (bl2 = ((SwipeRefreshLayout)object).isRefreshing()) == (bl = true)) {
            object = (gl.y)this.getMViewBinding();
            if (object != null && (object = ((gl.y)object).f) != null) {
                bl = false;
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
        } else {
            object = (gl.y)this.getMViewBinding();
            if (object != null && (object = ((gl.y)object).c) != null && (object = ((gl.m0)object).h) != null) {
                c.g((View)object);
            }
        }
    }

    public void initData(View object, Bundle object2) {
        Object object3;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = this.h;
        if (object != null) {
            object2 = this.Z0();
            HomePreferencesUiHelperKt.o(this, (HomePreferencesViewModel)object2, (BaseProviderMultiAdapter)object);
        }
        object = new y(this);
        object2 = this.g;
        if (object2 != null && (object2 = ((SubTabViewModel)object2).p()) != null) {
            object3 = new j0(this, (Function1)object);
            SubTabFragment$f subTabFragment$f = new SubTabFragment$f((Function1)object3);
            ((LiveData)object2).j(this, subTabFragment$f);
        }
        if ((object2 = this.g) != null && (object2 = ((SubTabViewModel)object2).q()) != null) {
            object3 = new m0(this, (Function1)object);
            object = new SubTabFragment$f((Function1)object3);
            ((LiveData)object2).j(this, (androidx.lifecycle.c0)object);
        }
        if ((object = this.g) != null && (object = ((SubTabViewModel)object).s()) != null) {
            object2 = new n0(this);
            object3 = new SubTabFragment$f((Function1)object2);
            ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        int n9;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, (Bundle)object2);
        object = new v0(this);
        object2 = SubTabViewModel.class;
        this.g = object = (SubTabViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            n9 = this.q;
            ((SubTabViewModel)object).w(n9 != 0);
        }
        this.k = n8 = this.Y0();
        object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).b) != null && (object = ((View)object).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object).height = n9 = this.k;
        }
        if ((object = (gl.y)this.getMViewBinding()) != null && (object = ((gl.y)object).f) != null) {
            object2 = new o0(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        SubTabFragment subTabFragment = this;
        int n9 = n8;
        Object object = biddingNativeManager;
        Object object2 = "wrapperNativeManager";
        Intrinsics.h(biddingNativeManager, (String)object2);
        if (biddingNativeManager != null) {
            int n10;
            if (n8 < 0) {
                return;
            }
            int n11 = -1 >>> 1;
            object2 = new OperateItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n11, null);
            ((OperateItem)object2).setNonAdDelegate(biddingNativeManager);
            object = PostItemType.TRENDING_NATIVE_AD.getValue();
            ((OperateItem)object2).setType((String)object);
            object = this.h;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            if (n9 >= 0 && n9 <= n10) {
                object = subTabFragment.h;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object2);
                }
            } else {
                SubTabAdapter subTabAdapter = subTabFragment.h;
                if (subTabAdapter != null) {
                    subTabAdapter.p(object2);
                }
            }
        }
    }

    public void lazyLoadData() {
        long l8;
        int n8 = this.r;
        if (n8 == 0) {
            this.r = n8 = 1;
            this.j1();
            this.v1();
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string2 = "SubTabFragment";
            String string3 = "lazyLoadData() --> View\u5ef6\u8fdf\u521d\u59cb\u5316\u5b8c\u6210";
            a$a.f(a$a, string2, string3, false, n9, null);
        }
        this.o = l8 = System.currentTimeMillis();
        Object object = this.h;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 <= 0) {
            this.t1();
        }
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle bundle) {
        Object object = new f.h();
        b0 b02 = new b0(this);
        this.m = object = this.registerForActivityResult((f.a)object, b02);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        boolean bl;
        Object object;
        Object object2 = (gl.y)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.y)object2).f) != null) {
            ((SwipeRefreshLayout)object2).setOnRefreshListener(null);
        }
        if ((object2 = (gl.y)this.getMViewBinding()) != null && (object2 = ((gl.y)object2).e) != null) {
            object = this.t;
            ((RecyclerView)object2).removeOnScrollListener((RecyclerView$r)object);
        }
        if ((object2 = this.h) != null) {
            ((SubTabAdapter)object2).V1(null);
        }
        if ((object2 = (gl.y)this.getMViewBinding()) != null && (object2 = ((gl.y)object2).e) != null) {
            ((RecyclerView)object2).setAdapter(null);
        }
        if ((object2 = (bl = (object2 = this.p) instanceof NoNetworkBigView) ? (NoNetworkBigView)object2 : null) != null) {
            object = new z();
            ((NoNetworkBigView)object2).retry((Function0)object);
            object = new a0();
            ((NoNetworkBigView)object2).goToSetting((Function0)object);
        }
        this.p = null;
        super.onDestroyView();
    }

    public void onResume() {
        CharSequence charSequence;
        int n8;
        super.onResume();
        Object object = this.h;
        boolean bl = false;
        Object object2 = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 <= 0) {
            object = this.p;
            if (object != null && (n8 = ((View)object).getVisibility()) == 0) {
                bl = true;
            }
            if (bl && (n8 = (int)(((m)(object = nh.m.a)).e() ? 1 : 0)) != 0) {
                object2 = lg.a.a;
                object = this.p;
                if (object != null) {
                    n8 = ((View)object).getVisibility();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("loaddata on resume = ");
                ((StringBuilder)charSequence).append(object);
                object = "  ";
                ((StringBuilder)charSequence).append((String)object);
                ((StringBuilder)charSequence).append(this);
                String string2 = ((StringBuilder)charSequence).toString();
                int n9 = 4;
                charSequence = "SubTabFragment";
                a$a.f((a$a)object2, (String)charSequence, string2, false, n9, null);
                this.t1();
            }
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "scrollPosition";
            charSequence = "0";
            object.put(object2, charSequence);
        }
    }

    public void p0() {
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).e) != null) {
            ((RecyclerView)object).smoothScrollToPosition(0);
        }
    }

    public void startLoading() {
        Object object = (gl.y)this.getMViewBinding();
        if (object != null && (object = ((gl.y)object).c) != null && (object = ((gl.m0)object).h) != null) {
            c.k((View)object);
        }
    }
}

