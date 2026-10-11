/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior$a;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior$b;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior$c;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior$d;
import com.transsion.usercenter.profile.a;
import lg.a$a;

public class FixAppBarLayoutBehavior
extends AppBarLayout$Behavior {
    private View A;
    private FixAppBarLayoutBehavior$d B;
    private int C;
    private int D;
    private boolean E;
    private VelocityTracker F;
    private int G;
    private RecyclerView H;
    private boolean q;
    private boolean r = false;
    private float s;
    private float t;
    private int u;
    private int v;
    private int w;
    private int[] x = null;
    private View y;
    private ViewPager2 z;

    public FixAppBarLayoutBehavior() {
        int n8;
        this.C = n8 = -1;
        this.D = n8;
        this.E = false;
        this.R0();
    }

    public FixAppBarLayoutBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int n8;
        this.C = n8 = -1;
        this.D = n8;
        this.E = false;
        this.R0();
    }

    static /* bridge */ /* synthetic */ ViewPager2 A0(FixAppBarLayoutBehavior fixAppBarLayoutBehavior) {
        return fixAppBarLayoutBehavior.z;
    }

    static /* bridge */ /* synthetic */ void B0(FixAppBarLayoutBehavior fixAppBarLayoutBehavior, boolean bl) {
        fixAppBarLayoutBehavior.r = bl;
    }

    static /* bridge */ /* synthetic */ void C0(FixAppBarLayoutBehavior fixAppBarLayoutBehavior, View view) {
        fixAppBarLayoutBehavior.F0(view);
    }

    private void D0() {
        ViewPager2 viewPager2 = this.z;
        if (viewPager2 != null) {
            FixAppBarLayoutBehavior$b fixAppBarLayoutBehavior$b = new FixAppBarLayoutBehavior$b(this);
            viewPager2.registerOnPageChangeCallback(fixAppBarLayoutBehavior$b);
        }
    }

    private boolean E0() {
        int n8;
        Object object = this.H;
        boolean bl = true;
        if (object == null) {
            return bl;
        }
        if ((object = ((RecyclerView)object).getLayoutManager()) != null && ((object = ((RecyclerView$m)object).findViewByPosition(0)) == null || (n8 = ((View)object).getTop()) < 0)) {
            bl = false;
        }
        return bl;
    }

    private void F0(View view) {
        int n8;
        int n9 = view instanceof ViewGroup;
        if (n9 == 0) {
            return;
        }
        view = (ViewGroup)view;
        for (n9 = 0; n9 < (n8 = ((ViewGroup)view).getChildCount()); ++n9) {
            View view2 = ((ViewGroup)view).getChildAt(n9);
            boolean bl = view2 instanceof RecyclerView;
            if (!bl) continue;
            view2 = (RecyclerView)view2;
            this.H = view2;
        }
    }

    private boolean H0() {
        boolean bl;
        View view = this.y;
        if (view != null) {
            bl = true;
        } else {
            bl = false;
            view = null;
        }
        return bl;
    }

    private /* synthetic */ void I0(AppBarLayout object, ValueAnimator object2) {
        Float f9 = (Float)((ValueAnimator)object2).getAnimatedValue();
        float f10 = f9.floatValue();
        this.y.setScaleX(f10);
        View view = this.y;
        view.setScaleY(f10);
        float f11 = ((ValueAnimator)object2).getAnimatedFraction();
        float f12 = 1.0f;
        f11 = f12 - f11;
        int n8 = this.u;
        float f13 = n8;
        int n9 = (int)(f11 *= f13);
        this.O0((ViewGroup)object, n9);
        object = this.B;
        if (object != null) {
            float f14 = Math.min((f10 - f12) / 0.3f, f12);
            object2 = this.B;
            boolean bl = true;
            f10 = Float.MIN_VALUE;
            object2.a(f14, bl);
        }
    }

    private boolean M0(AppBarLayout object, MotionEvent motionEvent) {
        block17: {
            int n8;
            float f9;
            block13: {
                float f10;
                int n9;
                block16: {
                    float f11;
                    int n10;
                    int n11;
                    int n12;
                    block14: {
                        int n13;
                        Object object2;
                        block15: {
                            n12 = motionEvent.getActionMasked();
                            n11 = this.D;
                            if (n11 < 0) {
                                object2 = ViewConfiguration.get(((View)object).getContext());
                                this.D = n11 = ((ViewConfiguration)object2).getScaledTouchSlop();
                            }
                            n11 = 0x3F000000;
                            f9 = 0.5f;
                            if (n12 == 0) break block13;
                            n10 = 1;
                            if (n12 == n10) break block14;
                            n13 = 2;
                            if (n12 == n13) break block15;
                            n9 = 3;
                            f10 = 4.2E-45f;
                            if (n12 == n9) break block16;
                            break block17;
                        }
                        n12 = this.C;
                        if ((n12 = motionEvent.findPointerIndex(n12)) < 0) {
                            object = lg.a.a;
                            CharSequence charSequence = new StringBuilder();
                            charSequence.append("Error processing scroll; pointer index for id ");
                            n11 = this.C;
                            charSequence.append(n11);
                            charSequence.append(" not found. Did any MotionEvents get skipped?");
                            charSequence = charSequence.toString();
                            object2 = "FixAppBarLayoutBehavior";
                            ((a$a)object).i((String)object2, (String)charSequence, false);
                        } else {
                            int n14;
                            float f12 = motionEvent.getY(n12) + f9;
                            n12 = (int)f12;
                            n11 = this.G - n12;
                            n13 = this.E ? 1 : 0;
                            if (n13 == 0 && (n13 = Math.abs(n11)) > (n14 = this.D)) {
                                this.E = n10;
                                n11 = n11 > 0 ? (n11 -= n14) : (n11 += n14);
                            }
                            if ((n10 = (int)(this.E ? 1 : 0)) != 0) {
                                this.G = n12;
                                if ((n12 = (int)(this.G0(n12) ? 1 : 0)) != 0) {
                                    return this.Q0((AppBarLayout)object, (View)object, n11);
                                }
                                n12 = this.E0() ? 1 : 0;
                                if (n12 != 0) {
                                    return this.Q0((AppBarLayout)object, (View)object, n11);
                                }
                            }
                        }
                        break block17;
                    }
                    VelocityTracker velocityTracker = this.F;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                        velocityTracker = this.F;
                        f9 = 1.401E-42f;
                        velocityTracker.computeCurrentVelocity(1000);
                        velocityTracker = this.F;
                        n11 = this.C;
                        f11 = velocityTracker.getYVelocity(n11);
                    } else {
                        n12 = 0;
                        f11 = 0.0f;
                        velocityTracker = null;
                    }
                    n11 = 1120403456;
                    f9 = 100.0f;
                    n12 = f11 == f9 ? 0 : (f11 < f9 ? -1 : 1);
                    if (n12 > 0) {
                        n10 = 0;
                    }
                    this.q = n10;
                    this.P0((AppBarLayout)object);
                }
                this.E = false;
                n9 = -1;
                f10 = 0.0f / 0.0f;
                this.C = n9;
                object = this.F;
                if (object != null) {
                    ((VelocityTracker)object).recycle();
                    n9 = 0;
                    f10 = 0.0f;
                    object = null;
                    this.F = null;
                }
                break block17;
            }
            this.C = n8 = motionEvent.getPointerId(0);
            float f13 = motionEvent.getY() + f9;
            this.G = n8 = (int)f13;
            object = this.F;
            if (object == null) {
                this.F = object = VelocityTracker.obtain();
            }
        }
        object = this.F;
        if (object != null) {
            ((VelocityTracker)object).addMovement(motionEvent);
        }
        return false;
    }

    private void O0(ViewGroup viewGroup, int n8) {
        int n9;
        Object object;
        Object object2;
        int n10;
        int n11 = viewGroup.getChildCount();
        Object object3 = this.x;
        int n12 = 0;
        if (object3 == null || (n10 = ((int[])object3).length) != n11) {
            object3 = new int[n11];
            this.x = object3;
            object3 = null;
            for (n10 = 0; n10 < n11; ++n10) {
                object2 = viewGroup.getChildAt(n10);
                if (object2 != null) {
                    int[] nArray = this.x;
                    nArray[n10] = object = ((View)object2).getTop();
                    continue;
                }
                object2 = this.x;
                n9 = -1;
                object2[n10] = n9;
            }
        }
        while (n12 < n11) {
            object3 = viewGroup.getChildAt(n12);
            object = ((View)object3).getId();
            if (object != (n9 = R$id.toolbar)) {
                object = ((View)object3).getId();
                if (object == (n9 = R$id.collapsing)) {
                    object3 = (ViewGroup)object3;
                    this.O0((ViewGroup)object3, n8);
                } else {
                    object2 = this.x;
                    object = object2[n12];
                    if (object >= 0) {
                        ((View)object3).getMeasuredHeight();
                        float f9 = n8;
                        ((View)object3).setTranslationY(f9);
                    }
                }
            }
            ++n12;
        }
        viewGroup = this.z;
        if (viewGroup != null) {
            float f10 = n8;
            viewGroup.setTranslationY(f10);
        }
    }

    private void P0(AppBarLayout object) {
        ValueAnimator valueAnimator = null;
        boolean bl = true;
        int n8 = this.H0();
        if (n8 != 0 && (n8 = this.r) == 0) {
            float f9 = this.t;
            int n9 = 0;
            float[] fArray = null;
            float f10 = f9 - 0.0f;
            n8 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
            if (n8 > 0) {
                this.r = bl;
                this.t = 0.0f;
                n8 = this.q ? 1 : 0;
                float f11 = 1.0f;
                if (n8 != 0) {
                    f9 = this.s;
                    n9 = 2;
                    fArray = new float[n9];
                    fArray[0] = f9;
                    fArray[bl] = f11;
                    valueAnimator = ValueAnimator.ofFloat(fArray);
                    long l8 = 300L;
                    valueAnimator = valueAnimator.setDuration(l8);
                    a a9 = new a(this, (AppBarLayout)object);
                    valueAnimator.addUpdateListener(a9);
                    object = new FixAppBarLayoutBehavior$c(this);
                    valueAnimator.addListener((Animator.AnimatorListener)object);
                    valueAnimator.start();
                } else {
                    this.y.setScaleX(f11);
                    View view = this.y;
                    view.setScaleY(f11);
                    this.O0((ViewGroup)object, 0);
                    this.r = false;
                    object = this.B;
                    if (object != null) {
                        object.a(0.0f, bl);
                    }
                }
            }
        }
    }

    private boolean Q0(AppBarLayout object, View object2, int n8) {
        int n9;
        int n10 = this.r;
        if (n10 == 0 && (n10 = this.H0()) != 0 && (n8 < 0 && (n10 = ((View)object).getBottom()) >= (n9 = this.v) || n8 > 0 && (n10 = ((View)object).getBottom()) > (n9 = this.v))) {
            float f9 = this.t;
            float f10 = -n8;
            this.t = f9 += f10;
            f10 = 500.0f;
            this.t = f9 = Math.min(f9, f10);
            f9 /= f10;
            n8 = 1065353216;
            f10 = 1.0f;
            f9 += f10;
            this.s = f9 = Math.max(f10, f9);
            float f11 = this.w / 2;
            float f12 = f9 - f10;
            this.u = n9 = (int)(f11 * f12);
            View view = this.y;
            view.setScaleX(f9);
            View view2 = this.y;
            f11 = this.s;
            view2.setScaleY(f11);
            n10 = this.u;
            this.O0((ViewGroup)object, n10);
            ((View)object2).setScrollY(0);
            object = this.B;
            if (object != null) {
                float f13 = this.s - f10;
                float f14 = 0.3f;
                f13 = Math.min(f13 / f14, f10);
                object2 = this.B;
                object2.a(f13, false);
            }
            return true;
        }
        return false;
    }

    private void R0() {
        FixAppBarLayoutBehavior$a fixAppBarLayoutBehavior$a = new FixAppBarLayoutBehavior$a(this);
        this.u0(fixAppBarLayoutBehavior$a);
    }

    private void T0(int n8, AppBarLayout appBarLayout, View view, int n9) {
        int n10 = 1;
        if (n9 == n10) {
            n9 = this.E();
            if (n8 < 0 && n9 == 0 || n8 > 0 && n9 == (n8 = -appBarLayout.getTotalScrollRange())) {
                ViewCompat.stopNestedScroll(view, n10);
            }
        }
    }

    public static /* synthetic */ void z0(FixAppBarLayoutBehavior fixAppBarLayoutBehavior, AppBarLayout appBarLayout, ValueAnimator valueAnimator) {
        fixAppBarLayoutBehavior.I0(appBarLayout, valueAnimator);
    }

    public boolean G0(int n8) {
        View view = this.A;
        boolean bl = true;
        if (view == null) {
            return bl;
        }
        int n9 = view.getTop();
        if (n8 >= n9) {
            bl = false;
        }
        return bl;
    }

    public boolean J0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
        Object object;
        block10: {
            float f9;
            int n8;
            int n9;
            block7: {
                block8: {
                    float f10;
                    int n10;
                    int n11;
                    block9: {
                        object = lg.a.a;
                        Object object2 = new StringBuilder();
                        ((StringBuilder)object2).append("---onInterceptTouchEvent isOnInterceptTouchEvent: ");
                        n9 = super.k(coordinatorLayout, appBarLayout, motionEvent);
                        ((StringBuilder)object2).append(n9 != 0);
                        object2 = ((StringBuilder)object2).toString();
                        String string2 = "FixAppBarLayoutBehavior";
                        ((a$a)object).c(string2, (String)object2, false);
                        n8 = this.H0();
                        if (n8 == 0) {
                            return super.k(coordinatorLayout, appBarLayout, motionEvent);
                        }
                        n8 = motionEvent.getActionMasked();
                        n11 = this.D;
                        if (n11 < 0) {
                            object2 = ViewConfiguration.get(appBarLayout.getContext());
                            this.D = n11 = ((ViewConfiguration)object2).getScaledTouchSlop();
                        }
                        n11 = 0x3F000000;
                        f9 = 0.5f;
                        if (n8 == 0) break block7;
                        n9 = -1;
                        float f11 = 0.0f / 0.0f;
                        n10 = 1;
                        if (n8 == n10) break block8;
                        int n12 = 2;
                        if (n8 == n12) break block9;
                        n11 = 3;
                        f9 = 4.2E-45f;
                        if (n8 == n11) break block8;
                        break block10;
                    }
                    n8 = this.C;
                    if (n8 != n9 && (n8 = motionEvent.findPointerIndex(n8)) >= 0 && (n11 = Math.abs(this.G - (n8 = (int)(f10 = motionEvent.getY(n8) + f9)))) > (n9 = this.D)) {
                        this.E = n10;
                        this.G = n8;
                        return n10 != 0;
                    }
                    break block10;
                }
                this.E = false;
                this.C = n9;
                object = this.F;
                if (object != null) {
                    ((VelocityTracker)object).recycle();
                    n8 = 0;
                    float f12 = 0.0f;
                    object = null;
                    this.F = null;
                }
                break block10;
            }
            this.E = false;
            float f13 = motionEvent.getX();
            n8 = (int)f13;
            float f14 = motionEvent.getY();
            n9 = (int)f14;
            if ((n8 = (int)(coordinatorLayout.isPointInChildBounds(appBarLayout, n8, n9) ? 1 : 0)) != 0) {
                this.C = n8 = motionEvent.getPointerId(0);
                f13 = motionEvent.getY() + f9;
                this.G = n8 = (int)f13;
                object = this.F;
                if (object == null) {
                    this.F = object = VelocityTracker.obtain();
                }
            }
        }
        object = this.F;
        if (object != null) {
            ((VelocityTracker)object).addMovement(motionEvent);
        }
        return super.k(coordinatorLayout, appBarLayout, motionEvent);
    }

    public boolean K0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f9, float f10) {
        float f11 = 100.0f;
        float f12 = f10 - f11;
        float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f13 > 0) {
            f13 = 0.0f;
            f11 = 0.0f;
            this.q = false;
        }
        return super.o(coordinatorLayout, appBarLayout, view, f9, f10);
    }

    public void L0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int n8, int n9, int n10, int n11, int n12) {
        super.s(coordinatorLayout, appBarLayout, view, n8, n9, n10, n11, n12);
        this.T0(n11, appBarLayout, view, n12);
    }

    public boolean N0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        int n8 = appBarLayout.getScrollY();
        charSequence.append(n8);
        charSequence.append("   onTouchEvent ");
        String string2 = motionEvent.toString();
        charSequence.append(string2);
        charSequence = charSequence.toString();
        n8 = 0;
        string2 = null;
        String string3 = "FixAppBarLayoutBehavior";
        a$a.c(string3, (String)charSequence, false);
        boolean bl = this.H0();
        if (bl && (bl = this.M0(appBarLayout, motionEvent))) {
            return true;
        }
        return super.D(coordinatorLayout, appBarLayout, motionEvent);
    }

    public void S0(FixAppBarLayoutBehavior$d fixAppBarLayoutBehavior$d) {
        this.B = fixAppBarLayoutBehavior$d;
    }

    public boolean k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int n8) {
        int n9;
        n8 = super.k0(coordinatorLayout, appBarLayout, n8) ? 1 : 0;
        Object object = this.y;
        if (object == null) {
            object = coordinatorLayout.findViewWithTag("largeScale");
            this.y = object;
            if (object != null) {
                int n10;
                appBarLayout.setClipChildren(false);
                object = this.y;
                this.w = n10 = ((View)object).getHeight();
            }
        }
        if ((object = this.z) == null) {
            object = (ViewPager2)coordinatorLayout.findViewWithTag("viewPager");
            this.z = object;
            this.D0();
        }
        if ((object = this.A) == null) {
            object = "emptyView";
            coordinatorLayout = coordinatorLayout.findViewWithTag(object);
            this.A = coordinatorLayout;
        }
        this.v = n9 = appBarLayout.getHeight();
        this.x = null;
        return n8 != 0;
    }

    public void m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int n8, int n9, int[] nArray, int n10) {
        boolean bl = this.E0();
        if (bl && (bl = this.Q0(appBarLayout, view, n9))) {
            return;
        }
        super.m0(coordinatorLayout, appBarLayout, view, n8, n9, nArray, n10);
        this.T0(n9, appBarLayout, view, n10);
    }

    public boolean q0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int n8, int n9) {
        this.q = true;
        return super.q0(coordinatorLayout, appBarLayout, view, view2, n8, n9);
    }

    public void r0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int n8) {
        boolean bl = this.H0();
        if (bl) {
            this.P0(appBarLayout);
        }
        super.r0(coordinatorLayout, appBarLayout, view, n8);
    }
}

