/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import ak.m;
import ak.o;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.transfer.impl.entity.FileData;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import com.transsnet.downloader.fragment.ad.TopCardAdFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;
import com.transsnet.downloader.ugc.fragment.e;
import com.transsnet.downloader.ugc.fragment.f;
import com.transsnet.downloader.ugc.fragment.g;
import com.transsnet.downloader.ugc.fragment.h;
import com.transsnet.downloader.ugc.fragment.i;
import com.transsnet.downloader.ugc.fragment.j;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import hj.b;
import ik.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.o0;

public final class UGCDownloadManagerFragment
extends BaseFragment {
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private ORCommonNavigator e;
    private UGCDownloadManagerFragment$a f;
    private Fragment g;
    private Fragment h;
    private final List i;
    private int j;
    private long k;
    private boolean l;

    public UGCDownloadManagerFragment() {
        this.a = "UGCDownloadManager";
        ArrayList arrayList = Reflection.b(DownloadViewModel.class);
        Lambda lambda = new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$2(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), lambda, lambda2);
        this.b = arrayList;
        arrayList = Reflection.b(TransferReceivedViewModel.class);
        super(this);
        super(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), lambda, lambda2);
        this.c = arrayList;
        arrayList = Reflection.b(LocalFileViewModel.class);
        super(this);
        super(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), lambda, lambda2);
        this.d = arrayList;
        this.i = arrayList = new ArrayList();
        this.l = true;
    }

    /*
     * Unable to fully structure code
     */
    private final void A0() {
        block7: {
            var1_1 = (o0)this.getMViewBinding();
            if (var1_1 != null && (var1_1 = var1_1.h) != null) {
                var2_2 = var1_1.getCurrentItem();
            } else {
                var2_2 = 0;
                var1_1 = null;
            }
            var1_1 = CollectionsKt.l0(this.i, var2_2);
            var3_3 = Utils.a();
            var4_4 = R$string.str_downloading_title;
            var3_3 = var3_3.getString(var4_4);
            var2_2 = (int)Intrinsics.c(var1_1, var3_3);
            var3_3 = null;
            if (var2_2 != 0) ** GOTO lbl-1000
            var5_5 = this.getChildFragmentManager().y0();
            var6_6 = "getFragments(...)";
            Intrinsics.g(var5_5, (String)var6_6);
            var5_5 = ((Iterable)var5_5).iterator();
            while (var7_7 = var5_5.hasNext()) {
                var8_8 = var6_6 = var5_5.next();
                var8_8 = (Fragment)var6_6;
                var9_9 = var8_8 instanceof UGCDownloadedTabFragment;
                if (!var9_9) continue;
                break block7;
            }
            var7_7 = false;
            var6_6 = null;
        }
        var4_4 = var6_6 instanceof UGCDownloadedTabFragment;
        if (var4_4 != 0) {
            var6_6 = (UGCDownloadedTabFragment)var6_6;
        } else {
            var7_7 = false;
            var6_6 = null;
        }
        if (var6_6 != null) {
            var5_5 = var6_6.D0();
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = 0;
            var5_5 = null;
        }
        var6_6 = TheRouter.c("/download/ugc_my_downloads");
        var1_1 = var6_6.F("main_tab_index", var2_2 ^= 1).K("sub_tab_title", (String)var5_5);
        var5_5 = this.requireContext();
        Navigator.x((Navigator)var1_1, (Context)var5_5, null, 2, null);
    }

    private final void B0(boolean bl) {
        int n8;
        Object object;
        Object object2 = new ArrayList();
        Object object3 = "getString(...)";
        if (bl) {
            object = Utils.a();
            n8 = R$string.str_downloading_title;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, (String)object3);
            object2.add(object);
        }
        object = (o0)this.getMViewBinding();
        n8 = 0;
        if (object != null && (object = ((o0)object).e) != null) {
            ViewGroup.LayoutParams layoutParams = ((View)object).getLayoutParams();
            if (layoutParams != null) {
                layoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
                if (bl) {
                    int n9;
                    ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = 0;
                    ((ViewGroup.MarginLayoutParams)layoutParams).height = n9 = dk.a.b(36);
                } else {
                    int n10;
                    ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n10 = dk.a.b(8);
                    ((ViewGroup.MarginLayoutParams)layoutParams).height = n10 = dk.a.b(20);
                }
                ((View)object).setLayoutParams(layoutParams);
            } else {
                NullPointerException nullPointerException = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                throw nullPointerException;
            }
        }
        object = Utils.a();
        int n11 = R$string.str_downloaded_title;
        object = ((Context)object).getString(n11);
        Intrinsics.g(object, (String)object3);
        object2.add(object);
        object3 = this.i;
        int n12 = Intrinsics.c(object3, object2);
        if (n12 != 0) {
            return;
        }
        object3 = (o0)this.getMViewBinding();
        if (object3 != null && (object3 = ((o0)object3).h) != null) {
            n12 = ((ViewPager2)object3).getCurrentItem();
        } else {
            n12 = 0;
            object3 = null;
        }
        this.j = n12;
        this.i.clear();
        this.i.addAll(object2);
        object3 = this.f;
        if (object3 != null) {
            ((UGCDownloadManagerFragment$a)object3).k((List)object2);
        }
        if ((object2 = (o0)this.getMViewBinding()) != null && (object2 = ((o0)object2).h) != null) {
            object3 = new UGCDownloadManagerFragment$d(this, bl);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        int n13 = this.j;
        int n14 = this.i.size() + -1;
        int n15 = RangesKt.m(n13, 0, n14);
        object2 = (o0)this.getMViewBinding();
        if (object2 != null && (object2 = ((o0)object2).h) != null) {
            ((ViewPager2)object2).setCurrentItem(n15, false);
        }
        if ((object2 = (o0)this.getMViewBinding()) != null && (object2 = ((o0)object2).f) != null) {
            ((MagicIndicator)object2).onPageSelected(n15);
        }
    }

    public static /* synthetic */ Unit a0(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        return UGCDownloadManagerFragment.y0(uGCDownloadManagerFragment);
    }

    public static /* synthetic */ Unit b0(UGCDownloadManagerFragment uGCDownloadManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        return UGCDownloadManagerFragment.w0(uGCDownloadManagerFragment, addToDownloadEvent);
    }

    public static /* synthetic */ Unit c0(UGCDownloadManagerFragment uGCDownloadManagerFragment, jv.e e9) {
        return UGCDownloadManagerFragment.x0(uGCDownloadManagerFragment, e9);
    }

    public static /* synthetic */ void d0(UGCDownloadManagerFragment uGCDownloadManagerFragment, View view) {
        UGCDownloadManagerFragment.s0(uGCDownloadManagerFragment, view);
    }

    public static /* synthetic */ Unit e0(UGCDownloadManagerFragment uGCDownloadManagerFragment, List list2) {
        return UGCDownloadManagerFragment.z0(uGCDownloadManagerFragment, list2);
    }

    public static /* synthetic */ Unit f0(UGCDownloadManagerFragment uGCDownloadManagerFragment, DownloadRefreshEvent downloadRefreshEvent) {
        return UGCDownloadManagerFragment.v0(uGCDownloadManagerFragment, downloadRefreshEvent);
    }

    public static final /* synthetic */ void g0(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        uGCDownloadManagerFragment.k0();
    }

    public static final /* synthetic */ String h0(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        return uGCDownloadManagerFragment.p0();
    }

    public static final /* synthetic */ List i0(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        return uGCDownloadManagerFragment.i;
    }

    private final void initAd() {
        Object object = o.a;
        boolean bl = ((o)object).g();
        if (!bl && !(bl = ((ak.g)(object = ak.g.a)).b())) {
            Fragment fragment;
            int n8;
            int n9;
            Object object2;
            object = this.getChildFragmentManager();
            Object object3 = "TopCardAdFragment";
            this.g = object = ((FragmentManager)object).k0((String)object3);
            if (object == null) {
                this.g = object = new TopCardAdFragment();
            }
            Fragment fragment2 = this.g;
            object = "getChildFragmentManager(...)";
            if (fragment2 != null) {
                object3 = m.a;
                object2 = this.getChildFragmentManager();
                Intrinsics.g(object2, (String)object);
                int n10 = R$id.flTopCardAd;
                n9 = 24;
                n8 = 0;
                fragment = null;
                m.b((m)object3, (FragmentManager)object2, n10, fragment2, false, null, n9, null);
            }
            object3 = this.getChildFragmentManager();
            object2 = "AppDownloadAdFragment";
            this.h = object3 = ((FragmentManager)object3).k0((String)object2);
            if (object3 == null) {
                this.h = object3 = new AppDownloadAdFragment();
            }
            if ((fragment = this.h) != null) {
                object2 = m.a;
                FragmentManager fragmentManager = this.getChildFragmentManager();
                Intrinsics.g(fragmentManager, (String)object);
                int n11 = R$id.flAppDownloadAd;
                n8 = 24;
                n9 = 0;
                m.b((m)object2, fragmentManager, n11, fragment, false, null, n8, null);
            }
        }
    }

    private final void initViewModel() {
        b0 b02 = this.m0().Q();
        e e9 = new e(this);
        UGCDownloadManagerFragment$c uGCDownloadManagerFragment$c = new UGCDownloadManagerFragment$c(e9);
        b02.j(this, uGCDownloadManagerFragment$c);
    }

    private final void initViewPager() {
        Object object = (o0)this.getMViewBinding();
        if (object != null && (object = ((o0)object).h) != null) {
            UGCDownloadManagerFragment$b uGCDownloadManagerFragment$b = new UGCDownloadManagerFragment$b(this);
            ((ViewPager2)object).registerOnPageChangeCallback(uGCDownloadManagerFragment$b);
            boolean bl = true;
            ((ViewPager2)object).setUserInputEnabled(bl);
        }
    }

    public static final /* synthetic */ void j0(UGCDownloadManagerFragment uGCDownloadManagerFragment, int n8) {
        uGCDownloadManagerFragment.j = n8;
    }

    private final void k0() {
        long l8 = this.k;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.k;
            l8 -= l9;
            Object object = this.getLogViewConfig();
            if (object != null && (object = ((b)object).g()) != null) {
                String string2 = "load_duration";
                String string3 = String.valueOf(l8);
                string3 = ((HashMap)object).put(string2, string3);
            }
        }
    }

    private final void l0() {
        int n8;
        Object object = (o0)this.getMViewBinding();
        if (object != null && (object = ((o0)object).h) != null) {
            n8 = ((ViewPager2)object).getCurrentItem();
        } else {
            n8 = 0;
            object = null;
        }
        this.j = n8;
        this.m0().H();
        object = this.q0();
        int n9 = 1;
        TransferReceivedViewModel.i((TransferReceivedViewModel)object, false, n9, null);
        LocalFileViewModel.k(this.o0(), false, n9, null);
    }

    private final DownloadViewModel m0() {
        return (DownloadViewModel)this.b.getValue();
    }

    private final void n0() {
        this.m0().P();
    }

    private final LocalFileViewModel o0() {
        return (LocalFileViewModel)this.d.getValue();
    }

    private final String p0() {
        Object object;
        int n8;
        String string2;
        int n9;
        block5: {
            Object object2;
            n9 = this.j;
            string2 = null;
            if (n9 <= 0 && ((n9 = (object2 = this.i).size()) != (n8 = 1) || (n9 = this.j) != 0)) {
                return null;
            }
            object2 = this.getChildFragmentManager().y0();
            object = "getFragments(...)";
            Intrinsics.g(object2, (String)object);
            object2 = ((Iterable)object2).iterator();
            while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                Object object3 = object = object2.next();
                object3 = (Fragment)object;
                boolean bl = object3 instanceof UGCDownloadedTabFragment;
                if (!bl) continue;
                break block5;
            }
            n8 = 0;
            object = null;
        }
        n9 = object instanceof UGCDownloadedTabFragment;
        if (n9 != 0) {
            object = (UGCDownloadedTabFragment)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            string2 = ((UGCDownloadedTabFragment)object).D0();
        }
        return string2;
    }

    private final TransferReceivedViewModel q0() {
        return (TransferReceivedViewModel)this.c.getValue();
    }

    private static final void s0(UGCDownloadManagerFragment uGCDownloadManagerFragment, View view) {
        uGCDownloadManagerFragment.A0();
    }

    private final void t0() {
        Object object = (o0)this.getMViewBinding();
        if (object != null && (object = ((o0)object).f) != null) {
            Object object2 = this.requireContext();
            ORCommonNavigator oRCommonNavigator = new ORCommonNavigator((Context)object2);
            boolean bl = true;
            oRCommonNavigator.setFollowTouch(bl);
            Object object3 = lg.a.a;
            Object object4 = this.a;
            object2 = this.i;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("init tabs: ");
            charSequence.append(object2);
            charSequence = charSequence.toString();
            int n8 = 4;
            a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
            object3 = (o0)this.getMViewBinding();
            object3 = object3 != null ? ((o0)object3).h : null;
            object4 = this.i;
            this.f = object2 = new UGCDownloadManagerFragment$a(this, (ViewPager2)object3, (List)object4);
            oRCommonNavigator.setAdapter((a)object2);
            this.e = oRCommonNavigator;
            ((MagicIndicator)object).setNavigator(oRCommonNavigator);
            oRCommonNavigator = null;
            ((MagicIndicator)object).onPageSelected(0);
        }
    }

    private final void u0() {
        Function1 function1 = new f(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = DownloadRefreshEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new g(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new h(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = jv.e.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit v0(UGCDownloadManagerFragment object, DownloadRefreshEvent object2) {
        int n8;
        String string2 = "value";
        Intrinsics.h(object2, string2);
        object2 = ((DownloadRefreshEvent)object2).getResourceId();
        if (object2 == null || (n8 = object2.length()) == 0) {
            object = ((UGCDownloadManagerFragment)object).m0();
            ((DownloadViewModel)object).H();
        }
        return Unit.a;
    }

    private static final Unit w0(UGCDownloadManagerFragment uGCDownloadManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        boolean bl;
        Intrinsics.h(addToDownloadEvent, "value");
        List list2 = uGCDownloadManagerFragment.i;
        int n8 = list2.size();
        int n9 = 1;
        if (n8 == n9 && (n8 = (int)(uGCDownloadManagerFragment.isVisible() ? 1 : 0)) != 0 && (bl = addToDownloadEvent.getAdd())) {
            uGCDownloadManagerFragment.n0();
        }
        return Unit.a;
    }

    private static final Unit x0(UGCDownloadManagerFragment uGCDownloadManagerFragment, jv.e object) {
        Intrinsics.h(object, "value");
        lg.a.a.c("Transfer_d", "TransferFinishEvent\uff0c \u6709\u4f20\u8f93\u5b8c\u6210\uff0c\u5237\u65b0\u9875\u9762", true);
        DownloadViewModel downloadViewModel = uGCDownloadManagerFragment.m0();
        object = ((jv.e)object).a();
        j j8 = new j(uGCDownloadManagerFragment);
        downloadViewModel.r0((FileData)object, j8);
        return Unit.a;
    }

    private static final Unit y0(UGCDownloadManagerFragment object) {
        TransferReceivedViewModel.i(((UGCDownloadManagerFragment)object).q0(), false, 1, null);
        object = ((UGCDownloadManagerFragment)object).m0().d0();
        Boolean bl = Boolean.TRUE;
        ((b0)object).q(bl);
        return Unit.a;
    }

    private static final Unit z0(UGCDownloadManagerFragment uGCDownloadManagerFragment, List collection) {
        boolean bl;
        collection = collection;
        boolean bl2 = true;
        if (collection != null && !(bl = collection.isEmpty())) {
            bl = false;
            collection = null;
        } else {
            bl = bl2;
        }
        uGCDownloadManagerFragment.B0(bl ^= bl2);
        return Unit.a;
    }

    public void initListener() {
        Object object = (o0)this.getMViewBinding();
        if (object != null && (object = ((o0)object).g) != null) {
            i i8 = new i(this);
            ((View)object).setOnClickListener(i8);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.initAd();
        this.initViewPager();
        this.t0();
        this.initViewModel();
        this.u0();
        this.l0();
    }

    public void lazyLoadData() {
    }

    public b newLogViewConfig() {
        b b9 = new b("/download/ugc_download", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle bundle) {
        long l8;
        super.onCreate(bundle);
        this.k = l8 = System.currentTimeMillis();
    }

    public void onHiddenChanged(boolean bl) {
        boolean bl2;
        super.onHiddenChanged(bl);
        if (!bl) {
            Fragment fragment = this.g;
            boolean bl3 = fragment instanceof TopCardAdFragment;
            Fragment fragment2 = null;
            if (bl3) {
                fragment = (TopCardAdFragment)fragment;
            } else {
                bl2 = false;
                fragment = null;
            }
            if (fragment != null) {
                ((TopCardAdFragment)fragment).k0();
            }
            if (bl3 = (fragment = this.h) instanceof AppDownloadAdFragment) {
                fragment2 = fragment;
                fragment2 = (AppDownloadAdFragment)fragment;
            }
            if (fragment2 != null) {
                ((AppDownloadAdFragment)fragment2).o0();
            }
            this.l0();
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, string2, 1, null);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        bl = this.l;
        if (bl) {
            bl = false;
            this.l = false;
        } else {
            this.l0();
        }
    }

    public o0 r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = o0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

