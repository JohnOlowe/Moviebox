/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.o;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.activity.AllHistoricalPlayRecordActivity;
import com.transsnet.downloader.adapter.t0;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.ClearHistoryDialog;
import com.transsnet.downloader.fragment.HistoricalPlayRecordFragment$a;
import com.transsnet.downloader.fragment.HistoricalPlayRecordFragment$b;
import com.transsnet.downloader.fragment.k6;
import com.transsnet.downloader.fragment.l6;
import com.transsnet.downloader.fragment.m6;
import com.transsnet.downloader.fragment.n6;
import com.transsnet.downloader.fragment.o6;
import com.transsnet.downloader.fragment.p6;
import com.transsnet.downloader.fragment.q6;
import com.transsnet.downloader.fragment.r6;
import com.transsnet.downloader.fragment.s6;
import com.transsnet.downloader.fragment.t6;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.a;
import f.j;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import p6.e;
import py.i0;
import uh.b;
import uh.b$a;

public final class HistoricalPlayRecordFragment
extends PageStatusFragment {
    private final t0 a;
    private final Lazy b;
    private final androidx.activity.result.b c;
    private FrameLayout d;

    public HistoricalPlayRecordFragment() {
        Object object = new t0();
        this.a = object;
        object = new k6();
        this.b = object = LazyKt.b((Function0)object);
        object = new j();
        l6 l62 = new l6(this);
        object = this.registerForActivityResult((a)object, l62);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.c = object;
    }

    private static final boolean A0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        historicalPlayRecordFragment.E0(baseQuickAdapter, view, n8);
        return true;
    }

    private static final Unit B0(HistoricalPlayRecordFragment object, List object2) {
        int n8 = object2.isEmpty();
        int n9 = 0;
        ViewGroup.LayoutParams layoutParams = null;
        if (n8 != 0) {
            Object object3;
            object2 = ((HistoricalPlayRecordFragment)object).d;
            object2 = object2 != null ? ((View)object2).getLayoutParams() : null;
            if (object2 != null) {
                ((ViewGroup.LayoutParams)object2).height = 0;
            }
            if ((object3 = ((HistoricalPlayRecordFragment)object).d) != null) {
                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
            if ((object2 = (object2 = ((HistoricalPlayRecordFragment)object).d) != null ? ((View)object2).getParent() : null) == null) {
                object2 = ((HistoricalPlayRecordFragment)object).d;
                object2 = object2 != null ? ((View)object2).getParent() : null;
                object3 = "null cannot be cast to non-null type android.view.ViewGroup";
                Intrinsics.f(object2, (String)object3);
                object2 = ((ViewGroup)object2).getParent();
                if (object2 != null) {
                    object2 = ((HistoricalPlayRecordFragment)object).d;
                    object2 = object2 != null ? ((View)object2).getParent() : null;
                    Intrinsics.f(object2, (String)object3);
                    object2 = ((ViewGroup)object2).getParent();
                    Intrinsics.f(object2, (String)object3);
                    object2 = (ViewGroup)object2;
                    ((View)object2).invalidate();
                }
            }
            object2 = ((HistoricalPlayRecordFragment)object).a;
            n8 = 1;
            object = PageStatusFragment.getEmptyView$default((PageStatusFragment)object, false, n8, null);
            ((BaseQuickAdapter)object2).Y0((View)object);
        } else {
            FrameLayout frameLayout = ((HistoricalPlayRecordFragment)object).d;
            if (frameLayout != null) {
                layoutParams = frameLayout.getLayoutParams();
            }
            if (layoutParams != null) {
                layoutParams.height = n8 = -2;
            }
            if ((frameLayout = ((HistoricalPlayRecordFragment)object).d) != null) {
                frameLayout.setLayoutParams(layoutParams);
            }
            if ((n8 = object2.size()) >= (n9 = 10)) {
                object = ((HistoricalPlayRecordFragment)object).a;
                object2 = object2.subList(0, n9);
                ((BaseQuickAdapter)object).n1((Collection)object2);
            } else {
                object = ((HistoricalPlayRecordFragment)object).a;
                object2 = (Collection)object2;
                ((BaseQuickAdapter)object).n1((Collection)object2);
            }
        }
        return Unit.a;
    }

    private static final HistoricalPlayRecordViewModel C0() {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = new HistoricalPlayRecordViewModel();
        return historicalPlayRecordViewModel;
    }

    private final void D0(BaseQuickAdapter object, View object2, int n8) {
        int n9;
        int n10 = ((View)object2).getId();
        if (n10 == (n9 = R$id.historyRoot)) {
            Object object3;
            DownloadBean downloadBean;
            int n11;
            int n12;
            object = ((BaseQuickAdapter)object).getData().get(n8);
            n10 = object instanceof HistoricalPlayRecordMultipleEntity;
            n9 = 0;
            String string2 = null;
            object = n10 != 0 ? (HistoricalPlayRecordMultipleEntity)object : null;
            if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (n12 = ((HistoricalPlayRecordBean)object2).getType()) == (n11 = 2) && (downloadBean = ((HistoricalPlayRecordBean)object2).getVideo()) != null && (n12 = downloadBean.getFileType()) == n11) {
                if ((object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
                    string2 = ((DownloadBean)object2).getPath();
                }
                if ((n10 = (int)(((a0)(object2 = a0.a)).o(string2) ? 1 : 0)) == 0) {
                    if ((object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
                        object2 = Boolean.TRUE;
                        ((HistoricalPlayRecordBean)object).setLocalFileDelete((Boolean)object2);
                    }
                    this.a.notifyItemChanged(n8);
                    return;
                }
            }
            if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
                object2 = ((HistoricalPlayRecordBean)object2).isLocalFileDelete();
                object3 = Boolean.TRUE;
                n10 = Intrinsics.c(object2, object3) ? 1 : 0;
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n10 != 0) {
                object = uh.b.a;
                n10 = R$string.download_no_local_file_tips;
                object2 = this.getString(n10);
                ((b$a)object).e((CharSequence)object2);
                return;
            }
            object2 = this.u0();
            object3 = this.requireActivity();
            string2 = this.getPageName();
            ((HistoricalPlayRecordViewModel)object2).c0((HistoricalPlayRecordMultipleEntity)object, (FragmentActivity)object3, string2);
        }
    }

    private final void E0(BaseQuickAdapter baseQuickAdapter, View object, int n8) {
        object = new ClearHistoryDialog();
        FragmentManager fragmentManager = this.getChildFragmentManager();
        Intrinsics.g(fragmentManager, "getChildFragmentManager(...)");
        r6 r62 = new r6(this, baseQuickAdapter, n8);
        ((ClearHistoryDialog)object).r0(fragmentManager, "javaClass", "clear", r62);
    }

    private static final Unit F0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, int n8) {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = historicalPlayRecordFragment.u0();
        Object object = baseQuickAdapter.f0(n8);
        boolean bl = object instanceof HistoricalPlayRecordMultipleEntity;
        object = bl ? (HistoricalPlayRecordMultipleEntity)object : null;
        s6 s62 = new s6(n8, baseQuickAdapter, historicalPlayRecordFragment);
        historicalPlayRecordViewModel.B((HistoricalPlayRecordMultipleEntity)object, s62);
        return Unit.a;
    }

    private static final Unit G0(int n8, BaseQuickAdapter object, HistoricalPlayRecordFragment historicalPlayRecordFragment) {
        Object object2 = ((BaseQuickAdapter)object).getData();
        int n9 = object2.size();
        if (n8 >= n9) {
            return Unit.a;
        }
        object2 = historicalPlayRecordFragment.u0();
        boolean bl = (object = ((BaseQuickAdapter)object).getData().get(n8)) instanceof HistoricalPlayRecordMultipleEntity;
        object = bl ? (HistoricalPlayRecordMultipleEntity)object : null;
        t6 t62 = new t6(historicalPlayRecordFragment, n8);
        ((HistoricalPlayRecordViewModel)object2).B((HistoricalPlayRecordMultipleEntity)object, t62);
        return Unit.a;
    }

    private static final Unit H0(HistoricalPlayRecordFragment historicalPlayRecordFragment, int n8) {
        historicalPlayRecordFragment.t0(n8);
        return Unit.a;
    }

    private static final void I0(HistoricalPlayRecordFragment historicalPlayRecordFragment, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            historicalPlayRecordFragment.loadDefaultData();
        }
    }

    private final String getPageName() {
        return "historical_play_record";
    }

    public static /* synthetic */ void j0(HistoricalPlayRecordFragment historicalPlayRecordFragment, ActivityResult activityResult) {
        HistoricalPlayRecordFragment.I0(historicalPlayRecordFragment, activityResult);
    }

    public static /* synthetic */ HistoricalPlayRecordViewModel k0() {
        return HistoricalPlayRecordFragment.C0();
    }

    public static /* synthetic */ boolean l0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        return HistoricalPlayRecordFragment.A0(historicalPlayRecordFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void m0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        HistoricalPlayRecordFragment.z0(historicalPlayRecordFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit n0(HistoricalPlayRecordFragment historicalPlayRecordFragment, my.e e9) {
        return HistoricalPlayRecordFragment.x0(historicalPlayRecordFragment, e9);
    }

    public static /* synthetic */ Unit o0(HistoricalPlayRecordFragment historicalPlayRecordFragment, List list2) {
        return HistoricalPlayRecordFragment.B0(historicalPlayRecordFragment, list2);
    }

    public static /* synthetic */ Unit p0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, int n8) {
        return HistoricalPlayRecordFragment.F0(historicalPlayRecordFragment, baseQuickAdapter, n8);
    }

    public static /* synthetic */ Unit q0(int n8, BaseQuickAdapter baseQuickAdapter, HistoricalPlayRecordFragment historicalPlayRecordFragment) {
        return HistoricalPlayRecordFragment.G0(n8, baseQuickAdapter, historicalPlayRecordFragment);
    }

    public static /* synthetic */ void r0(HistoricalPlayRecordFragment historicalPlayRecordFragment, View view) {
        HistoricalPlayRecordFragment.y0(historicalPlayRecordFragment, view);
    }

    public static /* synthetic */ Unit s0(HistoricalPlayRecordFragment historicalPlayRecordFragment, int n8) {
        return HistoricalPlayRecordFragment.H0(historicalPlayRecordFragment, n8);
    }

    private final void t0(int n8) {
        List list2 = this.a.getData();
        int n9 = list2.size();
        if (n8 >= n9) {
            return;
        }
        this.a.getData().remove(n8);
        this.a.notifyItemRemoved(n8);
    }

    private final HistoricalPlayRecordViewModel u0() {
        return (HistoricalPlayRecordViewModel)this.b.getValue();
    }

    private final void w0() {
        q6 q62 = new q6(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = my.e.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, q62);
    }

    private static final Unit x0(HistoricalPlayRecordFragment historicalPlayRecordFragment, my.e e9) {
        String string2 = "value";
        Intrinsics.h(e9, string2);
        try {
            historicalPlayRecordFragment.loadDefaultData();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    private static final void y0(HistoricalPlayRecordFragment object, View object2) {
        object2 = ((HistoricalPlayRecordFragment)object).c;
        object = ((Fragment)object).requireContext();
        Intent intent = new Intent((Context)object, AllHistoricalPlayRecordActivity.class);
        ((androidx.activity.result.b)object2).a(intent);
    }

    private static final void z0(HistoricalPlayRecordFragment historicalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        historicalPlayRecordFragment.D0(baseQuickAdapter, view, n8);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        int n8;
        Object object = null;
        Object object2 = o.a;
        Object object3 = (i0)this.getMViewBinding();
        if (object3 != null) {
            object3 = ((i0)object3).c;
        } else {
            n8 = 0;
            object3 = null;
        }
        int n9 = 1;
        Object object4 = new View[n9];
        object4[0] = object3;
        object3 = new m6(this);
        ((o)object2).a((View[])object4, (View.OnClickListener)object3);
        object2 = (i0)this.getMViewBinding();
        if (object2 != null && (object2 = ((i0)object2).b) != null) {
            object4 = this.requireContext();
            object3 = new LinearLayoutManager((Context)object4, 0, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object = this.a;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object = this.a;
            n8 = R$id.historyRoot;
            object3 = new int[]{n8};
            ((BaseQuickAdapter)object).l((int[])object3);
            object3 = new n6(this);
            ((BaseQuickAdapter)object).s1((p6.b)object3);
            object3 = new o6(this);
            ((BaseQuickAdapter)object).y1((e)object3);
            object = new HistoricalPlayRecordFragment$a();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
    }

    public void initViewModel() {
        b0 b02 = this.u0().I();
        p6 p62 = new p6(this);
        HistoricalPlayRecordFragment$b historicalPlayRecordFragment$b = new HistoricalPlayRecordFragment$b(p62);
        b02.j(this, historicalPlayRecordFragment$b);
        this.w0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        this.u0().i0(0);
        HistoricalPlayRecordViewModel.X(this.u0(), false, false, 2, null);
    }

    public void retryLoadData() {
    }

    public i0 v0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = i0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

