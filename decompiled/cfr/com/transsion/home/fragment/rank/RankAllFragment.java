/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.t;
import androidx.compose.foundation.lazy.u;
import androidx.compose.runtime.i$a;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.k;
import androidx.compose.runtime.r2;
import androidx.compose.runtime.v1;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.r;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$string;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.fragment.rank.RankAllFragment$a;
import com.transsion.home.fragment.rank.RankAllFragment$b;
import com.transsion.home.fragment.rank.RankAllFragment$c;
import com.transsion.home.fragment.rank.RankAllFragment$d;
import com.transsion.home.fragment.rank.RankAllFragment$e;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.home.fragment.rank.a;
import com.transsion.home.fragment.rank.b;
import com.transsion.home.fragment.rank.c;
import com.transsion.home.fragment.rank.d;
import com.transsion.home.fragment.rank.e;
import com.transsion.home.fragment.rank.f;
import com.transsion.home.fragment.rank.g;
import com.transsion.home.fragment.rank.h;
import com.transsion.home.viewmodel.RankAllViewModel;
import hj.i;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class RankAllFragment
extends BaseFragment {
    public static final RankAllFragment$a g;
    public static final int h;
    private RankAllViewModel a;
    private RankListFragment b;
    private boolean c;
    private View d;
    private int e;
    private String f;

    static {
        RankAllFragment$a rankAllFragment$a;
        g = rankAllFragment$a = new RankAllFragment$a(null);
        h = 8;
    }

    private static final void A0(RankAllFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private static final Unit B0(RankAllFragment object, RankAllData rankAllData) {
        Object object2;
        int n8 = ((RankAllFragment)object).c;
        if (n8 != 0) {
            object2 = ((RankAllFragment)object).b;
            if (object2 != null) {
                ((RankListFragment)object2).hideLoading();
            }
        } else {
            ((RankAllFragment)object).hideLoading();
        }
        if (rankAllData != null && (object2 = rankAllData.getSubjects()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 <= 0) {
            ((RankAllFragment)object).E0();
            return Unit.a;
        }
        n8 = ((RankAllFragment)object).c ? 1 : 0;
        boolean bl = true;
        if (n8 == 0) {
            object2 = (gl.u)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((gl.u)object2).b) != null) {
                Function2 function2 = new RankAllFragment$c((RankAllFragment)object, rankAllData);
                int n9 = 45154986;
                function2 = androidx.compose.runtime.internal.b.b(n9, bl, function2);
                ((ComposeView)object2).setContent(function2);
            }
            ((RankAllFragment)object).c = bl;
        }
        if ((object2 = ((RankAllFragment)object).b) != null) {
            ((RankListFragment)object2).k0(rankAllData);
        }
        if ((object = ((BaseFragment)object).getLogViewConfig()) != null) {
            ((hj.b)object).k(bl);
        }
        return Unit.a;
    }

    private final void C0() {
        RankAllFragment$d rankAllFragment$d = new RankAllFragment$d(this);
        this.setNetListener(rankAllFragment$d);
    }

    private final void D0(CategoryType object, int n8) {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string2 = "event_type";
        String string3 = "category_click";
        linkedHashMap.put(string2, string3);
        if (object == null || (object = ((CategoryType)object).getType()) == null) {
            object = "";
        }
        linkedHashMap.put("category", object);
        String string4 = String.valueOf(n8);
        linkedHashMap.put("position", string4);
        object = i.a;
        string4 = this.getPageName();
        ((i)object).p(string4, linkedHashMap);
    }

    private final void E0() {
        Object object = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object);
        object = new e(this);
        handler.postDelayed((Runnable)object, 200L);
    }

    private static final void F0(RankAllFragment rankAllFragment) {
        Object object;
        boolean bl = rankAllFragment.isDetached();
        if (!bl && (bl = rankAllFragment.isAdded()) && (object = rankAllFragment.getContext()) != null) {
            object = m.a;
            bl = ((m)object).e();
            object = bl ? rankAllFragment.v0() : rankAllFragment.getNoNetworkView();
            boolean bl2 = rankAllFragment.c;
            if (bl2) {
                RankListFragment rankListFragment = rankAllFragment.b;
                if (rankListFragment != null) {
                    rankListFragment.j0((View)object);
                }
            } else {
                Object object2 = (gl.u)rankAllFragment.getMViewBinding();
                if (object2 != null && (object2 = ((gl.u)object2).c) != null) {
                    ((ViewGroup)object2).removeAllViews();
                    ((ViewGroup)object2).addView((View)object);
                    ((View)object2).setVisibility(0);
                }
            }
            rankAllFragment.d = object;
        }
    }

    public static /* synthetic */ Unit a0(RankAllFragment rankAllFragment, List list2, String string2, int n8, androidx.compose.runtime.i i8, int n9) {
        return RankAllFragment.m0(rankAllFragment, list2, string2, n8, i8, n9);
    }

    public static /* synthetic */ Unit b0(RankAllFragment rankAllFragment) {
        return RankAllFragment.w0(rankAllFragment);
    }

    public static /* synthetic */ void c0(RankAllFragment rankAllFragment) {
        RankAllFragment.F0(rankAllFragment);
    }

    public static /* synthetic */ Unit d0(RankAllFragment rankAllFragment, RankAllData rankAllData) {
        return RankAllFragment.B0(rankAllFragment, rankAllData);
    }

    public static /* synthetic */ void e0(RankAllFragment rankAllFragment, View view) {
        RankAllFragment.A0(rankAllFragment, view);
    }

    public static /* synthetic */ Unit f0(NoNetworkBigView noNetworkBigView, RankAllFragment rankAllFragment) {
        return RankAllFragment.x0(noNetworkBigView, rankAllFragment);
    }

    public static /* synthetic */ Unit g0(RankAllFragment rankAllFragment) {
        return RankAllFragment.y0(rankAllFragment);
    }

    private final View getNoNetworkView() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object);
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        noNetworkBigView.setLayoutParams((ViewGroup.LayoutParams)object);
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, null, 2, null);
        object = new f(noNetworkBigView, this);
        noNetworkBigView.retry((Function0)object);
        object = new g(this);
        noNetworkBigView.goToSetting((Function0)object);
        r.a(this.getPageName());
        return noNetworkBigView;
    }

    private final String getPageName() {
        return "rank_all_page";
    }

    public static /* synthetic */ Unit h0(List list2, RankAllFragment rankAllFragment, i1 i12, u u8) {
        return RankAllFragment.l0(list2, rankAllFragment, i12, u8);
    }

    private static final String j0(i1 i12) {
        return (String)i12.getValue();
    }

    private static final void k0(i1 i12, String string2) {
        i12.setValue(string2);
    }

    private static final Unit l0(List object, RankAllFragment rankAllFragment, i1 i12, u u8) {
        boolean bl;
        Intrinsics.h(u8, "$this$LazyColumn");
        object = ((Iterable)object).iterator();
        int n8 = 0;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object2 = (CategoryType)object2;
            Object object3 = ((CategoryType)object2).getType();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(n8);
            String string2 = stringBuilder.toString();
            object3 = new RankAllFragment$b((CategoryType)object2, rankAllFragment, n8, i12);
            bl = true;
            androidx.compose.runtime.internal.a a9 = androidx.compose.runtime.internal.b.b(-1073765077, bl, object3);
            int n10 = 2;
            t.a(u8, string2, null, a9, n10, null);
            n8 = n9;
        }
        return Unit.a;
    }

    private static final Unit m0(RankAllFragment rankAllFragment, List list2, String string2, int n8, androidx.compose.runtime.i i8, int n9) {
        n8 = v1.a(n8 | 1);
        rankAllFragment.i0(list2, string2, i8, n8);
        return Unit.a;
    }

    public static final /* synthetic */ String n0(i1 i12) {
        return RankAllFragment.j0(i12);
    }

    public static final /* synthetic */ void o0(i1 i12, String string2) {
        RankAllFragment.k0(i12, string2);
    }

    public static final /* synthetic */ RankListFragment p0(RankAllFragment rankAllFragment) {
        return rankAllFragment.b;
    }

    public static final /* synthetic */ View q0(RankAllFragment rankAllFragment) {
        return rankAllFragment.d;
    }

    public static final /* synthetic */ String r0(RankAllFragment rankAllFragment) {
        return rankAllFragment.f;
    }

    public static final /* synthetic */ int s0(RankAllFragment rankAllFragment) {
        return rankAllFragment.e;
    }

    public static final /* synthetic */ RankAllViewModel t0(RankAllFragment rankAllFragment) {
        return rankAllFragment.a;
    }

    public static final /* synthetic */ void u0(RankAllFragment rankAllFragment, CategoryType categoryType, int n8) {
        rankAllFragment.D0(categoryType, n8);
    }

    private final View v0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView;
        stateView.showData(3, 1, false, "", "");
        object = new h(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    private static final Unit w0(RankAllFragment rankAllFragment) {
        rankAllFragment.lazyLoadData();
        return Unit.a;
    }

    private static final Unit x0(NoNetworkBigView noNetworkBigView, RankAllFragment rankAllFragment) {
        jg.c.g(noNetworkBigView);
        rankAllFragment.lazyLoadData();
        r.b(rankAllFragment.getPageName());
        return Unit.a;
    }

    private static final Unit y0(RankAllFragment rankAllFragment) {
        r.c(rankAllFragment.getPageName());
        return Unit.a;
    }

    public void hideLoading() {
        Object object = (gl.u)this.getMViewBinding();
        if (object != null && (object = ((gl.u)object).d) != null) {
            jg.c.h((View)object);
        }
    }

    public final void i0(List list2, String string2, androidx.compose.runtime.i i8, int n8) {
        androidx.compose.runtime.i i9;
        int n9;
        RankAllFragment rankAllFragment = this;
        List list3 = list2;
        String string3 = string2;
        int n10 = n8;
        Object object = "items";
        Intrinsics.h(list2, (String)object);
        int n11 = -1793930920;
        Object object2 = i8;
        androidx.compose.runtime.i i10 = i8.g(n11);
        int n12 = n8 & 6;
        int n13 = 2;
        if (n12 == 0) {
            n12 = i10.A(list2) ? 1 : 0;
            n12 = n12 != 0 ? 4 : n13;
            n12 |= n10;
        } else {
            n12 = n8;
        }
        int n14 = n10 & 0x30;
        if (n14 == 0) {
            n14 = i10.O(string3) ? 1 : 0;
            n14 = n14 != 0 ? 32 : 16;
            n12 |= n14;
        }
        if ((n14 = n10 & 0x180) == 0) {
            n14 = i10.A(rankAllFragment) ? 1 : 0;
            n14 = n14 != 0 ? 256 : 128;
            n12 |= n14;
        }
        if ((n14 = n12 & 0x93) == (n9 = 146) && (n14 = (int)(i10.h() ? 1 : 0)) != 0) {
            i10.G();
            i9 = i10;
        } else {
            Object object3;
            n14 = k.H() ? 1 : 0;
            if (n14 != 0) {
                n14 = -1;
                object3 = "com.transsion.home.fragment.rank.RankAllFragment.SetRankCategoryUI (RankAllFragment.kt:276)";
                k.Q(n11, n12, n14, (String)object3);
            }
            n11 = 1849434622;
            i10.P(n11);
            object = i10.y();
            object2 = androidx.compose.runtime.i.a;
            Object object4 = ((i$a)object2).a();
            if (object == object4) {
                n11 = 0;
                object = r2.f(string3, null, n13, null);
                i10.p(object);
            }
            object = (i1)object;
            i10.K();
            androidx.compose.ui.f f9 = androidx.compose.ui.f.a;
            long l8 = i0.b.a(R$color.rank_all_category_background, i10, 0);
            int n15 = 2;
            f9 = BackgroundKt.b(f9, l8, null, n15, null);
            i10.P(-1746271574);
            n14 = i10.A(list3) ? 1 : 0;
            n9 = i10.A(rankAllFragment) ? 1 : 0;
            object3 = i10.y();
            if ((n14 |= n9) != 0 || object3 == (object2 = ((i$a)object2).a())) {
                object3 = new c(list3, rankAllFragment, (i1)object);
                i10.p(object3);
            }
            Object object5 = object3;
            object5 = (Function1)object3;
            i10.K();
            object = null;
            int n16 = 254;
            object2 = f9;
            n13 = 0;
            f9 = null;
            n14 = 0;
            object4 = null;
            n9 = 0;
            object3 = null;
            n15 = 0;
            androidx.compose.runtime.i i11 = i10;
            i9 = i10;
            i10 = null;
            LazyDslKt.a((androidx.compose.ui.f)object2, null, null, false, null, null, null, false, (Function1)object5, i11, 0, n16);
            n11 = k.H() ? 1 : 0;
            if (n11 != 0) {
                k.P();
            }
        }
        object = i9.j();
        if (object != null) {
            object2 = new d(rankAllFragment, list3, string3, n10);
            object.a((Function2)object2);
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        int n8;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (gl.u)this.getMViewBinding();
        if (object != null && (object = ((gl.u)object).e) != null) {
            object2 = new a(this);
            ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
            n8 = R$string.str_ranking;
            object2 = this.getString(n8);
            Intrinsics.g(object2, "getString(...)");
            ((TitleLayout)object).setTitleText((String)object2);
            object2 = oh.h.a;
            object3 = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            n8 = ((oh.h)object2).d((Context)object3);
            object3 = null;
            ((View)object).setPadding(0, n8, 0, 0);
        }
        if ((object = this.a) != null && (object = ((RankAllViewModel)object).j()) != null) {
            object2 = new b(this);
            object3 = new RankAllFragment$e((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        object = this.getChildFragmentManager();
        n8 = R$id.rank_all_category_item_fragment;
        object = ((FragmentManager)object).j0(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.home.fragment.rank.RankListFragment");
        this.b = object = (RankListFragment)object;
        this.C0();
    }

    public void lazyLoadData() {
        Object object;
        String string2;
        Object object2;
        int n8 = this.c;
        if (n8 != 0) {
            object2 = this.b;
            if (object2 != null) {
                ((RankListFragment)object2).startLoading();
            }
        } else {
            this.startLoading();
        }
        if ((object2 = this.getArguments()) != null) {
            string2 = "tabId";
            n8 = ((BaseBundle)object2).getInt(string2);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.e = n8;
        object2 = this.getArguments();
        string2 = null;
        if (object2 != null) {
            object = "rankingListId";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.f = object2;
        object2 = this.a;
        if (object2 != null) {
            object = this.getArguments();
            if (object != null) {
                string2 = ((BaseBundle)object).getString("category");
            }
            int n9 = this.e;
            String string3 = this.f;
            ((RankAllViewModel)object2).k(string2, n9, string3);
        }
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void startLoading() {
        Object object = (gl.u)this.getMViewBinding();
        if (object != null && (object = ((gl.u)object).d) != null) {
            jg.c.k((View)object);
        }
        if ((object = (gl.u)this.getMViewBinding()) != null && (object = ((gl.u)object).c) != null) {
            jg.c.g((View)object);
        }
    }

    public gl.u z0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        Object object2 = this.getActivity();
        if (object2 != null) {
            v0 v02 = new v0((y0)object2);
            this.a = object2 = (RankAllViewModel)v02.a(RankAllViewModel.class);
        }
        object = gl.u.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

