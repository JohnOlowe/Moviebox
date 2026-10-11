/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.j;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$a;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$b;
import com.transsion.wrapperad.view.secondfloor.b;
import com.transsion.wrapperad.view.secondfloor.c;
import com.transsion.wrapperad.view.secondfloor.d;
import com.transsion.wrapperad.view.secondfloor.e;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.OpenEndRange;
import kotlin.ranges.RangesKt;

public final class CustomSwipeRefreshLayout
extends SwipeRefreshLayout {
    public static final CustomSwipeRefreshLayout$a Companion;
    public static final float DAMPING = 0.6f;
    public static final float DAMPING_OVER = 0.2f;
    public static final String DOWN = "DOWN";
    public static final String HOVER_FULL = "HOVER_FULL";
    public static final String HOVER_HALF = "HOVER_HALF";
    public static final String IDLE = "IDLE";
    public static final String IDLE_TRIGGER = "IDLE_TRIGGER";
    public static final String KEY_AB_CONFIG = "second_floor_exp_config";
    public static final String MOVE = "MOVE";
    public static final String REFRESH = "REFRESH";
    public static final String REFRESH_TRIGGER = "REFRESH_TRIGGER";
    public static final String SECOND_FLOOR = "SECOND_FLOOR";
    public static final String SECOND_FLOOR_TRIGGER = "SECOND_FLOOR_TRIGGER";
    public static final String TAG = "SecondFloor";
    public static final float THRESHOLD_PULL = 3.0f;
    public static final float THRESHOLD_REFRESH = 0.09f;
    public static final float THRESHOLD_SECOND_FLOOR = 0.21000001f;
    public static final String UP = "UP";
    private static final Lazy h0;
    private float R;
    private float S;
    private float T;
    private float U;
    private boolean V;
    private boolean W;
    private String a0;
    private boolean b0;
    private CustomSwipeRefreshLayout$b c0;
    private final Lazy d0;
    private final Lazy e0;
    private final Lazy f0;
    private String g0;

    static {
        Object object = new CustomSwipeRefreshLayout$a(null);
        Companion = object;
        object = new b();
        h0 = LazyKt.b((Function0)object);
    }

    public CustomSwipeRefreshLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public CustomSwipeRefreshLayout(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        this.a0 = IDLE_TRIGGER;
        object = new c(this);
        this.d0 = object = LazyKt.b((Function0)object);
        object = new d(this);
        this.e0 = object = LazyKt.b((Function0)object);
        object = new e(this);
        this.f0 = object = LazyKt.b((Function0)object);
        this.g0 = IDLE;
    }

    public /* synthetic */ CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    private final float A(MotionEvent motionEvent) {
        int n8 = motionEvent.getActionIndex();
        int n9 = motionEvent.getPointerCount();
        for (int i8 = 0; i8 < n9; ++i8) {
            if (i8 == n8) continue;
            return this.z(i8, motionEvent);
        }
        return this.z(0, motionEvent);
    }

    private final void B(MotionEvent object) {
        Object object2;
        float f9 = this.y((MotionEvent)object);
        float f10 = this.T;
        f10 = f9 - f10;
        float f11 = this.U;
        float f12 = f11 + f10;
        int n8 = 0;
        float f13 = 0.0f;
        OpenEndRange openEndRange = null;
        float f14 = f12 - 0.0f;
        float f15 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
        this.U = f15 >= 0 ? (f11 += f10) : 0.0f;
        this.T = f9;
        object = this.x();
        Number number = (Number)((Pair)object).component1();
        f10 = number.floatValue();
        object = (Number)((Pair)object).component2();
        f9 = ((Number)object).floatValue();
        Object object3 = this.c0;
        if (object3 != null) {
            object2 = MOVE;
            object3.a((String)object2, f10, f9);
        }
        int n9 = this.getScreenHeight();
        f11 = n9;
        f11 = f10 / f11;
        object2 = Companion;
        f15 = (float)((CustomSwipeRefreshLayout$a)object2).b();
        n8 = 1035489772;
        f13 = 0.09f;
        String string2 = REFRESH_TRIGGER;
        Object object4 = IDLE_TRIGGER;
        if (f15 != false) {
            f15 = f11 == f13 ? 0 : (f11 < f13 ? -1 : 1);
            if (f15 < 0) {
                object3 = this.a0;
                n9 = Intrinsics.c(object3, object4) ? 1 : 0;
                if (n9 == 0) {
                    this.a0 = object4;
                    object3 = this.c0;
                    if (object3 != null) {
                        object3.a((String)object4, f10, f9);
                    }
                }
            } else {
                n9 = f11 == f13 ? 0 : (f11 > f13 ? 1 : -1);
                if (n9 >= 0 && (n9 = (int)(Intrinsics.c(object3 = this.a0, string2) ? 1 : 0)) == 0) {
                    this.a0 = string2;
                    object3 = this.c0;
                    if (object3 != null) {
                        object3.a(string2, f10, f9);
                    }
                }
            }
        } else {
            f15 = f11 == f13 ? 0 : (f11 < f13 ? -1 : 1);
            if (f15 < 0) {
                object3 = this.a0;
                n9 = Intrinsics.c(object3, object4) ? 1 : 0;
                if (n9 == 0) {
                    this.a0 = object4;
                    object3 = this.c0;
                    if (object3 != null) {
                        object3.a((String)object4, f10, f9);
                    }
                }
            } else {
                f15 = 1045891646;
                f12 = 0.21000001f;
                openEndRange = RangesKt.c(f13, f12);
                n8 = openEndRange.a((Comparable)(object4 = Float.valueOf(f11))) ? 1 : 0;
                if (n8 != 0) {
                    object3 = this.a0;
                    n9 = Intrinsics.c(object3, string2) ? 1 : 0;
                    if (n9 == 0) {
                        this.a0 = string2;
                        object3 = this.c0;
                        if (object3 != null) {
                            object3.a(string2, f10, f9);
                        }
                    }
                } else {
                    n9 = f11 == f12 ? 0 : (f11 > f12 ? 1 : -1);
                    if (n9 >= 0 && (n9 = (int)(Intrinsics.c(object3 = this.a0, object2 = SECOND_FLOOR_TRIGGER) ? 1 : 0)) == 0) {
                        this.a0 = object2;
                        object3 = this.c0;
                        if (object3 != null) {
                            object3.a((String)object2, f10, f9);
                        }
                    }
                }
            }
        }
    }

    private final void C() {
        Object object;
        Serializable serializable = this.x();
        Number number = (Number)((Pair)serializable).component1();
        float f9 = number.floatValue();
        serializable = (Number)((Pair)serializable).component2();
        float f10 = ((Number)serializable).floatValue();
        Object object2 = this.c0;
        if (object2 != null) {
            object = UP;
            object2.a((String)object, f9, f10);
        }
        int n8 = this.getScreenHeight();
        float f11 = n8;
        f11 = f9 / f11;
        int n9 = 1035489772;
        float f12 = 0.09f;
        float f13 = f11 - f12;
        float f14 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
        if (f14 < 0) {
            this.g0 = object2 = IDLE;
            object = this.c0;
            if (object != null) {
                object.a((String)object2, f9, f10);
            }
        } else {
            f14 = 1045891646;
            float f15 = 0.21000001f;
            object = RangesKt.c(f12, f15);
            Object object3 = Float.valueOf(f11);
            n9 = object.a((Comparable)object3) ? 1 : 0;
            object3 = REFRESH;
            if (n9 != 0) {
                this.g0 = object3;
                object2 = this.c0;
                if (object2 != null) {
                    object2.a((String)object3, f9, f10);
                }
            } else {
                n8 = f11 == f15 ? 0 : (f11 > f15 ? 1 : -1);
                if (n8 >= 0) {
                    object2 = Companion;
                    n8 = ((CustomSwipeRefreshLayout$a)object2).b() ? 1 : 0;
                    if (n8 == 0) {
                        object3 = SECOND_FLOOR;
                    }
                    this.g0 = object3;
                    object2 = this.c0;
                    if (object2 != null) {
                        object2.a((String)object3, f9, f10);
                    }
                }
            }
        }
        this.F();
    }

    private static final boolean D() {
        return Companion.a();
    }

    private static final float E(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return (float)(customSwipeRefreshLayout.getResources().getDisplayMetrics().widthPixels * 9) / 16.0f / 0.6f;
    }

    private final void F() {
        this.b0 = false;
        this.S = 0.0f;
        this.U = 0.0f;
        this.T = 0.0f;
        this.W = false;
        this.V = false;
    }

    private static final int G(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return customSwipeRefreshLayout.getResources().getDisplayMetrics().heightPixels;
    }

    public static final /* synthetic */ Lazy access$isAbSelected$delegate$cp() {
        return h0;
    }

    private final float getAlphaChangeDistance() {
        return ((Number)this.f0.getValue()).floatValue();
    }

    private final float getMaxSwipeDistance() {
        return ((Number)this.e0.getValue()).floatValue();
    }

    private final int getScreenHeight() {
        return ((Number)this.d0.getValue()).intValue();
    }

    public static /* synthetic */ float s(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return CustomSwipeRefreshLayout.E(customSwipeRefreshLayout);
    }

    public static /* synthetic */ boolean t() {
        return CustomSwipeRefreshLayout.D();
    }

    public static /* synthetic */ float u(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return CustomSwipeRefreshLayout.w(customSwipeRefreshLayout);
    }

    public static /* synthetic */ int v(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return CustomSwipeRefreshLayout.G(customSwipeRefreshLayout);
    }

    private static final float w(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return (float)customSwipeRefreshLayout.getScreenHeight() * 0.1f;
    }

    private final Pair x() {
        float f9 = this.U;
        Float f10 = null;
        f9 = RangesKt.e(f9, 0.0f);
        float f11 = this.getMaxSwipeDistance();
        float f12 = f9 == f11 ? 0 : (f9 < f11 ? -1 : 1);
        float f13 = 0.6f;
        if (f12 <= 0) {
            f9 *= f13;
        } else {
            f11 = this.getMaxSwipeDistance() * f13;
            f13 = this.getMaxSwipeDistance();
            f9 -= f13;
            f13 = 0.2f;
            f9 = f9 * f13 + f11;
        }
        f11 = this.getAlphaChangeDistance();
        f11 = f9 / f11;
        Float f14 = Float.valueOf(f9);
        f10 = Float.valueOf(f11);
        Pair pair = new Pair(f14, f10);
        return pair;
    }

    private final float y(MotionEvent motionEvent) {
        float f9;
        int n8;
        int n9 = motionEvent.getActionMasked();
        if (n9 == (n8 = 6)) {
            f9 = this.A(motionEvent);
        } else {
            n9 = motionEvent.getPointerCount() + -1;
            f9 = this.z(n9, motionEvent);
        }
        return f9;
    }

    private final float z(int n8, MotionEvent motionEvent) {
        float f9;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            f9 = j.a(motionEvent, n8);
        } else {
            f9 = motionEvent.getY(n8);
            int n11 = this.getScrollY();
            float f10 = n11;
            f9 += f10;
        }
        return f9;
    }

    public final String getCurrentState() {
        return this.g0;
    }

    public boolean onInterceptTouchEvent(MotionEvent object) {
        String string2;
        Intrinsics.h(object, "ev");
        Object object2 = this.g0;
        int n8 = Intrinsics.c(object2, HOVER_HALF);
        String string3 = IDLE;
        int n9 = 0;
        float f9 = 0.0f;
        boolean bl = false;
        if (n8 == 0 && (n8 = Intrinsics.c(object2 = this.g0, string2 = HOVER_FULL)) == 0) {
            object2 = this.g0;
            n8 = Intrinsics.c(object2, string3);
            if (n8 == 0) {
                return false;
            }
            n8 = ((MotionEvent)object).getAction();
            boolean bl2 = true;
            if (n8 != 0) {
                n9 = 2;
                f9 = 2.8E-45f;
                if (n8 == n9 && (n8 = (int)(this.W ? 1 : 0)) != 0) {
                    float f10 = this.y((MotionEvent)object);
                    f9 = ((MotionEvent)object).getRawX();
                    float f11 = this.T;
                    f10 = Math.abs(f10 - f11);
                    f11 = this.R;
                    f9 = Math.abs(f9 - f11);
                    float f12 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
                    float f13 = 3.0f;
                    if (f12 > 0 && (n9 = (int)(f9 == f13 ? 0 : (f9 > f13 ? 1 : -1))) > 0) {
                        this.V = bl2;
                    }
                    if ((n8 = (int)(f10 == f13 ? 0 : (f10 > f13 ? 1 : -1))) > 0 && (n8 = (int)(this.V ? 1 : 0)) == 0 && (n8 = (int)(this.canChildScrollUp() ? 1 : 0)) == 0) {
                        this.b0 = bl2;
                    }
                }
            } else {
                float f14;
                this.R = f14 = ((MotionEvent)object).getRawX();
                this.S = f14 = ((MotionEvent)object).getRawY();
                this.T = f14 = ((MotionEvent)object).getRawY();
                this.U = 0.0f;
                this.b0 = false;
                this.W = bl2;
                this.V = false;
                object2 = this.c0;
                if (object2 != null) {
                    string3 = DOWN;
                    object2.a(string3, 0.0f, 0.0f);
                }
            }
            if ((n8 = (int)(this.W ? 1 : 0)) != 0 && (n8 = (int)(this.V ? 1 : 0)) == 0) {
                bl = super.onInterceptTouchEvent((MotionEvent)object);
            }
            return bl;
        }
        object = this.c0;
        if (object != null) {
            object.a(string3, 0.0f, 0.0f);
        }
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        block5: {
            int n8;
            String string2;
            block3: {
                block4: {
                    int n9;
                    Intrinsics.h(motionEvent, "ev");
                    string2 = this.g0;
                    String string3 = IDLE;
                    n8 = Intrinsics.c(string2, string3);
                    if (n8 == 0 && (n8 = this.W) == 0) {
                        return super.onTouchEvent(motionEvent);
                    }
                    n8 = motionEvent.getAction();
                    if (n8 == (n9 = 1)) break block3;
                    n9 = 2;
                    if (n8 == n9) break block4;
                    n9 = 3;
                    if (n8 == n9) break block3;
                    break block5;
                }
                n8 = this.W ? 1 : 0;
                if (n8 != 0 && (n8 = (int)(this.canChildScrollUp() ? 1 : 0)) == 0 && (n8 = (int)(this.b0 ? 1 : 0)) != 0) {
                    this.B(motionEvent);
                }
                break block5;
            }
            if ((n8 = (int)(this.W ? 1 : 0)) != 0 && (n8 = (int)(this.b0 ? 1 : 0)) != 0) {
                this.C();
            }
            n8 = 0;
            string2 = null;
            this.W = false;
            this.F();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setCurrentState(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.g0 = string2;
    }

    public final void setOnSwipeActionListener(CustomSwipeRefreshLayout$b customSwipeRefreshLayout$b) {
        Intrinsics.h(customSwipeRefreshLayout$b, "listener");
        this.c0 = customSwipeRefreshLayout$b;
    }
}

