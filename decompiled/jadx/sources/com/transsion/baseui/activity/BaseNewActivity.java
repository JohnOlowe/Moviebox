package com.transsion.baseui.activity;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.locale.d;
import com.transsion.baselib.report.g;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.room.api.IFloatingApi;
import g4.a;
import hj.b;
import java.lang.ref.WeakReference;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010!J\u000f\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010!J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0017H\u0016¢\u0006\u0004\b2\u0010!J\u000f\u00103\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u0010!J\u000f\u00104\u001a\u00020\u0017H\u0016¢\u0006\u0004\b4\u0010!J\u000f\u00105\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u0010!J\u000f\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b6\u0010!J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0006J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0011\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b?\u0010=J\r\u0010@\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\u0006J\r\u0010A\u001a\u00020\u0007¢\u0006\u0004\bA\u0010\u0006J\r\u0010B\u001a\u00020\u0007¢\u0006\u0004\bB\u0010\u0006J\r\u0010C\u001a\u00020\u0007¢\u0006\u0004\bC\u0010\u0006J\r\u0010D\u001a\u00020\u0007¢\u0006\u0004\bD\u0010\u0006J\r\u0010E\u001a\u00020\u0007¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u000208H&¢\u0006\u0004\bF\u0010:J\u000f\u0010G\u001a\u00020\u0007H&¢\u0006\u0004\bG\u0010\u0006J\u000f\u0010H\u001a\u00020\u0007H&¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\u0007H&¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\u0007H&¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\u0007H&¢\u0006\u0004\bK\u0010\u0006R$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010W\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u001d\u0010j\u001a\u0004\u0018\u00010e8VX\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lcom/transsion/baseui/activity/BaseNewActivity;", "Lg4/a;", "T", "Lcom/transsion/baseui/activity/BaseMusicFloatActivity;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "setStatusBar", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroy", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "setView", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "E0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "w0", "setImmersionStatusBar", "()Z", "Landroid/app/Activity;", "context", "m0", "(Landroid/app/Activity;)V", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "q0", "isChangeStatusBar", "", "statusColor", "()I", "isStatusDark", "isTranslucent", "r0", "isAttach", "D0", "t0", "", "d0", "()Ljava/lang/String;", "Landroid/view/View;", "e0", "()Landroid/view/View;", "j0", "g0", "v0", "x0", "y0", "z0", "A0", "B0", "i0", "o0", "p0", "n0", "s0", "retryLoadData", "Landroid/widget/FrameLayout;", "a", "Landroid/widget/FrameLayout;", "f0", "()Landroid/widget/FrameLayout;", "setLlRootView", "(Landroid/widget/FrameLayout;)V", "llRootView", "b", "getFlStateView", "setFlStateView", "flStateView", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", "progressBar", "d", "Landroid/view/View;", "loadingView", "", "e", "F", "downY", "f", "moveY", "Lhj/b;", "g", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseNewActivity<T extends a> extends BaseMusicFloatActivity<T> implements g {

    /* renamed from: h  reason: collision with root package name */
    public static final int f1689h = 8;

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f1690a;

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f1691b;

    /* renamed from: c  reason: collision with root package name */
    private ProgressBar f1692c;

    /* renamed from: d  reason: collision with root package name */
    private View f1693d;

    /* renamed from: e  reason: collision with root package name */
    private float f1694e;

    /* renamed from: f  reason: collision with root package name */
    private float f1695f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f1696g = LazyKt.b(new h(this));

    /* access modifiers changed from: private */
    public static final void C0(BaseNewActivity baseNewActivity) {
        baseNewActivity.A0();
    }

    /* access modifiers changed from: private */
    public static final void h0(BaseNewActivity baseNewActivity, View view) {
        baseNewActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit k0(BaseNewActivity baseNewActivity) {
        baseNewActivity.retryLoadData();
        r.b(baseNewActivity.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l0(BaseNewActivity baseNewActivity) {
        r.c(baseNewActivity.getPageName());
        return Unit.f74408a;
    }

    private final void setStatusBar() {
        if (setImmersionStatusBar()) {
            ImmersionBar with = ImmersionBar.with((Activity) this);
            if (isChangeStatusBar()) {
                with.statusBarColor(statusColor());
            }
            if (isTranslucent()) {
                with.statusBarAlpha(0.0f);
            } else {
                with.statusBarAlpha(1.0f);
            }
            if (isStatusDark()) {
                with.statusBarDarkFont(true);
            } else {
                with.statusBarDarkFont(false);
            }
            with.fitsSystemWindows(r0());
            Intrinsics.e(with);
            E0(with);
            with.init();
        }
    }

    /* access modifiers changed from: private */
    public static final b u0(BaseNewActivity baseNewActivity) {
        return baseNewActivity.newLogViewConfig();
    }

    public final void A0() {
        FrameLayout frameLayout = this.f1691b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(j0());
        }
    }

    public final void B0() {
        getMViewBinding().getRoot().postDelayed(new i(this), 200);
    }

    public boolean D0() {
        return false;
    }

    public void E0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        if (context != null) {
            d.b bVar = d.f1643f;
            super.attachBaseContext(bVar.k(context, bVar.e().j()));
            return;
        }
        super.attachBaseContext(context);
    }

    public String d0() {
        return "";
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer num;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            this.f1694e = motionEvent.getRawY();
        } else if (num != null && num.intValue() == 2) {
            float rawY = motionEvent.getRawY();
            this.f1695f = rawY;
            if (Math.abs(rawY - this.f1694e) > 50.0f) {
                IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
                if (iFloatingApi != null) {
                    iFloatingApi.b();
                }
                m0(this);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View e0() {
        StateView stateView = new StateView(this);
        if (D0()) {
            stateView.setFitsSystemWindows(true);
        }
        stateView.showData(2, 1, true, i0(), d0());
        return stateView;
    }

    public final FrameLayout f0() {
        return this.f1690a;
    }

    public View g0() {
        if (this.f1693d == null) {
            View inflate = LayoutInflater.from(this).inflate(R$layout.default_base_loading_layout, this.f1691b, false);
            ((AppCompatImageView) inflate.findViewById(R$id.ivBack)).setOnClickListener(new j(this));
            this.f1693d = inflate;
        }
        return this.f1693d;
    }

    public b getLogViewConfig() {
        return (b) this.f1696g.getValue();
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
        noNetworkBigView.showTitle(true, i0());
        noNetworkBigView.retry(new f(this));
        noNetworkBigView.goToSetting(new g(this));
        r.a(getPageName());
        return noNetworkBigView;
    }

    public void m0(Activity activity) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (activity != null) {
                obj = activity.getSystemService("input_method");
            } else {
                obj = null;
            }
            Intrinsics.f(obj, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            Result.m1constructorimpl(Boolean.valueOf(((InputMethodManager) obj).hideSoftInputFromWindow(activity.getWindow().getDecorView().getWindowToken(), 0)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public abstract void n0();

    public b newLogViewConfig() {
        return g.a.a(this);
    }

    public abstract void o0();

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        v.a(this).b(new BaseNewActivity$onConnected$1(this, (Continuation<? super BaseNewActivity$onConnected$1>) null));
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBar();
        o0();
        p0();
        n0();
        if (m.f34545a.e()) {
            s0();
        }
        t0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }

    public void onDisconnected() {
        super.onDisconnected();
    }

    public void onPause() {
        super.onPause();
        g.a.b(this);
    }

    public void onResume() {
        super.onResume();
        g.a.c(this);
        if (isAttach()) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.g(new WeakReference(this));
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        if (isAttach()) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.i(new WeakReference(this));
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

    /* access modifiers changed from: protected */
    public void setView() {
        setContentView(R$layout.default_base_layout);
        this.f1690a = (FrameLayout) findViewById(R$id.llRootView);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.flContent);
        if (frameLayout != null) {
            frameLayout.addView(getMViewBinding().getRoot());
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.flStateView);
        if (frameLayout2 == null) {
            frameLayout2 = null;
        } else if (q0() && !m.f34545a.e()) {
            frameLayout2.setVisibility(0);
            frameLayout2.addView(j0());
        }
        this.f1691b = frameLayout2;
        this.f1692c = (ProgressBar) findViewById(R$id.progressBar);
    }

    public int statusColor() {
        return R$color.bg_01;
    }

    public void t0() {
    }

    public final void v0() {
        FrameLayout frameLayout = this.f1691b;
        if (frameLayout != null) {
            c.e(frameLayout);
        }
    }

    public final void w0() {
        setStatusBar();
    }

    public final void x0() {
        FrameLayout frameLayout = this.f1691b;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void y0() {
        FrameLayout frameLayout = this.f1691b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(e0());
        }
    }

    public final void z0() {
        FrameLayout frameLayout = this.f1691b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(g0());
        }
    }
}
