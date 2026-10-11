/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import ak.x;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.core.view.r2;
import androidx.core.view.z;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.locale.d;
import com.transsion.baselib.locale.d$b;
import com.transsion.baselib.report.g;
import com.transsion.baselib.report.g$a;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.activity.a;
import com.transsion.baseui.activity.b;
import com.transsion.baseui.activity.c;
import com.transsion.room.api.IFloatingApi;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseActivity
extends BaseMusicFloatActivity
implements g {
    public static final int $stable = 8;
    private float downY;
    private final Lazy logViewConfig$delegate;
    private float moveY;

    public BaseActivity() {
        Object object = new b(this);
        this.logViewConfig$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ hj.b Y(BaseActivity baseActivity) {
        return BaseActivity.d0(baseActivity);
    }

    public static /* synthetic */ void Z(BaseActivity baseActivity, DefaultView defaultView, View view) {
        BaseActivity.c0(baseActivity, defaultView, view);
    }

    public static /* synthetic */ WindowInsetsCompat a0(View view, BaseActivity baseActivity, View view2, WindowInsetsCompat windowInsetsCompat) {
        return BaseActivity.b0(view, baseActivity, view2, windowInsetsCompat);
    }

    private static final WindowInsetsCompat b0(View object, BaseActivity baseActivity, View object2, WindowInsetsCompat windowInsetsCompat) {
        Object object3 = "insets";
        Intrinsics.h(windowInsetsCompat, (String)object3);
        int n8 = WindowInsetsCompat$Type.navigationBars();
        n8 = windowInsetsCompat.isVisible(n8) ? 1 : 0;
        if (n8 != 0) {
            n8 = WindowInsetsCompat$Type.navigationBars();
            object3 = windowInsetsCompat.getInsets(n8);
            n8 = ((z0.c)object3).d;
        } else {
            n8 = dk.a.b(8);
        }
        if (n8 > 0) {
            if (object != null) {
                object2 = ((View)object).getLayoutParams();
                ((ViewGroup.LayoutParams)object2).height = n8;
                ((View)object).setVisibility(0);
            } else {
                if (object2 != null) {
                    ((View)object2).setPadding(0, 0, 0, n8);
                }
                if (object2 != null) {
                    int n9 = R$color.bg_01;
                    n9 = androidx.core.content.b.getColor(baseActivity, n9);
                    ((View)object2).setBackgroundColor(n9);
                }
            }
        }
        if ((object = z.a(baseActivity.getWindow().getDecorView())) != null) {
            int n10 = 16;
            r2.a((WindowInsetsController)object, 0, n10);
        }
        ViewCompat.setOnApplyWindowInsetsListener(baseActivity.getWindow().getDecorView(), null);
        return windowInsetsCompat;
    }

    private static final void c0(BaseActivity baseActivity, DefaultView defaultView, View view) {
        baseActivity.retryLoadData();
        defaultView.setVisibility(8);
    }

    public static /* synthetic */ void changeStatusFontColor$default(BaseActivity object, boolean bl, boolean bl2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                bl2 = false;
            }
            ((BaseActivity)object).changeStatusFontColor(bl, bl2);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeStatusFontColor");
        throw object;
    }

    private static final hj.b d0(BaseActivity baseActivity) {
        return baseActivity.newLogViewConfig();
    }

    protected void attachBaseContext(Context context) {
        if (context != null) {
            d$b d$b = d.f;
            Locale locale = d$b.e().j();
            context = d$b.k(context, locale);
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(context);
        }
    }

    public void changeStatusFontColor(boolean bl, boolean bl2) {
        x x8;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl3 = false;
        if (!bl && !(bl = (x8 = x.a).a())) {
            bl3 = true;
        }
        immersionBar.statusBarDarkFont(bl3);
        immersionBar.init();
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
            this.downY = f9 = motionEvent.getRawY();
        } else if (object != null) {
            n9 = (Integer)object;
            n8 = 2;
            float f10 = 2.8E-45f;
            if (n9 == n8) {
                this.moveY = f9 = motionEvent.getRawY();
                f10 = this.downY;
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
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void fitAndroidV(View view) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 35;
        if (n8 >= n9) {
            View view2 = this.getWindow().getDecorView();
            c c9 = new c(view, this);
            ViewCompat.setOnApplyWindowInsetsListener(view2, c9);
        }
    }

    public final View getEmptyView(Context object, boolean bl) {
        Object object2;
        Intrinsics.h(object, "context");
        DefaultView defaultView = new DefaultView((Context)object);
        defaultView.setDefaultImageViewVisibility(0);
        String string2 = "getString(...)";
        if (bl) {
            int n8 = R$mipmap.ic_no_network;
            defaultView.setDefaultImage(n8);
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            object2 = ((Context)object).getString(n9);
            Intrinsics.g(object2, string2);
            defaultView.setDescText((CharSequence)object2);
        } else {
            int n10 = R$mipmap.ic_no_content;
            defaultView.setDefaultImage(n10);
            int n11 = com.tn.lib.widget.R$string.no_content;
            object2 = ((Context)object).getString(n11);
            Intrinsics.g(object2, string2);
            defaultView.setDescText((CharSequence)object2);
        }
        object2 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object2));
        defaultView.setBtnVisibility(0);
        int n12 = R$string.retry_text;
        object = ((Context)object).getString(n12);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new a(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    public hj.b getLogViewConfig() {
        return (hj.b)this.logViewConfig$delegate.getValue();
    }

    public boolean hasAd() {
        return false;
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

    public void loadTwoLevelAd() {
    }

    public hj.b newLogViewConfig() {
        return g$a.a(this);
    }

    public void onAction(String string2, float f9, float f10) {
        Intrinsics.h(string2, "action");
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setStatusBar();
        this.initView(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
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

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
        Object object = new Object[]{};
        WeakReference<BaseActivity> weakReference = IFloatingApi.class;
        object = (IFloatingApi)TheRouter.d(weakReference, (Object[])object);
        if (object != null) {
            weakReference = new WeakReference<BaseActivity>(this);
            object.i(weakReference);
        }
    }

    public void retryLoadData() {
    }

    public boolean setImmersionStatusBar() {
        return true;
    }

    public void setStateCallback(Function1 function1) {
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
        }
        immersionBar.init();
    }

    protected void setView() {
        int n8 = R$layout.base_layout_with_no_network;
        this.setContentView(n8);
        n8 = R$id.llRootView;
        FrameLayout frameLayout = (FrameLayout)this.findViewById(n8);
        if (frameLayout != null) {
            View view = this.getMViewBinding().getRoot();
            frameLayout.addView(view);
        }
    }

    public int statusColor() {
        return R$color.bg_01;
    }
}

