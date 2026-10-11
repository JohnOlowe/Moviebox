/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import ck.k;
import ck.l;
import ck.m;
import ck.n;
import ck.o;
import ck.p;
import ck.q;
import ck.r;
import ck.s;
import ck.t;
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.h;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$a;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$b;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$c;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$d;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import z0.c;

public abstract class BaseSwipeDismissDialog
extends BaseDialog {
    private View c;
    private GestureDetector d;
    private VelocityTracker e;
    private boolean f;
    private float g;
    private float h;
    private int i = -1;
    private ValueAnimator j;
    private Function0 k;
    private final Lazy l;
    private final BaseSwipeDismissDialog$a m;
    private boolean n;

    public BaseSwipeDismissDialog() {
        Object object = new l(this);
        this.l = object = LazyKt.b((Function0)object);
        this.m = object = new BaseSwipeDismissDialog$a(0.0f, 0.0f, 0L, 0L, 0.0f, false, 63, null);
    }

    public static final /* synthetic */ boolean A0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        return baseSwipeDismissDialog.f;
    }

    private final void B0() {
        Object object = this.c;
        if (object == null) {
            this.dismissAllowingStateLoss();
            return;
        }
        this.L0();
        float f9 = ((View)object).getTranslationY();
        float f10 = ((View)object).getHeight();
        Object object2 = new float[]{0.0f, 1.0f};
        object2 = ValueAnimator.ofFloat(object2);
        long l8 = this.X0().b();
        object2.setDuration(l8);
        Object object3 = new DecelerateInterpolator();
        object2.setInterpolator((TimeInterpolator)object3);
        object3 = new k((View)object, f9, f10);
        object2.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object3);
        Intrinsics.e(object2);
        object = new BaseSwipeDismissDialog$c(this);
        object2.addListener((Animator.AnimatorListener)object);
        object2.start();
        this.j = object2;
    }

    private static final void C0(View view, float f9, float f10, ValueAnimator object) {
        Intrinsics.h(object, "animator");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        float f11 = ((Float)object).floatValue();
        f10 = (f10 - f9) * f11;
        view.setTranslationY(f9 += f10);
    }

    private final void D0() {
        View view = this.c;
        if (view == null) {
            return;
        }
        this.L0();
        float f9 = view.getTranslationY();
        Object object = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
        if (f11 == false) {
            return;
        }
        object = new float[]{0.0f, 1.0f};
        object = ValueAnimator.ofFloat(object);
        long l8 = this.X0().e();
        object.setDuration(l8);
        Object object2 = new DecelerateInterpolator();
        object.setInterpolator((TimeInterpolator)object2);
        object2 = new m(view, f9);
        object.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        Intrinsics.e(object);
        BaseSwipeDismissDialog$d baseSwipeDismissDialog$d = new BaseSwipeDismissDialog$d(view);
        object.addListener(baseSwipeDismissDialog$d);
        object.start();
        this.j = object;
    }

    private static final void E0(View view, float f9, ValueAnimator object) {
        Intrinsics.h(object, "animator");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        float f10 = ((Float)object).floatValue();
        float f11 = 1.0f - f10;
        view.setTranslationY(f9 *= f11);
    }

    private static final Unit G0(BaseSwipeDismissDialog object, FrameLayout object2, float f9, View view) {
        int n8;
        int n9;
        object = ((DialogFragment)object).getDialog();
        Object object3 = null;
        if (object == null || (object = ((Dialog)object).getWindow()) == null || (object = ((Window)object).getDecorView()) == null || (n9 = ((Number)(object = Integer.valueOf(n8 = ((View)object).getHeight()))).intValue()) <= 0) {
            n8 = 0;
            object = null;
        }
        int n10 = ((View)object2).getHeight();
        object2 = n10;
        n9 = ((Number)object2).intValue();
        if (n9 > 0) {
            object3 = object2;
        }
        n8 = object != null ? (Integer)object : (object3 != null ? (Integer)object3 : y.c());
        n8 = (int)((float)n8 * f9);
        object2 = new FrameLayout.LayoutParams(-1, n8, 80);
        view.setLayoutParams((ViewGroup.LayoutParams)object2);
        return Unit.a;
    }

    private static final void H0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        function0.invoke();
        baseSwipeDismissDialog.P0();
    }

    private static final void I0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        function0.invoke();
        baseSwipeDismissDialog.P0();
    }

    private static final void J0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        baseSwipeDismissDialog.P0();
    }

    private final boolean K0() {
        View view = this.Z0();
        boolean bl = view instanceof RecyclerView;
        boolean bl2 = true;
        if (bl) {
            return ((RecyclerView)view).canScrollVertically(-1) ^ bl2;
        }
        return bl2;
    }

    private final void L0() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j = null;
    }

    private final float M0() {
        float f9;
        VelocityTracker velocityTracker = this.e;
        if (velocityTracker != null) {
            int n8 = 1000;
            velocityTracker.computeCurrentVelocity(n8);
        }
        if ((velocityTracker = this.e) != null) {
            f9 = velocityTracker.getYVelocity();
        } else {
            f9 = 0.0f;
            velocityTracker = null;
        }
        return f9;
    }

    private final void O0(Window object) {
        Object object2;
        int n8 = -1;
        ((Window)object).setLayout(n8, n8);
        object = ((Window)object).getDecorView();
        Intrinsics.g(object, "getDecorView(...)");
        ((View)object).setPadding(0, 0, 0, 0);
        int n9 = object instanceof ViewGroup;
        if (n9 != 0) {
            object2 = object;
            object2 = (ViewGroup)object;
            ((ViewGroup)object2).setClipToPadding(false);
            n9 = 0x1020002;
            object = ((View)object).findViewById(n9);
            if (object != null) {
                ((View)object).setPadding(0, 0, 0, 0);
            }
            if (object != null && (object = ((View)object).getLayoutParams()) != null) {
                ((ViewGroup.LayoutParams)object).height = n8;
            }
        }
        if ((object = this.getView()) == null) {
            return;
        }
        object2 = ((View)object).getLayoutParams();
        if (object2 != null) {
            ((ViewGroup.LayoutParams)object2).height = n8;
        } else {
            n9 = 0;
            object2 = null;
        }
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        ((View)object).setPadding(0, 0, 0, 0);
    }

    private final void P0() {
        int n8 = this.n;
        if (n8 == 0 && (n8 = this.f1()) != 0) {
            View view;
            n8 = this.V0();
            if (n8 != 0) {
                View view2 = this.getView();
                if (view2 != null) {
                    view = view2.findViewById(n8);
                } else {
                    n8 = 0;
                    view = null;
                }
            } else {
                view = this.getView();
            }
            if (view == null) {
                return;
            }
            boolean bl = true;
            view.setClickable(bl);
            t t8 = new t(this);
            view.setOnTouchListener(t8);
            this.n = bl;
        }
    }

    private static final boolean Q0(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        int n8;
        int n9 = motionEvent.getActionMasked();
        if (n9 != (n8 = 1)) {
            return false;
        }
        Intrinsics.e(motionEvent);
        Intrinsics.e(view);
        boolean bl = baseSwipeDismissDialog.g1(motionEvent, view);
        if (bl) {
            baseSwipeDismissDialog.dismissAllowingStateLoss();
            return n8 != 0;
        }
        return false;
    }

    private final int b1() {
        return ((Number)this.l.getValue()).intValue();
    }

    private final void c1(float f9) {
        BaseSwipeDismissDialog$a baseSwipeDismissDialog$a;
        float f10;
        float f11;
        int n8;
        float f12;
        float f13 = this.h;
        BaseSwipeDismissDialog$a baseSwipeDismissDialog$a2 = this.X0();
        float f14 = baseSwipeDismissDialog$a2.c();
        float f15 = f13 - f14;
        float f16 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
        if (f16 <= 0 && ((f16 = (f12 = (f13 = this.h) - (f14 = (float)(n8 = this.b1()))) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1)) <= 0 || (f11 = (f10 = f9 - (f13 = (baseSwipeDismissDialog$a = this.X0()).d())) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) <= 0)) {
            this.D0();
        } else {
            this.B0();
        }
    }

    private final void d1(float f9) {
        float f10 = this.g;
        f9 -= f10;
        boolean bl = false;
        f10 = 0.0f;
        Object object = null;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 < 0) {
            return;
        }
        View view = this.c;
        if (view == null) {
            return;
        }
        this.h = f9;
        view.setTranslationY(f9);
        f9 = this.h;
        float f13 = view.getHeight();
        float f14 = 0.5f;
        f9 /= (f13 *= f14);
        f12 = 1065353216;
        f13 = 1.0f;
        f9 = RangesKt.l(f9, 0.0f, f13);
        object = this.X0();
        bl = ((BaseSwipeDismissDialog$a)object).a();
        if (bl && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            f13 = (f13 - f9) * f14;
            ((Window)object).setDimAmount(f13);
        }
        f10 = this.h;
        this.j1(f10, f9);
    }

    private final boolean e1(MotionEvent motionEvent, boolean n8, boolean n9, boolean n10) {
        float f9;
        int n11;
        ValueAnimator valueAnimator = this.j;
        int n12 = 1;
        if (valueAnimator != null && (n11 = valueAnimator.isRunning()) == n12) {
            return false;
        }
        n11 = motionEvent.getActionMasked();
        if (n11) {
            boolean bl;
            VelocityTracker velocityTracker;
            if (n11 != n12) {
                n9 = 2;
                float f10 = 2.8E-45f;
                if (n11 != n9) {
                    n8 = 3;
                    float f11 = 4.2E-45f;
                    if (n11 != n8) {
                        VelocityTracker velocityTracker2;
                        n8 = 6;
                        f11 = 8.4E-45f;
                        if (n11 != n8) {
                            return false;
                        }
                        n8 = motionEvent.getActionIndex();
                        n9 = motionEvent.getPointerId(n8);
                        if (n9 == (n10 = this.i)) {
                            if (n8) {
                                n12 = 0;
                            }
                            n8 = motionEvent.getPointerCount();
                            if (n12 < n8) {
                                n8 = motionEvent.getPointerId(n12);
                                this.i = n8;
                                f11 = motionEvent.getY(n12);
                                f10 = motionEvent.getRawY();
                                float f12 = motionEvent.getY();
                                this.g = f11 += (f10 -= f12);
                            }
                        }
                        if ((velocityTracker2 = this.e) != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        return this.f;
                    }
                } else {
                    VelocityTracker velocityTracker3 = this.e;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    f10 = motionEvent.getRawY();
                    float f13 = this.g;
                    f10 -= f13;
                    n11 = this.f;
                    if (!n11) {
                        Object object;
                        n11 = this.b1();
                        f13 = n11;
                        float f14 = f10 - f13;
                        n9 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                        if (n9 <= 0) {
                            return false;
                        }
                        if (n10 && !(n9 = this.K0())) {
                            return false;
                        }
                        this.f = n12;
                        this.L0();
                        if (n8 && (object = this.c) != null && (object = ((View)object).getParent()) != null) {
                            object.requestDisallowInterceptTouchEvent(n12 != 0);
                        }
                    }
                    if (n8 = (int)(this.f ? 1 : 0)) {
                        float f15 = motionEvent.getRawY();
                        this.d1(f15);
                        return n12 != 0;
                    }
                    return false;
                }
            }
            if ((velocityTracker = this.e) != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (!(bl = this.f)) {
                this.k1();
                return false;
            }
            this.f = false;
            float f16 = this.M0();
            this.c1(f16);
            this.k1();
            return n12 != 0;
        }
        n8 = motionEvent.getPointerId(0);
        this.i = n8;
        this.g = f9 = motionEvent.getRawY();
        this.f = false;
        VelocityTracker velocityTracker = this.e;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.e = velocityTracker = VelocityTracker.obtain();
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return n9 != 0;
    }

    private final boolean g1(MotionEvent motionEvent, View view) {
        int n8 = this.R0();
        view = n8 != 0 ? view.findViewById(n8) : this.c;
        n8 = 1;
        if (view == null) {
            return n8 != 0;
        }
        int n9 = view.getTop();
        float f9 = n9;
        float f10 = view.getTranslationY();
        float f11 = motionEvent.getY();
        float f12 = f11 - (f9 += f10);
        float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
        if (f13 >= 0) {
            n8 = 0;
        }
        return n8 != 0;
    }

    private final void k1() {
        VelocityTracker velocityTracker = this.e;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.e = null;
    }

    private final View l1(View view) {
        Object t8;
        int n8 = this.a1();
        if (n8 != 0 && (t8 = view.findViewById(n8)) != null) {
            return t8;
        }
        n8 = this.S0();
        if (n8 != 0 && (t8 = view.findViewById(n8)) != null) {
            return t8;
        }
        return view;
    }

    private final void m1(View view) {
        s s8 = new s(this);
        view.setOnTouchListener(s8);
    }

    public static /* synthetic */ boolean n0(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        return BaseSwipeDismissDialog.Q0(baseSwipeDismissDialog, view, motionEvent);
    }

    private static final boolean n1(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        Intrinsics.e(motionEvent);
        boolean bl = true;
        return baseSwipeDismissDialog.e1(motionEvent, bl, bl, false);
    }

    public static /* synthetic */ void o0(View view, float f9, ValueAnimator valueAnimator) {
        BaseSwipeDismissDialog.E0(view, f9, valueAnimator);
    }

    private final void o1(View view) {
        boolean bl = view instanceof RecyclerView;
        if (!bl) {
            return;
        }
        view = (RecyclerView)view;
        BaseSwipeDismissDialog$e baseSwipeDismissDialog$e = new BaseSwipeDismissDialog$e(this);
        ((RecyclerView)view).addOnItemTouchListener(baseSwipeDismissDialog$e);
    }

    public static /* synthetic */ void p0(View view, float f9, float f10, ValueAnimator valueAnimator) {
        BaseSwipeDismissDialog.C0(view, f9, f10, valueAnimator);
    }

    private final void p1() {
        GestureDetector gestureDetector;
        Object object = this.requireContext();
        BaseSwipeDismissDialog$b baseSwipeDismissDialog$b = new BaseSwipeDismissDialog$b(this);
        this.d = gestureDetector = new GestureDetector((Context)object, baseSwipeDismissDialog$b);
        int n8 = this.Y0();
        if (n8 != 0 && (object = this.getView()) != null && (object = ((View)object).findViewById(n8)) != null) {
            this.m1((View)object);
        }
        if ((object = this.Z0()) != null) {
            this.o1((View)object);
        }
        if ((object = this.i1()) != null && n8 == 0) {
            this.m1((View)object);
        }
    }

    public static /* synthetic */ WindowInsetsCompat q0(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, WindowInsetsCompat windowInsetsCompat) {
        return BaseSwipeDismissDialog.r1(baseSwipeDismissDialog, view, windowInsetsCompat);
    }

    private final void q1() {
        View view = this.getView();
        if (view == null) {
            return;
        }
        r r8 = new r(this);
        ViewCompat.setOnApplyWindowInsetsListener(view, r8);
    }

    public static /* synthetic */ Unit r0(BaseSwipeDismissDialog baseSwipeDismissDialog, FrameLayout frameLayout, float f9, View view) {
        return BaseSwipeDismissDialog.G0(baseSwipeDismissDialog, frameLayout, f9, view);
    }

    private static final WindowInsetsCompat r1(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "v");
        Intrinsics.h(windowInsetsCompat, "insets");
        int n8 = view.getPaddingLeft();
        int n9 = view.getPaddingTop();
        int n10 = view.getPaddingRight();
        view.setPadding(n8, n9, n10, 0);
        baseSwipeDismissDialog.h1(windowInsetsCompat);
        return windowInsetsCompat;
    }

    public static /* synthetic */ void s0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        BaseSwipeDismissDialog.I0(function0, baseSwipeDismissDialog);
    }

    private static final int s1(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        return ViewConfiguration.get(baseSwipeDismissDialog.requireContext()).getScaledTouchSlop();
    }

    public static /* synthetic */ void t0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        BaseSwipeDismissDialog.H0(function0, baseSwipeDismissDialog);
    }

    public static /* synthetic */ int u0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        return BaseSwipeDismissDialog.s1(baseSwipeDismissDialog);
    }

    public static /* synthetic */ void v0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        BaseSwipeDismissDialog.J0(baseSwipeDismissDialog);
    }

    public static /* synthetic */ boolean w0(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        return BaseSwipeDismissDialog.n1(baseSwipeDismissDialog, view, motionEvent);
    }

    public static final /* synthetic */ void x0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        baseSwipeDismissDialog.B0();
    }

    public static final /* synthetic */ Function0 y0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        return baseSwipeDismissDialog.k;
    }

    public static final /* synthetic */ boolean z0(BaseSwipeDismissDialog baseSwipeDismissDialog, MotionEvent motionEvent, boolean bl, boolean bl2, boolean bl3) {
        return baseSwipeDismissDialog.e1(motionEvent, bl, bl2, bl3);
    }

    protected final void F0() {
        Object object;
        int n8 = this.R0();
        if (n8 == 0) {
            View view = this.getView();
            if (view != null) {
                n n9 = new n(this);
                view.post(n9);
            }
            return;
        }
        Object object2 = this.getView();
        if (object2 != null && (object = ((View)object2).findViewById(n8)) != null) {
            object2 = ((View)object).getParent();
            boolean bl = object2 instanceof FrameLayout;
            View view = null;
            object2 = bl ? (FrameLayout)object2 : null;
            if (object2 == null) {
                return;
            }
            bl = false;
            ((View)object2).setBackgroundColor(0);
            float f9 = this.W0();
            o o8 = new o(this, (FrameLayout)object2, f9, (View)object);
            object = this.getDialog();
            if (object != null && (object = ((Dialog)object).getWindow()) != null) {
                view = ((Window)object).getDecorView();
            }
            if (view != null && (n8 = view.getHeight()) > 0) {
                o8.invoke();
                this.P0();
            } else if (view != null) {
                object = new p(o8, this);
                view.post((Runnable)object);
            } else {
                object = new q(o8, this);
                ((View)object2).post((Runnable)object);
            }
        }
    }

    protected void N0(Window window) {
        Intrinsics.h(window, "window");
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(-1 << -1);
        window.clearFlags(0xC000000);
        window.setStatusBarColor(0);
        int n8 = this.U0();
        window.setNavigationBarColor(n8);
        n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            com.gyf.immersionbar.h.a(window, false);
            com.cloud.tmc.miniapp.dialog.l.a(window, false);
        }
    }

    protected int R0() {
        return 0;
    }

    protected int S0() {
        return 0;
    }

    protected int T0() {
        return this.S0();
    }

    protected int U0() {
        return Color.parseColor("#000000");
    }

    protected int V0() {
        return 0;
    }

    protected float W0() {
        return 0.75f;
    }

    protected BaseSwipeDismissDialog$a X0() {
        return this.m;
    }

    protected int Y0() {
        return 0;
    }

    protected View Z0() {
        return null;
    }

    protected int a1() {
        int n8 = this.R0();
        if (n8 != 0) {
            return n8;
        }
        return this.S0();
    }

    public void dismissAllowingStateLoss() {
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            ((Window)object).setWindowAnimations(0);
        }
        super.dismissAllowingStateLoss();
    }

    protected boolean f1() {
        return true;
    }

    protected void h1(WindowInsetsCompat object) {
        Object object2;
        Object object3 = "insets";
        Intrinsics.h(object, (String)object3);
        int n8 = this.T0();
        if (n8 != 0) {
            object2 = this.getView();
            if (object2 != null) {
                object3 = ((View)object2).findViewById(n8);
            } else {
                n8 = 0;
                object3 = null;
            }
        } else {
            object3 = this.c;
        }
        if (object3 == null) {
            return;
        }
        int n9 = WindowInsetsCompat$Type.ime();
        object2 = ((WindowInsetsCompat)object).getInsets(n9);
        n9 = ((c)object2).d;
        int n10 = WindowInsetsCompat$Type.navigationBars();
        object = ((WindowInsetsCompat)object).getInsets(n10);
        int n11 = ((c)object).d;
        if (n9 <= 0) {
            n9 = n11;
        }
        n11 = ((View)object3).getPaddingLeft();
        n10 = ((View)object3).getPaddingTop();
        int n12 = ((View)object3).getPaddingRight();
        ((View)object3).setPadding(n11, n10, n12, n9);
    }

    protected View i1() {
        return null;
    }

    protected void j1(float f9, float f10) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.SwipeDismissDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        boolean bl = this.f1();
        ((Dialog)object).setCanceledOnTouchOutside(bl);
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
            int n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(0x800033);
            n8 = -1;
            window.setLayout(n8, n8);
            window.setSoftInputMode(48);
            n8 = 0;
            window.setBackgroundDrawable(null);
            this.N0(window);
        }
        return object;
    }

    public void onDestroyView() {
        View view = null;
        this.n = false;
        int n8 = this.V0();
        if (n8 != 0) {
            View view2 = this.getView();
            if (view2 != null) {
                view = view2.findViewById(n8);
            } else {
                n8 = 0;
                view = null;
            }
        } else {
            view = this.getView();
        }
        if (view != null) {
            view.setOnTouchListener(null);
        }
        this.L0();
        this.k1();
        this.d = null;
        this.c = null;
        super.onDestroyView();
    }

    public void onStart() {
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            this.N0((Window)object);
            this.O0((Window)object);
        }
        this.F0();
        object = this.getView();
        if (object != null) {
            ViewCompat.requestApplyInsets((View)object);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.c = view = this.l1(view);
        this.p1();
        this.q1();
    }
}

