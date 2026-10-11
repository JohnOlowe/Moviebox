/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import cn.n;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.activity.MovieDetailActivity$a;
import com.transsion.moviedetail.adapter.a;
import com.transsion.moviedetail.fragment.StarringFragment$a;
import com.transsion.moviedetail.fragment.StarringFragment$b;
import com.transsion.moviedetail.fragment.StarringFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.StarringFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.l1;
import com.transsion.moviedetail.fragment.m1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import ig.b;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p6.d;

public final class StarringFragment
extends BaseFragment {
    private final Lazy a;

    public StarringFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        StarringFragment$special$$inlined$activityViewModels$default$1 starringFragment$special$$inlined$activityViewModels$default$1 = new StarringFragment$special$$inlined$activityViewModels$default$1(this);
        StarringFragment$special$$inlined$activityViewModels$default$2 starringFragment$special$$inlined$activityViewModels$default$2 = new StarringFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, starringFragment$special$$inlined$activityViewModels$default$1, starringFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit a0(Fragment fragment, StarringFragment starringFragment, Pair pair) {
        return StarringFragment.e0(fragment, starringFragment, pair);
    }

    public static /* synthetic */ void b0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        StarringFragment.f0(baseQuickAdapter, view, n8);
    }

    private final MovieDetailViewModel c0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit e0(Fragment list2, StarringFragment starringFragment, Pair object) {
        boolean bl;
        Object object2 = MovieDetailActivity.t;
        Object object3 = new StringBuilder();
        String string2 = "movie_detail get movie detail data --> it = ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(list2);
        list2 = ((StringBuilder)object3).toString();
        ((MovieDetailActivity$a)object2).a((String)((Object)list2));
        list2 = object != null && (list2 = (Subject)((Pair)object).getSecond()) != null ? ((Subject)((Object)list2)).getStaffList() : null;
        object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            int n8;
            object = (n)starringFragment.getMViewBinding();
            if (object != null && (object = ((n)object).c) != null) {
                int n9 = list2.size();
                object3 = new StringBuilder();
                string2 = "(";
                ((StringBuilder)object3).append(string2);
                ((StringBuilder)object3).append(n9);
                ((StringBuilder)object3).append(")");
                object2 = ((StringBuilder)object3).toString();
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = (n)starringFragment.getMViewBinding()) != null && (object = ((n)object).b) != null) {
                object3 = starringFragment.getContext();
                n8 = 4;
                object2 = new NpaGridLayoutManager((Context)object3, n8);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            }
            if ((object = (n)starringFragment.getMViewBinding()) != null && (object = ((n)object).b) != null) {
                float f9 = 4.0f;
                n8 = a0.a(f9);
                int n10 = a0.a(f9);
                float f10 = 12.0f;
                int n11 = a0.a(f10);
                int n12 = a0.a(f10);
                object2 = new b(n8, n10, n11, n12);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            }
            object = new a(list2);
            list2 = new m1();
            ((BaseQuickAdapter)object).w1((d)((Object)list2));
            list2 = (n)starringFragment.getMViewBinding();
            if (list2 != null && (list2 = ((n)((Object)list2)).b) != null) {
                ((RecyclerView)((Object)list2)).setAdapter((RecyclerView$Adapter)object);
            }
            if ((list2 = (n)starringFragment.getMViewBinding()) != null && (list2 = ((n)((Object)list2)).b) != null && (list2 = ((View)((Object)list2)).getViewTreeObserver()) != null) {
                object = new StarringFragment$a(starringFragment);
                ((ViewTreeObserver)((Object)list2)).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final void f0(BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "v");
        Navigator navigator = TheRouter.c("/movie/staff");
        object = ((BaseQuickAdapter)object).getItem(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
        object = (Staff)object;
        object = navigator.J("staff", (Serializable)object);
        object2 = ((View)object2).getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    public n d0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
        Object object = this.getParentFragment();
        if (object != null) {
            LiveData liveData = this.c0().F();
            l1 l12 = new l1((Fragment)object, this);
            object = new StarringFragment$b(l12);
            liveData.j(this, (c0)object);
        }
    }
}

