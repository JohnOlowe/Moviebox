/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.fragment;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.fragment.PageStatusFragment$a;
import com.transsion.shorttv.base.fragment.PageStatusFragment$onConnected$1;
import com.transsion.shorttv.base.fragment.c;
import com.transsion.shorttv.base.fragment.d;
import com.transsion.shorttv.base.fragment.e;
import com.transsion.shorttv.base.fragment.f;
import com.transsion.shorttv.base.util.DeviceKeyMonitor;
import com.transsion.shorttv.base.util.DeviceKeyMonitor$b;
import com.transsion.shorttv.base.widget.NoNetworkBigView;
import com.transsion.shorttv.base.widget.StateView;
import com.transsion.shorttv.base.widget.k;
import ds.e$a;
import g4.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;
import nh.n$a;
import yr.b;

public abstract class PageStatusFragment
extends Fragment
implements ds.e,
n,
DeviceKeyMonitor$b {
    public static final PageStatusFragment$a h;
    private ProgressBar a;
    private a b;
    private FrameLayout c;
    private View d;
    private DeviceKeyMonitor e;
    private final Lazy f;
    private Runnable g;

    static {
        PageStatusFragment$a pageStatusFragment$a;
        h = pageStatusFragment$a = new PageStatusFragment$a(null);
    }

    public PageStatusFragment() {
        Object object = new c(this);
        this.f = object = LazyKt.b((Function0)object);
        this.g = object = new d(this);
    }

    public static /* synthetic */ Unit V(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.a0(pageStatusFragment);
    }

    public static /* synthetic */ void W(PageStatusFragment pageStatusFragment) {
        PageStatusFragment.e0(pageStatusFragment);
    }

    public static /* synthetic */ hj.b X(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.b0(pageStatusFragment);
    }

    public static /* synthetic */ Unit Y(PageStatusFragment pageStatusFragment) {
        return PageStatusFragment.Z(pageStatusFragment);
    }

    private static final Unit Z(PageStatusFragment object) {
        if ((object = ((PageStatusFragment)object).getLogViewConfig()) != null && (object = ((hj.b)object).f()) != null) {
            k.c((String)object);
        }
        return Unit.a;
    }

    private static final Unit a0(PageStatusFragment object) {
        ((PageStatusFragment)object).retryLoadData();
        object = ((PageStatusFragment)object).getLogViewConfig();
        if (object != null && (object = ((hj.b)object).f()) != null) {
            k.b((String)object);
        }
        return Unit.a;
    }

    private static final hj.b b0(PageStatusFragment pageStatusFragment) {
        return pageStatusFragment.newLogViewConfig();
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void c0(PageStatusFragment object, boolean bl, int n8, Object object2) {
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
    public static /* synthetic */ void d0(PageStatusFragment object, boolean bl, int n8, Object object2) {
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

    private static final void e0(PageStatusFragment pageStatusFragment) {
        PageStatusFragment.d0(pageStatusFragment, false, 1, null);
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

    protected final FrameLayout getFlStateView() {
        return this.c;
    }

    public View getLoadingView() {
        return this.d;
    }

    public hj.b getLogViewConfig() {
        return (hj.b)this.f.getValue();
    }

    public final a getMViewBinding() {
        return this.b;
    }

    public View getNoNetworkView() {
        Object object = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(object, string2);
        boolean bl = this.isShowPageStateLayoutTitle();
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object, bl);
        object = new e(this);
        noNetworkBigView.retry((Function0)object);
        object = new f(this);
        noNetworkBigView.goToSetting((Function0)object);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).f()) != null) {
            k.a((String)object);
        }
        return noNetworkBigView;
    }

    public abstract String getPageStateLayoutTitle();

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
        e$a.b(this);
    }

    public void logResume() {
        e$a.c(this);
    }

    public hj.b newLogViewConfig() {
        return e$a.a(this);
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
            this.e = deviceKeyMonitor = new DeviceKeyMonitor((Context)object, this);
        }
    }

    public View onCreateView(LayoutInflater object, ViewGroup view, Bundle object2) {
        boolean bl;
        Object object3;
        Intrinsics.h(object, "inflater");
        super.onCreateView((LayoutInflater)object, (ViewGroup)view, (Bundle)object2);
        int n8 = R$layout.short_tv_fragment_default_base_layout;
        View view2 = null;
        view = ((LayoutInflater)object).inflate(n8, (ViewGroup)view, false);
        this.b = object = this.getViewBinding((LayoutInflater)object);
        int n9 = 0;
        object = null;
        if (view != null && (object2 = (FrameLayout)view.findViewById(n8 = R$id.flContent)) != null) {
            object3 = this.b;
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
        this.c = object2;
        if (view != null) {
            n9 = R$id.progressBar;
            object = (ProgressBar)view.findViewById(n9);
        }
        this.a = object;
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
        if ((object = this.e) != null) {
            ((DeviceKeyMonitor)object).b();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        Object object = this.b;
        if (object != null && (object = object.getRoot()) != null) {
            Runnable runnable2 = this.g;
            ((View)object).removeCallbacks(runnable2);
        }
        this.g = null;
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
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            yr.b.a(frameLayout);
        }
    }

    public void receiveArguments() {
    }

    public abstract void retryLoadData();

    public final void showContentView() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            int n8 = 8;
            frameLayout.setVisibility(n8);
        }
    }

    public final void showEmptyView(boolean bl) {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getEmptyView(bl);
            frameLayout.addView(view);
        }
    }

    public final void showLoadingView() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.getLoadingView();
            if (view != null) {
                frameLayout.addView(view);
            }
        }
    }

    public final void showNoNetworkView(boolean bl) {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        object = this.c;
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
        Object object = this.b;
        if (object != null && (object = object.getRoot()) != null) {
            Runnable runnable2 = this.g;
            long l8 = 200L;
            ((View)object).postDelayed(runnable2, l8);
        }
    }
}

