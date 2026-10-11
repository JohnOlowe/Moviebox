/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.v0$c;
import androidx.lifecycle.v0$d;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.postdetail.R$anim;
import com.transsion.postdetail.ui.adapter.c;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment$a;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment$b;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment$c;
import com.transsion.postdetail.ui.fragment.a1;
import com.transsion.postdetail.ui.fragment.b1;
import com.transsion.postdetail.ui.fragment.c1;
import com.transsion.postdetail.ui.fragment.y0;
import com.transsion.postdetail.ui.fragment.z0;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import ig.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;
import so.m;

public final class LocalVideoMiddleSeriesListFragment
extends BaseFragment {
    public static final LocalVideoMiddleSeriesListFragment$a i;
    private final String a;
    private final int b;
    private c c;
    private LocalVideoDetailViewModel d;
    private boolean e;
    private String f;
    private DownloadBean g;
    private Function2 h;

    static {
        LocalVideoMiddleSeriesListFragment$a localVideoMiddleSeriesListFragment$a;
        i = localVideoMiddleSeriesListFragment$a = new LocalVideoMiddleSeriesListFragment$a(null);
    }

    public LocalVideoMiddleSeriesListFragment() {
        int n8;
        this.a = "LocalVideoMiddleSeriesListFragment";
        this.b = n8 = a0.a(280.0f);
        this.e = true;
        this.f = "";
    }

    public static /* synthetic */ Unit a0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, DownloadBean downloadBean) {
        return LocalVideoMiddleSeriesListFragment.i0(localVideoMiddleSeriesListFragment, downloadBean);
    }

    public static /* synthetic */ Unit b0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, List list2) {
        return LocalVideoMiddleSeriesListFragment.h0(localVideoMiddleSeriesListFragment, list2);
    }

    public static /* synthetic */ void c0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        LocalVideoMiddleSeriesListFragment.g0(localVideoMiddleSeriesListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void d0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, View view) {
        LocalVideoMiddleSeriesListFragment.l0(localVideoMiddleSeriesListFragment, view);
    }

    public static /* synthetic */ Unit e0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, DownloadBean downloadBean) {
        return LocalVideoMiddleSeriesListFragment.j0(localVideoMiddleSeriesListFragment, downloadBean);
    }

    private static final void g0(LocalVideoMiddleSeriesListFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        Object object4 = com.transsion.baseui.util.c.a;
        int n9 = ((View)object3).getId();
        long l8 = 2000L;
        n9 = ((com.transsion.baseui.util.c)object4).a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object3 = ((BaseQuickAdapter)object2).getData();
        n9 = object3.isEmpty() ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object2 = ((BaseQuickAdapter)object2).getData().get(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
        object2 = (DownloadBean)object2;
        object4 = lg.a.a;
        String string2 = ((LocalVideoMiddleSeriesListFragment)object).a;
        object3 = ((LocalVideoMiddleSeriesListFragment)object).g;
        String string3 = null;
        if (object3 != null) {
            n9 = ((DownloadBean)object3).getEpse();
            object3 = n9;
        } else {
            n9 = 0;
            object3 = null;
        }
        Object object5 = ((LocalVideoMiddleSeriesListFragment)object).g;
        object5 = object5 != null ? ((DownloadBean)object5).getResourceId() : null;
        int n10 = ((DownloadBean)object2).getEpse();
        String string4 = ((DownloadBean)object2).getResourceId();
        StringBuilder stringBuilder = new StringBuilder();
        String string5 = "item click, current epse = ";
        stringBuilder.append(string5);
        stringBuilder.append(object3);
        object3 = ",resourceId=";
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object5);
        stringBuilder.append(",  click epse = ");
        stringBuilder.append(n10);
        stringBuilder.append((String)object3);
        stringBuilder.append(string4);
        object5 = stringBuilder.toString();
        int n11 = 4;
        stringBuilder = null;
        n10 = 0;
        a$a.f((a$a)object4, string2, (String)object5, false, n11, null);
        object3 = ((DownloadBean)object2).getResourceId();
        object4 = ((LocalVideoMiddleSeriesListFragment)object).g;
        if (object4 != null) {
            string3 = ((DownloadBean)object4).getResourceId();
        }
        if ((n9 = (int)(Intrinsics.c(object3, string3) ? 1 : 0)) != 0) {
            return;
        }
        n9 = ((DownloadBean)object2).getCanPlay() ? 1 : 0;
        if (n9 != 0) {
            ((LocalVideoMiddleSeriesListFragment)object).g = object2;
        }
        if ((object = ((LocalVideoMiddleSeriesListFragment)object).h) != null) {
            object3 = n8;
            object.invoke(object2, object3);
        }
    }

    private static final Unit h0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, List object) {
        Object object2;
        a$a a$a = lg.a.a;
        String string2 = localVideoMiddleSeriesListFragment.a;
        if (object != null) {
            int n8 = object.size();
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "2--fragment, on get series from local, size = ";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        a$a.f(a$a, string2, (String)object2, false, n9, null);
        localVideoMiddleSeriesListFragment.u0((List)object);
        object = localVideoMiddleSeriesListFragment.g;
        if (object != null) {
            localVideoMiddleSeriesListFragment.p0((DownloadBean)object);
        }
        return Unit.a;
    }

    private static final Unit i0(LocalVideoMiddleSeriesListFragment object, DownloadBean object2) {
        int n8 = 0;
        if (object2 != null) {
            ((DownloadBean)object2).setPlaying(false);
        }
        Iterator iterator = ((LocalVideoMiddleSeriesListFragment)object).c;
        int n9 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)iterator.next()).getResourceId();
                bl = Intrinsics.c(string3, string2 = object2 != null ? ((DownloadBean)object2).getResourceId() : null);
                if (bl) {
                    n9 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n9 >= 0) {
            object2 = ((LocalVideoMiddleSeriesListFragment)object).c;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n8 = object2.size();
            }
            if (n9 < n8 && (object = ((LocalVideoMiddleSeriesListFragment)object).c) != null) {
                object2 = Boolean.FALSE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n9, object2);
            }
        }
        return Unit.a;
    }

    private final void initAdapter() {
        Object object = new ArrayList();
        c c9 = new c((List)object, true);
        object = new c1(this);
        c9.w1((d)object);
        object = new LocalVideoMiddleSeriesListFragment$b();
        c9.R0((DiffUtil$e)object);
        this.c = c9;
    }

    private static final Unit j0(LocalVideoMiddleSeriesListFragment object, DownloadBean object2) {
        if (object2 != null) {
            boolean bl = true;
            ((DownloadBean)object2).setPlaying(bl);
        }
        Iterator iterator = ((LocalVideoMiddleSeriesListFragment)object).c;
        int n8 = -1;
        int n9 = 0;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)iterator.next()).getResourceId();
                bl = Intrinsics.c(string3, string2 = object2 != null ? ((DownloadBean)object2).getResourceId() : null);
                if (bl) {
                    n8 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n8 >= 0) {
            object2 = ((LocalVideoMiddleSeriesListFragment)object).c;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            }
            if (n8 < n9 && (object = ((LocalVideoMiddleSeriesListFragment)object).c) != null) {
                object2 = Boolean.TRUE;
                ((RecyclerView$Adapter)object).notifyItemChanged(n8, object2);
            }
        }
        return Unit.a;
    }

    private final void k0() {
        Object object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).c) != null) {
            float f9 = 4.0f;
            int n8 = a0.a(f9);
            Context context = ((View)object).getContext();
            int n9 = 3;
            Object object2 = new NpaGridLayoutManager(context, n9);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            int n10 = n8 * 2;
            object2 = new a(n10, n10, n8 *= n9, n8);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            c c9 = this.c;
            ((RecyclerView)object).setAdapter(c9);
        }
    }

    private static final void l0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, View view) {
        LocalVideoMiddleSeriesListFragment.o0(localVideoMiddleSeriesListFragment, false, 1, null);
    }

    public static /* synthetic */ void o0(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        localVideoMiddleSeriesListFragment.n0(bl);
    }

    private final void p0(DownloadBean object) {
        Iterator iterator = this.c;
        int n8 = -1;
        int n9 = 0;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                String string2;
                String string3 = ((DownloadBean)iterator.next()).getResourceId();
                bl = Intrinsics.c(string3, string2 = ((DownloadBean)object).getResourceId());
                if (bl) {
                    n8 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n8 > 0) {
            object = this.c;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n9 = object.size();
            }
            if (n8 < n9) {
                this.q0(n8);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q0(int n8) {
        Object object = lg.a.a;
        String string2 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("seriesScrollToPosition = ");
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        int n9 = 4;
        a$a.v((a$a)object, string2, string3, false, n9, null);
        if (n8 < 0) {
            return;
        }
        try {
            object = this.getMViewBinding();
            object = (m)object;
            if (object != null && (object = ((m)object).c) != null) {
                ((RecyclerView)object).scrollToPosition(n8);
            }
            object = this.getMViewBinding();
            object = (object = (m)object) != null && (object = ((m)object).c) != null ? ((RecyclerView)object).getLayoutManager() : null;
        }
        catch (Throwable throwable) {
            return;
        }
        int n10 = object instanceof GridLayoutManager;
        if (n10 == 0) return;
        {
            object = (GridLayoutManager)object;
            n10 = this.b;
            ((LinearLayoutManager)object).scrollToPositionWithOffset(n8, n10);
            return;
        }
    }

    private final void u0(List list2) {
        LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment;
        block13: {
            block12: {
                Object object;
                a$a a$a;
                ArrayList<a$a> arrayList;
                Object object2;
                int n8;
                int n9;
                Object object3;
                block11: {
                    localVideoMiddleSeriesListFragment = this;
                    object3 = this.c;
                    if (object3 == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null || (n9 = object3.isEmpty()) != (n8 = 1)) break block11;
                    object3 = this.c;
                    if (object3 != null) {
                        Collection collection = list2;
                        collection = list2;
                        ((BaseQuickAdapter)object3).n1(collection);
                    }
                    break block12;
                }
                object3 = localVideoMiddleSeriesListFragment.c;
                if (object3 == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null) {
                    object3 = CollectionsKt.l();
                }
                n8 = 0;
                Integer n10 = null;
                if (list2 != null) {
                    boolean bl;
                    object2 = list2;
                    object2 = list2;
                    arrayList = new ArrayList<a$a>();
                    object2 = object2.iterator();
                    while (bl = object2.hasNext()) {
                        a$a = object2.next();
                        object = a$a;
                        object = (DownloadBean)((Object)a$a);
                        boolean bl2 = object3.contains(object);
                        if (bl2) continue;
                        arrayList.add(a$a);
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || (n9 = arrayList.isEmpty()) != 0) break block13;
                object3 = localVideoMiddleSeriesListFragment.c;
                if (object3 != null) {
                    ((BaseQuickAdapter)object3).q(arrayList);
                }
                a$a = lg.a.a;
                object = localVideoMiddleSeriesListFragment.a;
                object3 = localVideoMiddleSeriesListFragment.c;
                if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                    n9 = object3.size();
                    n10 = n9;
                }
                object3 = new StringBuilder();
                object2 = "3--fragment, on get series from net, totalSize = ";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(n10);
                String string2 = ((StringBuilder)object3).toString();
                int n11 = 4;
                a$a.f(a$a, (String)object, string2, false, n11, null);
            }
            return;
        }
        a$a a$a = lg.a.a;
        String string3 = localVideoMiddleSeriesListFragment.a;
        a$a.f(a$a, string3, "\u5168\u90e8\u53bb\u91cd\u4e86~", false, 4, null);
    }

    public m f0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = m.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View callback, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(callback, (String)object2);
        super.initData((View)callback, (Bundle)object);
        callback = this.getActivity();
        if (callback != null) {
            LocalVideoMiddleSeriesListFragment$c localVideoMiddleSeriesListFragment$c;
            object2 = new v0$d();
            object = new v0((androidx.lifecycle.y0)((Object)callback), (v0$c)object2);
            object2 = LocalVideoDetailViewModel.class;
            this.d = object = (LocalVideoDetailViewModel)((v0)object).a((Class)object2);
            if (object != null && (object = ((LocalVideoDetailViewModel)object).i()) != null) {
                object2 = new y0(this);
                localVideoMiddleSeriesListFragment$c = new LocalVideoMiddleSeriesListFragment$c((Function1)object2);
                ((LiveData)object).j((u)((Object)callback), localVideoMiddleSeriesListFragment$c);
            }
            if ((object = this.d) != null && (object = ((LocalVideoDetailViewModel)object).f()) != null) {
                object2 = new z0(this);
                localVideoMiddleSeriesListFragment$c = new LocalVideoMiddleSeriesListFragment$c((Function1)object2);
                ((LiveData)object).j((u)((Object)callback), localVideoMiddleSeriesListFragment$c);
            }
            if ((object = this.d) != null && (object = ((LocalVideoDetailViewModel)object).e()) != null) {
                object2 = new a1(this);
                localVideoMiddleSeriesListFragment$c = new LocalVideoMiddleSeriesListFragment$c((Function1)object2);
                ((LiveData)object).j((u)((Object)callback), localVideoMiddleSeriesListFragment$c);
            }
        }
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        this.initAdapter();
        this.k0();
        object = (m)this.getMViewBinding();
        if (object != null && (object = ((m)object).b) != null) {
            object2 = new b1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void lazyLoadData() {
    }

    public final boolean m0() {
        return this.e;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void n0(boolean bl) {
        FragmentManager fragmentManager;
        boolean bl2 = this.e;
        if (bl2 && !bl) {
            return;
        }
        this.e = bl = true;
        try {
            fragmentManager = this.getParentFragmentManager();
        }
        catch (Throwable throwable) {
            return;
        }
        fragmentManager.g1();
        w w8 = fragmentManager.p();
        String string2 = "beginTransaction(...)";
        Intrinsics.g(w8, string2);
        w8.r(this);
        w8.j();
        Intrinsics.e(fragmentManager);
    }

    public Animation onCreateAnimation(int n8, boolean bl, int n9) {
        Object object;
        if (bl) {
            object = this.getActivity();
            int n10 = R$anim.enter_bottom_menu;
            object = AnimationUtils.loadAnimation((Context)object, n10);
        } else {
            object = this.getActivity();
            int n11 = R$anim.exit_bottom_menu;
            object = AnimationUtils.loadAnimation((Context)object, n11);
        }
        return object;
    }

    public final void r0(DownloadBean downloadBean, String string2) {
        Intrinsics.h(string2, "pageFrom");
        this.g = downloadBean;
        this.f = string2;
    }

    public final void s0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.h = function2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void t0(Fragment object, int n8) {
        String string2 = "fragment";
        Intrinsics.h(object, string2);
        boolean bl = this.e;
        if (!bl) {
            return;
        }
        bl = false;
        string2 = null;
        this.e = false;
        try {
            object = ((Fragment)object).getChildFragmentManager();
            string2 = "getChildFragmentManager(...)";
        }
        catch (Throwable throwable) {
            return;
        }
        Intrinsics.g(object, string2);
        object = ((FragmentManager)object).p();
        string2 = "beginTransaction()";
        Intrinsics.g(object, string2);
        string2 = "LocalVideoMiddleSeriesList";
        ((w)object).t(n8, this, string2);
        ((w)object).j();
    }
}

