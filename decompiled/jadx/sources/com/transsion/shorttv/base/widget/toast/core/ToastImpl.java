package com.transsion.shorttv.base.widget.toast.core;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import gs.a;

/* compiled from: source */
final class ToastImpl {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final Handler f65170g = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final a f65171a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final i f65172b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f65173c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f65174d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f65175e = new Runnable() {
        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            ToastImpl.this.e();
        }

        public void run() {
            int i11;
            long j11;
            Activity a11 = ToastImpl.this.f65172b.a();
            if (a11 != null && !a11.isFinishing() && !a11.isDestroyed()) {
                if (ToastImpl.this.f65171a.getView() == null || !(ToastImpl.this.f65171a.getView().getTag() instanceof Integer)) {
                    i11 = -2;
                } else {
                    i11 = a0.a((float) ((Integer) ToastImpl.this.f65171a.getView().getTag()).intValue());
                }
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -2;
                layoutParams.width = i11;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 16973828;
                if (ToastImpl.this.f65171a.a()) {
                    layoutParams.flags = Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                } else {
                    layoutParams.flags = 152;
                }
                layoutParams.packageName = ToastImpl.this.f65173c;
                layoutParams.gravity = ToastImpl.this.f65171a.getGravity();
                layoutParams.x = ToastImpl.this.f65171a.getXOffset();
                layoutParams.y = ToastImpl.this.f65171a.getYOffset();
                layoutParams.verticalMargin = ToastImpl.this.f65171a.getVerticalMargin();
                layoutParams.horizontalMargin = ToastImpl.this.f65171a.getHorizontalMargin();
                WindowManager windowManager = (WindowManager) a11.getSystemService("window");
                if (windowManager != null) {
                    try {
                        windowManager.addView(ToastImpl.this.f65171a.getView(), layoutParams);
                        Handler d11 = ToastImpl.f65170g;
                        f fVar = new f(this);
                        if (ToastImpl.this.f65171a.getDuration() == 1) {
                            j11 = ToastStrategy.LONG_DURATION_TIMEOUT;
                        } else {
                            j11 = 2000;
                        }
                        d11.postDelayed(fVar, j11);
                        ToastImpl.this.f65172b.b(ToastImpl.this);
                        ToastImpl.this.g(true);
                    } catch (WindowManager.BadTokenException | IllegalStateException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    };

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f65176f = new Runnable() {
        public void run() {
            try {
                Activity a11 = ToastImpl.this.f65172b.a();
                if (a11 != null) {
                    WindowManager windowManager = (WindowManager) a11.getSystemService("window");
                    if (windowManager != null) {
                        windowManager.removeViewImmediate(ToastImpl.this.f65171a.getView());
                        ToastImpl.this.f65172b.c();
                        ToastImpl.this.g(false);
                        return;
                    }
                }
                ToastImpl.this.f65172b.c();
                ToastImpl.this.g(false);
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            } catch (Throwable th2) {
                ToastImpl.this.f65172b.c();
                ToastImpl.this.g(false);
                throw th2;
            }
        }
    };

    ToastImpl(Activity activity, a aVar) {
        this.f65171a = aVar;
        this.f65173c = activity.getPackageName();
        this.f65172b = new i(activity);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (f()) {
            Handler handler = f65170g;
            handler.removeCallbacks(this.f65176f);
            handler.post(this.f65176f);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f65174d;
    }

    /* access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f65174d = z10;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        if (!f()) {
            Handler handler = f65170g;
            handler.removeCallbacks(this.f65175e);
            handler.post(this.f65175e);
        }
    }
}
