/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.fragment.DownloadListBaseFragment$a;
import com.transsnet.downloader.fragment.DownloadListBaseFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import com.transsnet.downloader.fragment.DownloadedListFragment;
import com.transsnet.downloader.fragment.a0;
import com.transsnet.downloader.fragment.b0;
import com.transsnet.downloader.fragment.c0;
import com.transsnet.downloader.fragment.d0;
import com.transsnet.downloader.fragment.z;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import hj.b;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import p6.d;
import p6.e;
import py.v;
import py.w;

public abstract class DownloadListBaseFragment
extends PageStatusFragment {
    private final String a;
    private k b;
    private final Lazy c;

    public DownloadListBaseFragment() {
        Object object = this.getClass().getSimpleName();
        Serializable serializable = new StringBuilder();
        serializable.append("DownloadList_");
        serializable.append((String)object);
        object = serializable.toString();
        this.a = object;
        object = Reflection.b(DownloadViewModel.class);
        super(this);
        DownloadListBaseFragment$special$$inlined$activityViewModels$default$2 downloadListBaseFragment$special$$inlined$activityViewModels$default$2 = new DownloadListBaseFragment$special$$inlined$activityViewModels$default$2(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)((Object)serializable), downloadListBaseFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ void j0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadListBaseFragment.x0(downloadListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit k0(DownloadListBaseFragment downloadListBaseFragment, LocalVideoEvent localVideoEvent) {
        return DownloadListBaseFragment.v0(downloadListBaseFragment, localVideoEvent);
    }

    public static /* synthetic */ boolean l0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        return DownloadListBaseFragment.z0(downloadListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void m0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadListBaseFragment.y0(downloadListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit n0(DownloadListBaseFragment downloadListBaseFragment, DownloadRefreshEvent downloadRefreshEvent) {
        return DownloadListBaseFragment.w0(downloadListBaseFragment, downloadRefreshEvent);
    }

    private final Fragment p0(Fragment fragment) {
        for (fragment = fragment.getParentFragment(); fragment != null; fragment = fragment.getParentFragment()) {
            boolean bl = fragment instanceof DownloadMainFragment;
            if (!bl) continue;
            return fragment;
        }
        return null;
    }

    private final void u0() {
        Function1 function1 = new c0(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = LocalVideoEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new d0(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit v0(DownloadListBaseFragment var0, LocalVideoEvent var1_2) {
        block11: {
            block10: {
                var2_3 = "value";
                Intrinsics.h(var1_2, (String)var2_3);
                try {
                    var3_4 = lg.a.a;
                    var4_5 = "LocalVideo-d";
                    var2_3 = var1_2.getResourceId();
                    var5_6 = var1_2.getReadProgress();
                    var7_7 = var1_2.isSeries();
                    var8_8 /* !! */  = new StringBuilder();
                    var9_9 = "observeEvent resourceId:";
                    var8_8 /* !! */ .append(var9_9);
                    var8_8 /* !! */ .append((String)var2_3);
                    var2_3 = ",readProgress: ";
                    var8_8 /* !! */ .append((String)var2_3);
                    var8_8 /* !! */ .append(var5_6);
                    var2_3 = ", isSeries: ";
                    var8_8 /* !! */ .append((String)var2_3);
                    var8_8 /* !! */ .append((boolean)var7_7);
                    var10_10 = var8_8 /* !! */ .toString();
                    var7_7 = 4;
                    var11_11 = 0;
                    var8_8 /* !! */  = null;
                    var12_12 = false;
                    var13_13 = null;
                    a$a.f(var3_4, (String)var4_5, var10_10, false, var7_7, null);
                    var2_3 = var0.b;
                    var14_14 = -1;
                    var15_15 = 0;
                    var4_5 = null;
                    if (var2_3 == null || (var2_3 = var2_3.getData()) == null) break block10;
                    var2_3 = var2_3.iterator();
                    var16_16 = 0;
                    var10_10 = null;
                    while (var12_12 = var2_3.hasNext()) {
                        var13_13 = var2_3.next();
                        var13_13 = (DownloadBean)var13_13;
                        var12_12 = Intrinsics.c(var13_13 = var13_13.getResourceId(), var17_17 = var1_2.getResourceId());
                        if (var12_12) {
                            var14_14 = var16_16;
                            break;
                        }
                        ++var16_16;
                    }
                }
                catch (Throwable var0_1) {
                    break block11;
                }
            }
            if ((var18_18 = var1_2.isSeries()) == 0 || (var18_18 = var0 instanceof DownloadedListFragment) == 0 || var14_14 >= 0) ** GOTO lbl60
            {
                var0 = var0.s0();
                var19_19 = false;
                var1_2 = null;
                var18_18 = 1;
                DownloadViewModel.N((DownloadViewModel)var0, false, var18_18, null);
                return Unit.a;
lbl60:
                // 1 sources

                if (var14_14 < 0) return Unit.a;
                var2_3 = var0.b;
                if (var2_3 != null) {
                    var15_15 = var2_3.getItemCount();
                }
                if (var14_14 >= var15_15) return Unit.a;
                var2_3 = ((DownloadListBaseFragment)var0).b;
                if (var2_3 == null) return Unit.a;
                if ((var2_3 = var2_3.getData()) == null) return Unit.a;
                var2_3 = var2_3.get(var14_14);
                if ((var2_3 = (DownloadBean)var2_3) == null) {
                    return Unit.a;
                }
                var4_5 = lg.a.a;
                var10_10 = "LocalVideo-d";
                var13_13 = var2_3.getTotalTitleName();
                var17_17 = new StringBuilder();
                var8_8 /* !! */  = "observeEvent index:";
                var17_17.append((String)var8_8 /* !! */ );
                var17_17.append(var14_14);
                var8_8 /* !! */  = ", ";
                var17_17.append((String)var8_8 /* !! */ );
                var17_17.append((String)var13_13);
                var13_13 = var17_17.toString();
                var11_11 = 4;
                var9_9 = null;
                var7_7 = 0;
                var17_17 = null;
                a$a.f((a$a)var4_5, var10_10, (String)var13_13, false, var11_11, null);
                var20_21 = var1_2.getReadProgress();
                var22_22 = 0L;
                var15_15 = var20_21 == var22_22 ? 0 : (var20_21 < var22_22 ? -1 : 1);
                if (var15_15 >= 0) {
                    var20_21 = var1_2.getReadProgress();
                    var2_3.setReadProgress(var20_21);
                }
                if ((var15_15 = (int)((cfr_temp_0 = (var20_21 = var1_2.getDuration()) - var22_22) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) >= 0) {
                    var20_21 = var1_2.getDuration();
                    var4_5 = var20_21;
                    var2_3.setDuration((Long)var4_5);
                }
                if (var19_20 = var1_2.getRefreshItemAll()) {
                    var0 = ((DownloadListBaseFragment)var0).b;
                    if (var0 == null) return Unit.a;
                    var0.notifyItemChanged(var14_14);
                    return Unit.a;
                }
                var0 = ((DownloadListBaseFragment)var0).b;
                if (var0 == null) return Unit.a;
                var0.notifyItemChanged(var14_14, var2_3);
                return Unit.a;
            }
        }
        var0_1.printStackTrace();
        return Unit.a;
    }

    private static final Unit w0(DownloadListBaseFragment object, DownloadRefreshEvent downloadRefreshEvent) {
        int n8;
        Intrinsics.h(downloadRefreshEvent, "value");
        Object object2 = downloadRefreshEvent.getResourceId();
        if (object2 != null && (n8 = object2.length()) != 0) {
            String string2;
            String string3;
            int n9;
            object2 = downloadRefreshEvent.getSubjectId();
            int n10 = 0;
            int n11 = -1;
            if (object2 != null && (n8 = object2.length()) != 0 && (object2 = ((DownloadListBaseFragment)object).b) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                boolean bl;
                object2 = object2.iterator();
                n9 = 0;
                string3 = null;
                while (bl = object2.hasNext()) {
                    String string4;
                    string2 = ((DownloadBean)object2.next()).getSubjectId();
                    bl = Intrinsics.c(string2, string4 = downloadRefreshEvent.getSubjectId());
                    if (!bl) {
                        ++n9;
                        continue;
                    }
                    break;
                }
            } else {
                n9 = n11;
            }
            if (n9 >= 0) {
                object = ((DownloadListBaseFragment)object).b;
                if (object != null) {
                    ((RecyclerView$Adapter)object).notifyItemChanged(n9);
                }
            } else {
                object2 = ((DownloadListBaseFragment)object).b;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    object2 = object2.iterator();
                    while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                        string3 = ((DownloadBean)object2.next()).getResourceId();
                        n9 = Intrinsics.c(string3, string2 = downloadRefreshEvent.getResourceId()) ? 1 : 0;
                        if (n9 != 0) {
                            n11 = n10;
                            break;
                        }
                        ++n10;
                    }
                }
                if (n11 >= 0 && (object = ((DownloadListBaseFragment)object).b) != null) {
                    ((RecyclerView$Adapter)object).notifyItemChanged(n11);
                }
            }
        }
        return Unit.a;
    }

    private static final void x0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        baseQuickAdapter = (k)baseQuickAdapter;
        downloadListBaseFragment.B0((k)baseQuickAdapter, view, n8);
    }

    private static final void y0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        baseQuickAdapter = (k)baseQuickAdapter;
        downloadListBaseFragment.A0((k)baseQuickAdapter, view, n8);
    }

    private static final boolean z0(DownloadListBaseFragment downloadListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean bl = c9.a(n9, l8);
        if (!bl) {
            baseQuickAdapter = (k)baseQuickAdapter;
            downloadListBaseFragment.C0((k)baseQuickAdapter, view, n8);
        }
        return false;
    }

    public abstract void A0(k var1, View var2, int var3);

    public abstract void B0(k var1, View var2, int var3);

    public abstract void C0(k var1, View var2, int var3);

    public void D0(List collection) {
        Object object = this.getLogViewConfig();
        if (object != null) {
            boolean bl = true;
            ((b)object).k(bl);
        }
        if ((object = this.b) != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
        }
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    protected final String getTAG() {
        return this.a;
    }

    public void initListener() {
        this.u0();
    }

    public void initViewData() {
        Object object = this.q0();
        Object object2 = new k((DownloadViewModel)object);
        object = new DownloadListBaseFragment$a();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object);
        object = new z(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.o0((k)object2);
        object = new a0(this);
        ((BaseQuickAdapter)object2).s1((p6.b)object);
        object = new b0(this);
        ((BaseQuickAdapter)object2).y1((e)object);
        this.b = object2;
        object2 = (v)this.getMViewBinding();
        if (object2 != null && (object2 = ((v)object2).e) != null) {
            Context context = ((View)object2).getContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.b;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object = this.p0(this);
            boolean bl = object instanceof DownloadMainFragment;
            object = bl ? (DownloadMainFragment)object : null;
            if (object != null && (object = (w)((BaseFragment)object).getMViewBinding()) != null && (object = ((w)object).b) != null) {
                ((BiddingFloatingIrregularAnimationView)object).setRecyclerView((RecyclerView)object2);
            }
        }
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public abstract void o0(k var1);

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public DownloadViewModel q0() {
        return null;
    }

    protected final k r0() {
        return this.b;
    }

    public void retryLoadData() {
    }

    protected final DownloadViewModel s0() {
        return (DownloadViewModel)this.c.getValue();
    }

    public v t0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = v.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

