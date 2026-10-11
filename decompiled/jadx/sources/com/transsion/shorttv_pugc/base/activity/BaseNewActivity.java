package com.transsion.shorttv_pugc.base.activity;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.locale.d;
import com.transsion.shorttv_pugc.base.widget.NoNetworkBigView;
import com.transsion.shorttv_pugc.base.widget.j;
import g4.a;
import hj.b;
import ht.d;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import st.g;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u001f\u0010*\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b,\u0010 J\u000f\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010 J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010 J\u000f\u00102\u001a\u00020\u0017H\u0016¢\u0006\u0004\b2\u0010 J\u000f\u00103\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u0010 J\u000f\u00104\u001a\u00020\u0017H\u0016¢\u0006\u0004\b4\u0010 J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0006J\r\u0010:\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010<\u001a\u00020;H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0007H&¢\u0006\u0004\b>\u0010\u0006J\u000f\u0010?\u001a\u00020\u0007H&¢\u0006\u0004\b?\u0010\u0006J\u000f\u0010@\u001a\u00020\u0007H&¢\u0006\u0004\b@\u0010\u0006J\u000f\u0010A\u001a\u00020\u0007H&¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\u0007H&¢\u0006\u0004\bB\u0010\u0006R$\u0010J\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010N\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u001d\u0010^\u001a\u0004\u0018\u00010Y8VX\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/transsion/shorttv_pugc/base/activity/BaseNewActivity;", "Lg4/a;", "T", "Lcom/transsion/shorttv_pugc/base/activity/BaseMusicFloatActivity;", "Lht/d;", "<init>", "()V", "", "setStatusBar", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroy", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "setView", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "n0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "setImmersionStatusBar", "()Z", "Landroid/app/Activity;", "context", "c0", "(Landroid/app/Activity;)V", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "g0", "isChangeStatusBar", "", "statusColor", "()I", "isStatusDark", "isTranslucent", "h0", "isAttach", "j0", "Landroid/view/View;", "Z", "()Landroid/view/View;", "l0", "m0", "", "Y", "()Ljava/lang/String;", "e0", "f0", "d0", "i0", "retryLoadData", "Landroid/widget/FrameLayout;", "d", "Landroid/widget/FrameLayout;", "getLlRootView", "()Landroid/widget/FrameLayout;", "setLlRootView", "(Landroid/widget/FrameLayout;)V", "llRootView", "e", "getFlStateView", "setFlStateView", "flStateView", "Landroid/widget/ProgressBar;", "f", "Landroid/widget/ProgressBar;", "progressBar", "", "g", "F", "downY", "h", "moveY", "Lhj/b;", "i", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseNewActivity<T extends a> extends BaseMusicFloatActivity<T> implements d {

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f65941d;

    /* renamed from: e  reason: collision with root package name */
    private FrameLayout f65942e;

    /* renamed from: f  reason: collision with root package name */
    private ProgressBar f65943f;

    /* renamed from: g  reason: collision with root package name */
    private float f65944g;

    /* renamed from: h  reason: collision with root package name */
    private float f65945h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f65946i = LazyKt.b(new b(this));

    /* access modifiers changed from: private */
    public static final Unit a0(BaseNewActivity baseNewActivity) {
        baseNewActivity.retryLoadData();
        j.b(baseNewActivity.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b0(BaseNewActivity baseNewActivity) {
        j.c(baseNewActivity.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final b k0(BaseNewActivity baseNewActivity) {
        return baseNewActivity.newLogViewConfig();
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
            with.fitsSystemWindows(h0());
            Intrinsics.e(with);
            n0(with);
            with.init();
        }
    }

    public abstract String Y();

    public View Z() {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(this);
        noNetworkBigView.showTitle(true, Y());
        noNetworkBigView.retry(new c(this));
        noNetworkBigView.goToSetting(new d(this));
        j.a(getPageName());
        return noNetworkBigView;
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        if (context != null) {
            d.b bVar = com.transsion.shorttv_pugc.base.locale.d.f65989f;
            super.attachBaseContext(bVar.i(context, bVar.e().h()));
            return;
        }
        super.attachBaseContext(context);
    }

    public void c0(Activity activity) {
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

    public abstract void d0();

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer num;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            this.f65944g = motionEvent.getRawY();
        } else if (num != null && num.intValue() == 2) {
            float rawY = motionEvent.getRawY();
            this.f65945h = rawY;
            if (Math.abs(rawY - this.f65944g) > 50.0f) {
                g T = T();
                if (T != null) {
                    T.b();
                }
                c0(this);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public abstract void e0();

    public abstract void f0();

    public boolean g0() {
        return true;
    }

    public b getLogViewConfig() {
        return (b) this.f65946i.getValue();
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

    public final void l0() {
        FrameLayout frameLayout = this.f65942e;
        if (frameLayout != null) {
            ct.b.a(frameLayout);
        }
    }

    public final void m0() {
        FrameLayout frameLayout = this.f65942e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public void n0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    public b newLogViewConfig() {
        return d.a.a(this);
    }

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
        e0();
        f0();
        d0();
        if (m.f34545a.e()) {
            i0();
        }
        j0();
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
        d.a.b(this);
    }

    public void onResume() {
        g T;
        super.onResume();
        d.a.c(this);
        if (isAttach() && (T = T()) != null) {
            T.a(new WeakReference(this));
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        g T;
        super.onStop();
        if (isAttach() && (T = T()) != null) {
            T.e(new WeakReference(this));
        }
    }

    public abstract void retryLoadData();

    public boolean setImmersionStatusBar() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void setView() {
        setContentView(R$layout.short_tv_default_base_layout);
        this.f65941d = (FrameLayout) findViewById(R$id.llRootView);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.flContent);
        if (frameLayout != null) {
            frameLayout.addView(getMViewBinding().getRoot());
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.flStateView);
        if (frameLayout2 == null) {
            frameLayout2 = null;
        } else if (g0() && !m.f34545a.e()) {
            frameLayout2.setVisibility(0);
            frameLayout2.addView(Z());
        }
        this.f65942e = frameLayout2;
        this.f65943f = (ProgressBar) findViewById(R$id.progressBar);
    }

    public int statusColor() {
        return R$color.image_skeleton;
    }

    public void j0() {
    }
}
