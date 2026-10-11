package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import lt.a;

/* compiled from: source */
final class ToastImpl {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final Handler f66151g = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final a f66152a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final i f66153b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f66154c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f66155d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f66156e = new Runnable() {
        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            ToastImpl.this.e();
        }

        public void run() {
            int i11;
            long j11;
            Activity a11 = ToastImpl.this.f66153b.a();
            if (a11 != null && !a11.isFinishing() && !a11.isDestroyed()) {
                if (ToastImpl.this.f66152a.getView() == null || !(ToastImpl.this.f66152a.getView().getTag() instanceof Integer)) {
                    i11 = -2;
                } else {
                    i11 = a0.a((float) ((Integer) ToastImpl.this.f66152a.getView().getTag()).intValue());
                }
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -2;
                layoutParams.width = i11;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 16973828;
                if (ToastImpl.this.f66152a.a()) {
                    layoutParams.flags = Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                } else {
                    layoutParams.flags = 152;
                }
                layoutParams.packageName = ToastImpl.this.f66154c;
                layoutParams.gravity = ToastImpl.this.f66152a.getGravity();
                layoutParams.x = ToastImpl.this.f66152a.getXOffset();
                layoutParams.y = ToastImpl.this.f66152a.getYOffset();
                layoutParams.verticalMargin = ToastImpl.this.f66152a.getVerticalMargin();
                layoutParams.horizontalMargin = ToastImpl.this.f66152a.getHorizontalMargin();
                WindowManager windowManager = (WindowManager) a11.getSystemService("window");
                if (windowManager != null) {
                    try {
                        windowManager.addView(ToastImpl.this.f66152a.getView(), layoutParams);
                        Handler d11 = ToastImpl.f66151g;
                        f fVar = new f(this);
                        if (ToastImpl.this.f66152a.getDuration() == 1) {
                            j11 = ToastStrategy.LONG_DURATION_TIMEOUT;
                        } else {
                            j11 = 2000;
                        }
                        d11.postDelayed(fVar, j11);
                        ToastImpl.this.f66153b.b(ToastImpl.this);
                        ToastImpl.this.g(true);
                    } catch (WindowManager.BadTokenException | IllegalStateException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    };

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f66157f = new Runnable() {
        public void run() {
            try {
                Activity a11 = ToastImpl.this.f66153b.a();
                if (a11 != null) {
                    WindowManager windowManager = (WindowManager) a11.getSystemService("window");
                    if (windowManager != null) {
                        windowManager.removeViewImmediate(ToastImpl.this.f66152a.getView());
                        ToastImpl.this.f66153b.c();
                        ToastImpl.this.g(false);
                        return;
                    }
                }
                ToastImpl.this.f66153b.c();
                ToastImpl.this.g(false);
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            } catch (Throwable th2) {
                ToastImpl.this.f66153b.c();
                ToastImpl.this.g(false);
                throw th2;
            }
        }
    };

    ToastImpl(Activity activity, a aVar) {
        this.f66152a = aVar;
        this.f66154c = activity.getPackageName();
        this.f66153b = new i(activity);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (f()) {
            Handler handler = f66151g;
            handler.removeCallbacks(this.f66157f);
            handler.post(this.f66157f);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f66155d;
    }

    /* access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f66155d = z10;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        if (!f()) {
            Handler handler = f66151g;
            handler.removeCallbacks(this.f66156e);
            handler.post(this.f66156e);
        }
    }
}
