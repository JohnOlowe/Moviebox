/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.activity;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.activity.BaseMusicFloatActivity;
import com.transsion.shorttv_pugc.base.activity.BaseNewActivity$onConnected$1;
import com.transsion.shorttv_pugc.base.activity.b;
import com.transsion.shorttv_pugc.base.activity.c;
import com.transsion.shorttv_pugc.base.activity.d;
import com.transsion.shorttv_pugc.base.locale.d$b;
import com.transsion.shorttv_pugc.base.widget.NoNetworkBigView;
import com.transsion.shorttv_pugc.base.widget.j;
import ht.d$a;
import java.lang.ref.WeakReference;
import java.util.Locale;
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
import st.g;

public abstract class BaseNewActivity
extends BaseMusicFloatActivity
implements ht.d {
    private FrameLayout d;
    private FrameLayout e;
    private ProgressBar f;
    private float g;
    private float h;
    private final Lazy i;

    public BaseNewActivity() {
        Object object = new b(this);
        this.i = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit V(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.a0(baseNewActivity);
    }

    public static /* synthetic */ hj.b W(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.k0(baseNewActivity);
    }

    public static /* synthetic */ Unit X(BaseNewActivity baseNewActivity) {
        return BaseNewActivity.b0(baseNewActivity);
    }

    private static final Unit a0(BaseNewActivity baseNewActivity) {
        baseNewActivity.retryLoadData();
        j.b(baseNewActivity.getPageName());
        return Unit.a;
    }

    private static final Unit b0(BaseNewActivity baseNewActivity) {
        j.c(baseNewActivity.getPageName());
        return Unit.a;
    }

    private static final hj.b k0(BaseNewActivity baseNewActivity) {
        return baseNewActivity.newLogViewConfig();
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
        boolean bl7 = this.h0();
        immersionBar.fitsSystemWindows(bl7);
        Intrinsics.e(immersionBar);
        this.n0(immersionBar);
        immersionBar.init();
    }

    public abstract String Y();

    public View Z() {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(this);
        String string2 = this.Y();
        noNetworkBigView.showTitle(true, string2);
        Function0 function0 = new c(this);
        noNetworkBigView.retry(function0);
        function0 = new d(this);
        noNetworkBigView.goToSetting(function0);
        j.a(this.getPageName());
        return noNetworkBigView;
    }

    protected void attachBaseContext(Context context) {
        if (context != null) {
            d$b d$b = com.transsion.shorttv_pugc.base.locale.d.f;
            Locale locale = d$b.e().h();
            context = d$b.i(context, locale);
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(context);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c0(Activity object) {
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

    public abstract void d0();

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n8;
        float f9;
        Object object;
        int n9;
        if (motionEvent != null) {
            n9 = motionEvent.getAction();
            object = n9;
        } else {
            n9 = 0;
            f9 = 0.0f;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0) {
            this.g = f9 = motionEvent.getRawY();
        } else if (object != null) {
            n9 = (Integer)object;
            n8 = 2;
            float f10 = 2.8E-45f;
            if (n9 == n8) {
                this.h = f9 = motionEvent.getRawY();
                f10 = this.g;
                f9 = Math.abs(f9 - f10);
                n8 = 1112014848;
                f10 = 50.0f;
                float f11 = f9 - f10;
                n9 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                if (n9 > 0) {
                    object = this.T();
                    if (object != null) {
                        object.b();
                    }
                    this.c0(this);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public abstract void e0();

    public abstract void f0();

    public boolean g0() {
        return true;
    }

    public hj.b getLogViewConfig() {
        return (hj.b)this.i.getValue();
    }

    public boolean h0() {
        return true;
    }

    public abstract void i0();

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

    public void j0() {
    }

    public final void l0() {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            ct.b.a(frameLayout);
        }
    }

    public final void m0() {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            int n8 = 8;
            frameLayout.setVisibility(n8);
        }
    }

    public void n0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    public hj.b newLogViewConfig() {
        return d$a.a(this);
    }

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
        this.e0();
        this.f0();
        this.d0();
        object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            this.i0();
        }
        this.j0();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onDisconnected() {
        super.onDisconnected();
    }

    public void onPause() {
        super.onPause();
        d$a.b(this);
    }

    public void onResume() {
        g g9;
        super.onResume();
        d$a.c(this);
        boolean bl = this.isAttach();
        if (bl && (g9 = this.T()) != null) {
            WeakReference<BaseNewActivity> weakReference = new WeakReference<BaseNewActivity>(this);
            g9.a(weakReference);
        }
    }

    protected void onStop() {
        g g9;
        super.onStop();
        boolean bl = this.isAttach();
        if (bl && (g9 = this.T()) != null) {
            WeakReference<BaseNewActivity> weakReference = new WeakReference<BaseNewActivity>(this);
            g9.e(weakReference);
        }
    }

    public abstract void retryLoadData();

    public boolean setImmersionStatusBar() {
        return true;
    }

    protected void setView() {
        Object object;
        int n8 = R$layout.short_tv_default_base_layout;
        this.setContentView(n8);
        n8 = R$id.llRootView;
        View view = (FrameLayout)this.findViewById(n8);
        this.d = view;
        n8 = R$id.flContent;
        view = (FrameLayout)this.findViewById(n8);
        if (view != null) {
            object = this.getMViewBinding().getRoot();
            ((ViewGroup)view).addView((View)object);
        }
        if ((view = (FrameLayout)this.findViewById(n8 = R$id.flStateView)) != null) {
            boolean bl = this.g0();
            if (bl && !(bl = ((m)(object = m.a)).e())) {
                bl = false;
                view.setVisibility(0);
                object = this.Z();
                ((ViewGroup)view).addView((View)object);
            }
        } else {
            n8 = 0;
            view = null;
        }
        this.e = view;
        n8 = R$id.progressBar;
        view = (ProgressBar)this.findViewById(n8);
        this.f = view;
    }

    public int statusColor() {
        return R$color.image_skeleton;
    }
}

