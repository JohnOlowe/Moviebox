/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.activity;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.base.activity.BaseMusicFloatActivity;
import com.transsion.shorttv.base.activity.a;
import com.transsion.shorttv.base.activity.b;
import com.transsion.shorttv.base.locale.d;
import com.transsion.shorttv.base.locale.d$b;
import ds.e;
import ds.e$a;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qs.j;
import z0.c;

public abstract class BaseActivity
extends BaseMusicFloatActivity
implements e {
    private final Lazy d;
    private float e;
    private float f;

    public BaseActivity() {
        Object object = new a(this);
        this.d = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ hj.b V(BaseActivity baseActivity) {
        return BaseActivity.X(baseActivity);
    }

    public static /* synthetic */ WindowInsetsCompat W(View view, WindowInsetsCompat windowInsetsCompat) {
        return BaseActivity.Y(view, windowInsetsCompat);
    }

    private static final hj.b X(BaseActivity baseActivity) {
        return baseActivity.newLogViewConfig();
    }

    private static final WindowInsetsCompat Y(View view, WindowInsetsCompat object) {
        Intrinsics.h(view, "v");
        Intrinsics.h(object, "insets");
        int n8 = WindowInsetsCompat$Type.systemBars();
        object = ((WindowInsetsCompat)object).getInsets(n8);
        Intrinsics.g(object, "getInsets(...)");
        n8 = view.getPaddingLeft();
        int n9 = view.getPaddingTop();
        int n10 = view.getPaddingRight();
        int n11 = ((c)object).d;
        view.setPadding(n8, n9, n10, n11);
        return WindowInsetsCompat.CONSUMED;
    }

    protected void attachBaseContext(Context context) {
        if (context != null) {
            d$b d$b = com.transsion.shorttv.base.locale.d.f;
            Locale locale = d$b.e().h();
            context = d$b.i(context, locale);
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(context);
        }
    }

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
                if (n9 > 0 && (object = this.T()) != null) {
                    object.b();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public hj.b getLogViewConfig() {
        return (hj.b)this.d.getValue();
    }

    public void initView(Bundle bundle) {
    }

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

    public hj.b newLogViewConfig() {
        return e$a.a(this);
    }

    protected void onCreate(Bundle bundle) {
        this.getWindow().clearFlags(0x8000000);
        this.getWindow().addFlags(-1 << -1);
        Object object = this.getWindow();
        int n8 = -16777216;
        ((Window)object).setNavigationBarColor(n8);
        super.onCreate(bundle);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 35;
        if (n9 >= n10) {
            WindowCompat.setDecorFitsSystemWindows(this.getWindow(), false);
            object = this.getWindow().getDecorView();
            n10 = 0x1020002;
            object = ((View)object).findViewById(n10);
            b b9 = new b();
            ViewCompat.setOnApplyWindowInsetsListener((View)object, b9);
            ((View)object).setBackgroundColor(n8);
        }
        this.setStatusBar();
        this.initView(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        e$a.b(this);
    }

    public void onResume() {
        j j8;
        super.onResume();
        e$a.c(this);
        boolean bl = this.isAttach();
        if (bl && (j8 = this.T()) != null) {
            WeakReference<BaseActivity> weakReference = new WeakReference<BaseActivity>(this);
            j8.a(weakReference);
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        j j8;
        super.onStop();
        boolean bl = this.isAttach();
        if (bl && (j8 = this.T()) != null) {
            WeakReference<BaseActivity> weakReference = new WeakReference<BaseActivity>(this);
            j8.e(weakReference);
        }
    }

    public boolean setImmersionStatusBar() {
        return true;
    }

    public void setStatusBar() {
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
        immersionBar.init();
    }

    protected void setView() {
        int n8 = R$layout.short_tv_base_layout_with_no_network;
        this.setContentView(n8);
        n8 = R$id.llRootView;
        FrameLayout frameLayout = (FrameLayout)this.findViewById(n8);
        if (frameLayout != null) {
            View view = this.getMViewBinding().getRoot();
            frameLayout.addView(view);
        }
    }

    public int statusColor() {
        return R$color.image_skeleton;
    }
}

