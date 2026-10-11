/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.fragment;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.r;
import com.transsion.baselib.report.g$a;
import com.transsion.baselib.utils.DeviceKeyMonitor;
import com.transsion.baselib.utils.DeviceKeyMonitor$b;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.fragment.PageStatusFragment$a;
import com.transsion.baseui.fragment.PageStatusFragment$onConnected$1;
import com.transsion.baseui.fragment.d;
import com.transsion.baseui.fragment.e;
import com.transsion.baseui.fragment.f;
import com.transsion.baseui.fragment.g;
import com.transsion.baseui.fragment.h;
import com.transsion.baseui.fragment.i;
import com.transsion.baseui.fragment.j;
import g4.a;
import hj.b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;
import nh.n$a;

public abstract class PageStatusFragment
extends Fragment
implements com.transsion.baselib.report.g,
n,
DeviceKeyMonitor$b {
    public static final int $stable = 0;
    public static final PageStatusFragment$a Companion;
    public static final String TAG = "zxb_fragment";
    private DeviceKeyMonitor deviceKeyMonitor;
    private FrameLayout flStateView;
    private View loadingView;
    private final Lazy logViewConfig$delegate;
    private a mViewBinding;
    private ProgressBar progressBar;
    private Runnable showNoNetworkViewRunnable;

    static {
        PageStatusFragment$a pageStatusFragment$a;
        Companion = pageStatusFragment$a = new PageStatusFragment$a(null);
        $stable = 8;
    }

    public PageStatusFragment() {
        Object object = new d(this);
        this.logViewConfig$delegate = object = LazyKt.b((Function0)object);
        this.showNoNetworkViewRunnable = object = new e(this);
    }

    public static /* synthetic */ Unit V(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.g0(pageStatusFragment);
    }

    public static /* synthetic */ Unit W(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.c0(pageStatusFragment);
    }

    public static /* synthetic */ void X(PageStatusFragment pageStatusFragment) {
        PageStatusFragment.i0(pageStatusFragment);
    }

    public static /* synthetic */ Unit Y(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.e0(pageStatusFragment);
    }

    public static /* synthetic */ Unit Z(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.f0(pageStatusFragment);
    }

    public static /* synthetic */ b a0(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.h0(pageStatusFragment);
    }

    public static /* synthetic */ void b0(PageStatusFragment pageStatusFragment, View view) {
        PageStatusFragment.d0(pageStatusFragment, view);
    }

    private static final Unit c0(PageStatusFragment pageStatusFragment) {
        pageStatusFragment.retryLoadData();
        return Unit.a;
    }

    private static final void d0(PageStatusFragment pageStatusFragment, View view) {
        pageStatusFragment.requireActivity().finish();
    }

    private static final Unit e0(PageStatusFragment pageStatusFragment) {
        pageStatusFragment.retryLoadData();
        return Unit.a;
    }

    private static final Unit f0(PageStatusFragment object) {
        if ((object = ((PageStatusFragment)object).getLogViewConfig()) != null && (object = ((b)object).f()) != null) {
            r.c((String)object);
        }
        return Unit.a;
    }

    private static final Unit g0(PageStatusFragment object) {
        ((PageStatusFragment)object).retryLoadData();
        object = ((PageStatusFragment)object).getLogViewConfig();
        if (object != null && (object = ((b)object).f()) != null) {
            r.b((String)object);
        }
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ View getEmptyView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            return ((PageStatusFragment)object).getEmptyView(n9 != 0);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmptyView");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ View getErrorView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            return ((PageStatusFragment)object).getErrorView(n9 != 0);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getErrorView");
        throw object;
    }

    private static final b h0(PageStatusFragment pageStatusFragment) {
        return pageStatusFragment.newLogViewConfig();
    }

    private static final void i0(PageStatusFragment pageStatusFragment) {
        PageStatusFragment.showNoNetworkView$default(pageStatusFragment, false, 1, null);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void showEmptyView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((PageStatusFragment)object).showEmptyView(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showEmptyView");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void showErrorView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((PageStatusFragment)object).showErrorView(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorView");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void showLocalNoNetworkView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((PageStatusFragment)object).showLocalNoNetworkView(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLocalNoNetworkView");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void showNoNetworkView$default(PageStatusFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((PageStatusFragment)object).showNoNetworkView(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNoNetworkView");
        throw object;
    }

    public final void changeLoadingState(boolean bl) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            c.j(progressBar, bl);
        }
    }

    public final String getClassTag() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public String getEmptyDescText() {
        return "";
    }

    public View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = this.getScreenType();
        String string2 = this.getPageStateLayoutTitle();
        String string3 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(2, n8, bl, string2, string3);
        return stateView;
    }

    public View getErrorView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = this.getScreenType();
        String string2 = this.getPageStateLayoutTitle();
        String string3 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(3, n8, bl, string2, string3);
        f f9 = new f(this);
        stateView.retry(f9);
        return stateView;
    }

    protected final FrameLayout getFlStateView() {
        return this.flStateView;
    }

    public View getLoadingView() {
        Object object = this.loadingView;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.default_base_loading_layout;
            Object object2 = this.flStateView;
            object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
            n8 = R$id.ivBack;
            AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
            object2 = new j(this);
            appCompatImageView.setOnClickListener((View.OnClickListener)object2);
            this.loadingView = object;
        }
        return this.loadingView;
    }

    public View getLocalNoNetworkView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = this.getScreenType();
        object = stateView;
        stateView.showData(1, n8, bl, "", "");
        g g9 = new g(this);
        stateView.retry(g9);
        return stateView;
    }

    public b getLogViewConfig() {
        return (b)this.logViewConfig$delegate.getValue();
    }

    public final a getMViewBinding() {
        return this.mViewBinding;
    }

    public View getNoNetworkView() {
        Object object = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(object, string2);
        boolean bl = this.isShowPageStateLayoutTitle();
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object, bl);
        object = new h(this);
        noNetworkBigView.retry((Function0)object);
        object = new i(this);
        noNetworkBigView.goToSetting((Function0)object);
        object = this.getLogViewConfig();
        if (object != null && (object = ((b)object).f()) != null) {
            r.a((String)object);
        }
        return noNetworkBigView;
    }

    public abstract String getPageStateLayoutTitle();

    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public int getScreenType() {
        return 1;
    }

    public abstract a getViewBinding(LayoutInflater var1);

    public abstract void initListener();

    public abstract void initViewData();

    public void initViewData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public abstract void initViewModel();

    public boolean isAudioShowNoNetworkLayout() {
        return true;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return true;
    }

    public void loadDefaultData() {
    }

    public void logPause() {
        g$a.b(this);
    }

    public void logResume() {
        g$a.c(this);
    }

    public b newLogViewConfig() {
        return g$a.a(this);
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        Intrinsics.h(object2, "networkCapabilities");
        object = v.a(this);
        object2 = new PageStatusFragment$onConnected$1(this, null);
        ((LifecycleCoroutineScope)object).b((Function2)object2);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.receiveArguments();
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            object = m.a;
            ((m)object).l(this);
        }
        if ((bl = this.isRegisteDeviceKeyMonitor()) && (object = this.getContext()) != null) {
            DeviceKeyMonitor deviceKeyMonitor;
            this.deviceKeyMonitor = deviceKeyMonitor = new DeviceKeyMonitor((Context)object, this);
        }
    }

    public View onCreateView(LayoutInflater object, ViewGroup view, Bundle object2) {
        boolean bl;
        Object object3;
        Intrinsics.h(object, "inflater");
        super.onCreateView((LayoutInflater)object, (ViewGroup)view, (Bundle)object2);
        int n8 = R$layout.fragment_default_base_layout;
        View view2 = null;
        view = ((LayoutInflater)object).inflate(n8, (ViewGroup)view, false);
        this.mViewBinding = object = this.getViewBinding((LayoutInflater)object);
        int n9 = 0;
        object = null;
        if (view != null && (object2 = (FrameLayout)view.findViewById(n8 = R$id.flContent)) != null) {
            object3 = this.mViewBinding;
            if (object3 != null) {
                object3 = object3.getRoot();
            } else {
                bl = false;
                object3 = null;
            }
            ((ViewGroup)object2).addView((View)object3);
        }
        if (view != null && (object2 = (FrameLayout)view.findViewById(n8 = R$id.flStateView)) != null) {
            bl = this.isAudioShowNoNetworkLayout();
            if (bl && !(bl = ((m)(object3 = m.a)).e())) {
                ((View)object2).setVisibility(0);
                view2 = this.getNoNetworkView();
                ((ViewGroup)object2).addView(view2);
            }
        } else {
            n8 = 0;
            object2 = null;
        }
        this.flStateView = object2;
        if (view != null) {
            n9 = R$id.progressBar;
            object = (ProgressBar)view.findViewById(n9);
        }
        this.progressBar = object;
        return view;
    }

    public void onDestroy() {
        Object object;
        super.onDestroy();
        boolean bl = this.isMonitorNetworkState();
        if (bl) {
            object = m.a;
            ((m)object).m(this);
        }
        if ((object = this.deviceKeyMonitor) != null) {
            ((DeviceKeyMonitor)object).b();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        Object object = this.mViewBinding;
        if (object != null && (object = object.getRoot()) != null) {
            Runnable runnable2 = this.showNoNetworkViewRunnable;
            ((View)object).removeCallbacks(runnable2);
        }
        this.showNoNetworkViewRunnable = null;
    }

    public void onDisconnected() {
    }

    public void onHomeClick() {
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isHidden();
        if (!bl) {
            this.logPause();
        }
    }

    public void onRecentClick() {
    }

    public void onResume() {
        super.onResume();
        this.logResume();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initViewData();
        this.initViewData(view, bundle);
        this.initViewModel();
        this.initListener();
        this.loadDefaultData();
    }

    public final void pageStateFitStatusBar() {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            c.e(frameLayout);
        }
    }

    public void receiveArguments() {
    }

    public abstract void retryLoadData();

    protected final void setFlStateView(FrameLayout frameLayout) {
        this.flStateView = frameLayout;
    }

    public final void setMViewBinding(a a9) {
        this.mViewBinding = a9;
    }

    public final void setProgressBar(ProgressBar progressBar) {
        this.progressBar = progressBar;
    }

    public final void showContentView() {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            int n8 = 8;
            frameLayout.setVisibility(n8);
        }
    }

    public final void showEmptyView(boolean bl) {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getEmptyView(bl);
            frameLayout.addView(view);
        }
    }

    public final void showErrorView(boolean bl) {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getErrorView(bl);
            frameLayout.addView(view);
        }
    }

    public final void showLoadingView() {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getLoadingView();
            frameLayout.addView(view);
        }
    }

    public final void showLocalNoNetworkView(boolean bl) {
        FrameLayout frameLayout = this.flStateView;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getLocalNoNetworkView(bl);
            frameLayout.addView(view);
        }
    }

    public final void showNoNetworkView(boolean bl) {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        object = this.flStateView;
        if (object != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.getNoNetworkView();
            boolean bl2 = view instanceof NoNetworkBigView;
            if (bl2) {
                View view2 = view;
                view2 = (NoNetworkBigView)view;
                int n8 = 2;
                NoNetworkBigView.showTitle$default((NoNetworkBigView)view2, bl, null, n8, null);
            }
            ((ViewGroup)object).addView(view);
        }
    }

    public final void showNoNetworkViewDelayed() {
        Object object = this.mViewBinding;
        if (object != null && (object = object.getRoot()) != null) {
            Runnable runnable2 = this.showNoNetworkViewRunnable;
            long l8 = 200L;
            ((View)object).postDelayed(runnable2, l8);
        }
    }
}

