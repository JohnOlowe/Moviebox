/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.locale.d;
import com.transsion.baselib.locale.d$b;
import com.transsion.baselib.report.g$a;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.activity.BaseNewActivity$onConnected$1;
import com.transsion.baseui.activity.f;
import com.transsion.baseui.activity.g;
import com.transsion.baseui.activity.h;
import com.transsion.baseui.activity.i;
import com.transsion.baseui.activity.j;
import com.transsion.room.api.IFloatingApi;
import hj.b;
import java.lang.ref.WeakReference;
import java.util.Locale;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public abstract class BaseNewActivity
extends BaseMusicFloatActivity
implements com.transsion.baselib.report.g {
    public static final int h = 8;
    private FrameLayout a;
    private FrameLayout b;
    private ProgressBar c;
    private View d;
    private float e;
    private float f;
    private final Lazy g;

    public BaseNewActivity() {
        Object object = new h(this);
        this.g = object = LazyKt.b((Function0)object);
    }

    private static final void C0(BaseNewActivity baseNewActivity) {
        baseNewActivity.A0();
    }

    public static /* synthetic */ Unit Y(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.l0(baseNewActivity);
    }

    public static /* synthetic */ void Z(BaseNewActivity baseNewActivity, View view) {
        BaseNewActivity.h0(baseNewActivity, view);
    }

    public static /* synthetic */ b a0(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.u0(baseNewActivity);
    }

    public static /* synthetic */ void b0(BaseNewActivity baseNewActivity) {
        BaseNewActivity.C0(baseNewActivity);
    }

    public static /* synthetic */ Unit c0(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.k0(baseNewActivity);
    }

    private static final void h0(BaseNewActivity baseNewActivity, View view) {
        baseNewActivity.finish();
    }

    private static final Unit k0(BaseNewActivity baseNewActivity) {
        baseNewActivity.retryLoadData();
        r.b(baseNewActivity.getPageName());
        return Unit.a;
    }

    private static final Unit l0(BaseNewActivity baseNewActivity) {
        r.c(baseNewActivity.getPageName());
        return Unit.a;
    }

    private final void setStatusBar() {
        float f9;
        boolean bl;
        boolean bl2 = this.setImmersionStatusBar();
        if (!bl2) {
            return;
        }
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl22 = this.isChangeStatusBar();
        if (bl22) {
            int n8 = this.statusColor();
            immersionBar.statusBarColor(n8);
        }
        if (bl = this.isTranslucent()) {
            boolean bl3 = false;
            f9 = 0.0f;
            immersionBar.statusBarAlpha(0.0f);
        } else {
            int n9 = 1065353216;
            f9 = 1.0f;
            immersionBar.statusBarAlpha(f9);
        }
        boolean bl4 = this.isStatusDark();
        if (bl4) {
            boolean bl5 = true;
            f9 = Float.MIN_VALUE;
            immersionBar.statusBarDarkFont(bl5);
        } else {
            boolean bl6 = false;
            f9 = 0.0f;
            immersionBar.statusBarDarkFont(false);
        }
        boolean bl7 = this.r0();
        immersionBar.fitsSystemWindows(bl7);
        Intrinsics.e(immersionBar);
        this.E0(immersionBar);
        immersionBar.init();
    }

    private static final b u0(BaseNewActivity baseNewActivity) {
        return baseNewActivity.newLogViewConfig();
    }

    public final void A0() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.j0();
            frameLayout.addView(view);
        }
    }

    public final void B0() {
        View view = this.getMViewBinding().getRoot();
        i i8 = new i(this);
        view.postDelayed(i8, 200L);
    }

    public boolean D0() {
        return false;
    }

    public void E0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    protected void attachBaseContext(Context context) {
        if (context != null) {
            d$b d$b = com.transsion.baselib.locale.d.f;
            Locale locale = d$b.e().j();
            context = d$b.k(context, locale);
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(context);
        }
    }

    public String d0() {
        return "";
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n8;
        float f9;
        Object object;
        int n9;
        if (motionEvent != null) {
            n9 = motionEvent.getAction();
            object = Integer.valueOf(n9);
        } else {
            n9 = 0;
            f9 = 0.0f;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0) {
            this.e = f9 = motionEvent.getRawY();
        } else if (object != null) {
            n9 = (Integer)object;
            n8 = 2;
            float f10 = 2.8E-45f;
            if (n9 == n8) {
                this.f = f9 = motionEvent.getRawY();
                f10 = this.e;
                f9 = Math.abs(f9 - f10);
                n8 = 1112014848;
                f10 = 50.0f;
                float f11 = f9 - f10;
                n9 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                if (n9 > 0) {
                    n9 = 0;
                    f9 = 0.0f;
                    object = new Object[]{};
                    Class<IFloatingApi> clazz = IFloatingApi.class;
                    if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
                        object.b();
                    }
                    this.m0(this);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View e0() {
        StateView stateView = new StateView(this);
        boolean bl = this.D0();
        if (bl) {
            bl = true;
            stateView.setFitsSystemWindows(bl);
        }
        String string2 = this.i0();
        String string3 = this.d0();
        stateView.showData(2, 1, true, string2, string3);
        return stateView;
    }

    public final FrameLayout f0() {
        return this.a;
    }

    public View g0() {
        Object object = this.d;
        if (object == null) {
            object = LayoutInflater.from(this);
            int n8 = R$layout.default_base_loading_layout;
            Object object2 = this.b;
            object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
            n8 = R$id.ivBack;
            AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
            object2 = new j(this);
            appCompatImageView.setOnClickListener((View.OnClickListener)object2);
            this.d = object;
        }
        return this.d;
    }

    public b getLogViewConfig() {
        return (b)this.g.getValue();
    }

    public abstract String i0();

    public boolean isAttach() {
        return true;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return false;
    }

    public View j0() {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(this);
        String string2 = this.i0();
        noNetworkBigView.showTitle(true, string2);
        Function0 function0 = new f(this);
        noNetworkBigView.retry(function0);
        function0 = new g(this);
        noNetworkBigView.goToSetting(function0);
        r.a(this.getPageName());
        return noNetworkBigView;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void m0(Activity object) {
        Throwable throwable2;
        block4: {
            Object object2;
            block3: {
                block2: {
                    try {
                        object2 = Result.Companion;
                        if (object == null) break block2;
                        object2 = "input_method";
                        object2 = ((Activity)object).getSystemService((String)object2);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object2 = null;
            }
            String string2 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager";
            Intrinsics.f(object2, string2);
            object2 = (InputMethodManager)object2;
            object = ((Activity)object).getWindow();
            object = ((Window)object).getDecorView();
            object = ((View)object).getWindowToken();
            string2 = null;
            boolean bl = ((InputMethodManager)object2).hideSoftInputFromWindow((IBinder)object, 0);
            object = bl;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public abstract void n0();

    public b newLogViewConfig() {
        return g$a.a(this);
    }

    public abstract void o0();

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        Intrinsics.h(object2, "networkCapabilities");
        super.onConnected((Network)object, (NetworkCapabilities)object2);
        object = v.a(this);
        object2 = new BaseNewActivity$onConnected$1(this, null);
        ((LifecycleCoroutineScope)object).b((Function2)object2);
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.setStatusBar();
        this.o0();
        this.p0();
        this.n0();
        object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            this.s0();
        }
        this.t0();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onDisconnected() {
        super.onDisconnected();
    }

    public void onPause() {
        super.onPause();
        g$a.b(this);
    }

    public void onResume() {
        super.onResume();
        g$a.c(this);
        boolean bl = this.isAttach();
        if (bl) {
            bl = false;
            Object object = new Object[]{};
            Object object2 = IFloatingApi.class;
            if ((object = (IFloatingApi)TheRouter.d(object2, (Object[])object)) != null) {
                object2 = new Object(this);
                object.g((WeakReference)object2);
            }
        }
    }

    protected void onStop() {
        super.onStop();
        boolean bl = this.isAttach();
        if (bl) {
            bl = false;
            Object object = new Object[]{};
            Object object2 = IFloatingApi.class;
            if ((object = (IFloatingApi)TheRouter.d(object2, (Object[])object)) != null) {
                object2 = new Object(this);
                object.i((WeakReference)object2);
            }
        }
    }

    public abstract void p0();

    public boolean q0() {
        return true;
    }

    public boolean r0() {
        return true;
    }

    public abstract void retryLoadData();

    public abstract void s0();

    public boolean setImmersionStatusBar() {
        return true;
    }

    protected void setView() {
        Object object;
        int n8 = R$layout.default_base_layout;
        this.setContentView(n8);
        n8 = R$id.llRootView;
        View view = (FrameLayout)this.findViewById(n8);
        this.a = view;
        n8 = R$id.flContent;
        view = (FrameLayout)this.findViewById(n8);
        if (view != null) {
            object = this.getMViewBinding().getRoot();
            ((ViewGroup)view).addView((View)object);
        }
        if ((view = (FrameLayout)this.findViewById(n8 = R$id.flStateView)) != null) {
            boolean bl = this.q0();
            if (bl && !(bl = ((m)(object = m.a)).e())) {
                bl = false;
                view.setVisibility(0);
                object = this.j0();
                ((ViewGroup)view).addView((View)object);
            }
        } else {
            n8 = 0;
            view = null;
        }
        this.b = view;
        n8 = R$id.progressBar;
        view = (ProgressBar)this.findViewById(n8);
        this.c = view;
    }

    public int statusColor() {
        return R$color.bg_01;
    }

    public void t0() {
    }

    public final void v0() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            jg.c.e(frameLayout);
        }
    }

    public final void w0() {
        this.setStatusBar();
    }

    public final void x0() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            int n8 = 8;
            frameLayout.setVisibility(n8);
        }
    }

    public final void y0() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.e0();
            frameLayout.addView(view);
        }
    }

    public final void z0() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            View view = this.g0();
            frameLayout.addView(view);
        }
    }
}

