package com.transsion.wrapperad.view.secondfloor;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import sm.f;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u0000 K2\u00020\u0001:\u0002LMB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0016\u0010&\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0016\u0010*\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0018\u00108\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010=\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bC\u0010@R\"\u0010J\u001a\u0002008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u00102\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006N"}, d2 = {"Lcom/transsion/wrapperad/view/secondfloor/CustomSwipeRefreshLayout;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "B", "(Landroid/view/MotionEvent;)V", "C", "()V", "Lkotlin/Pair;", "", "x", "()Lkotlin/Pair;", "y", "(Landroid/view/MotionEvent;)F", "A", "", "index", "z", "(ILandroid/view/MotionEvent;)F", "F", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Lcom/transsion/wrapperad/view/secondfloor/CustomSwipeRefreshLayout$b;", "listener", "setOnSwipeActionListener", "(Lcom/transsion/wrapperad/view/secondfloor/CustomSwipeRefreshLayout$b;)V", "R", "initialTouchX", "S", "initialTouchY", "T", "lastTouchY", "U", "totalAccumulatedOffset", "V", "Z", "horizontalScrollDetected", "W", "downEventProcessed", "", "a0", "Ljava/lang/String;", "lastTrigger", "b0", "isPulling", "c0", "Lcom/transsion/wrapperad/view/secondfloor/CustomSwipeRefreshLayout$b;", "onSwipeActionListener", "d0", "Lkotlin/Lazy;", "getScreenHeight", "()I", "screenHeight", "e0", "getMaxSwipeDistance", "()F", "maxSwipeDistance", "f0", "getAlphaChangeDistance", "alphaChangeDistance", "g0", "getCurrentState", "()Ljava/lang/String;", "setCurrentState", "(Ljava/lang/String;)V", "currentState", "Companion", "a", "b", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CustomSwipeRefreshLayout extends SwipeRefreshLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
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
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public static final Lazy f70472h0 = LazyKt.b(new b());
    private float R;
    private float S;
    private float T;
    private float U;
    private boolean V;
    private boolean W;

    /* renamed from: a0  reason: collision with root package name */
    private String f70473a0;

    /* renamed from: b0  reason: collision with root package name */
    private boolean f70474b0;

    /* renamed from: c0  reason: collision with root package name */
    private b f70475c0;

    /* renamed from: d0  reason: collision with root package name */
    private final Lazy f70476d0;

    /* renamed from: e0  reason: collision with root package name */
    private final Lazy f70477e0;

    /* renamed from: f0  reason: collision with root package name */
    private final Lazy f70478f0;

    /* renamed from: g0  reason: collision with root package name */
    private String f70479g0;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            String str;
            Boolean m12;
            ConfigBean c11 = f.f2508c.a().c(CustomSwipeRefreshLayout.KEY_AB_CONFIG, true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0 || (m12 = StringsKt.m1(str)) == null) {
                return false;
            }
            return m12.booleanValue();
        }

        public final boolean b() {
            return ((Boolean) CustomSwipeRefreshLayout.f70472h0.getValue()).booleanValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(String str, float f11, float f12);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomSwipeRefreshLayout(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final float A(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            if (i11 != actionIndex) {
                return z(i11, motionEvent);
            }
        }
        return z(0, motionEvent);
    }

    private final void B(MotionEvent motionEvent) {
        float y10 = y(motionEvent);
        float f11 = y10 - this.T;
        float f12 = this.U;
        if (f12 + f11 >= 0.0f) {
            this.U = f12 + f11;
        } else {
            this.U = 0.0f;
        }
        this.T = y10;
        Pair x10 = x();
        float floatValue = ((Number) x10.component1()).floatValue();
        float floatValue2 = ((Number) x10.component2()).floatValue();
        b bVar = this.f70475c0;
        if (bVar != null) {
            bVar.a(MOVE, floatValue, floatValue2);
        }
        float screenHeight = floatValue / ((float) getScreenHeight());
        if (Companion.b()) {
            if (screenHeight < 0.09f) {
                if (!Intrinsics.c(this.f70473a0, IDLE_TRIGGER)) {
                    this.f70473a0 = IDLE_TRIGGER;
                    b bVar2 = this.f70475c0;
                    if (bVar2 != null) {
                        bVar2.a(IDLE_TRIGGER, floatValue, floatValue2);
                    }
                }
            } else if (screenHeight >= 0.09f && !Intrinsics.c(this.f70473a0, REFRESH_TRIGGER)) {
                this.f70473a0 = REFRESH_TRIGGER;
                b bVar3 = this.f70475c0;
                if (bVar3 != null) {
                    bVar3.a(REFRESH_TRIGGER, floatValue, floatValue2);
                }
            }
        } else if (screenHeight < 0.09f) {
            if (!Intrinsics.c(this.f70473a0, IDLE_TRIGGER)) {
                this.f70473a0 = IDLE_TRIGGER;
                b bVar4 = this.f70475c0;
                if (bVar4 != null) {
                    bVar4.a(IDLE_TRIGGER, floatValue, floatValue2);
                }
            }
        } else if (RangesKt.c(0.09f, 0.21000001f).a(Float.valueOf(screenHeight))) {
            if (!Intrinsics.c(this.f70473a0, REFRESH_TRIGGER)) {
                this.f70473a0 = REFRESH_TRIGGER;
                b bVar5 = this.f70475c0;
                if (bVar5 != null) {
                    bVar5.a(REFRESH_TRIGGER, floatValue, floatValue2);
                }
            }
        } else if (screenHeight >= 0.21000001f && !Intrinsics.c(this.f70473a0, SECOND_FLOOR_TRIGGER)) {
            this.f70473a0 = SECOND_FLOOR_TRIGGER;
            b bVar6 = this.f70475c0;
            if (bVar6 != null) {
                bVar6.a(SECOND_FLOOR_TRIGGER, floatValue, floatValue2);
            }
        }
    }

    private final void C() {
        Pair x10 = x();
        float floatValue = ((Number) x10.component1()).floatValue();
        float floatValue2 = ((Number) x10.component2()).floatValue();
        b bVar = this.f70475c0;
        if (bVar != null) {
            bVar.a(UP, floatValue, floatValue2);
        }
        float screenHeight = floatValue / ((float) getScreenHeight());
        if (screenHeight < 0.09f) {
            this.f70479g0 = IDLE;
            b bVar2 = this.f70475c0;
            if (bVar2 != null) {
                bVar2.a(IDLE, floatValue, floatValue2);
            }
        } else {
            boolean a11 = RangesKt.c(0.09f, 0.21000001f).a(Float.valueOf(screenHeight));
            String str = REFRESH;
            if (a11) {
                this.f70479g0 = str;
                b bVar3 = this.f70475c0;
                if (bVar3 != null) {
                    bVar3.a(str, floatValue, floatValue2);
                }
            } else if (screenHeight >= 0.21000001f) {
                if (!Companion.b()) {
                    str = SECOND_FLOOR;
                }
                this.f70479g0 = str;
                b bVar4 = this.f70475c0;
                if (bVar4 != null) {
                    bVar4.a(str, floatValue, floatValue2);
                }
            }
        }
        F();
    }

    /* access modifiers changed from: private */
    public static final boolean D() {
        return Companion.a();
    }

    /* access modifiers changed from: private */
    public static final float E(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return (((float) (customSwipeRefreshLayout.getResources().getDisplayMetrics().widthPixels * 9)) / 16.0f) / 0.6f;
    }

    private final void F() {
        this.f70474b0 = false;
        this.S = 0.0f;
        this.U = 0.0f;
        this.T = 0.0f;
        this.W = false;
        this.V = false;
    }

    /* access modifiers changed from: private */
    public static final int G(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return customSwipeRefreshLayout.getResources().getDisplayMetrics().heightPixels;
    }

    private final float getAlphaChangeDistance() {
        return ((Number) this.f70478f0.getValue()).floatValue();
    }

    private final float getMaxSwipeDistance() {
        return ((Number) this.f70477e0.getValue()).floatValue();
    }

    private final int getScreenHeight() {
        return ((Number) this.f70476d0.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final float w(CustomSwipeRefreshLayout customSwipeRefreshLayout) {
        return ((float) customSwipeRefreshLayout.getScreenHeight()) * 0.1f;
    }

    private final Pair x() {
        float f11;
        float e11 = RangesKt.e(this.U, 0.0f);
        if (e11 <= getMaxSwipeDistance()) {
            f11 = e11 * 0.6f;
        } else {
            f11 = ((e11 - getMaxSwipeDistance()) * 0.2f) + (getMaxSwipeDistance() * 0.6f);
        }
        return new Pair(Float.valueOf(f11), Float.valueOf(f11 / getAlphaChangeDistance()));
    }

    private final float y(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 6) {
            return A(motionEvent);
        }
        return z(motionEvent.getPointerCount() - 1, motionEvent);
    }

    private final float z(int i11, MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT >= 29) {
            return motionEvent.getRawY(i11);
        }
        return motionEvent.getY(i11) + ((float) getScrollY());
    }

    public final String getCurrentState() {
        return this.f70479g0;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "ev");
        if (Intrinsics.c(this.f70479g0, HOVER_HALF) || Intrinsics.c(this.f70479g0, HOVER_FULL)) {
            b bVar = this.f70475c0;
            if (bVar != null) {
                bVar.a(IDLE, 0.0f, 0.0f);
            }
            return false;
        } else if (!Intrinsics.c(this.f70479g0, IDLE)) {
            return false;
        } else {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.R = motionEvent.getRawX();
                this.S = motionEvent.getRawY();
                this.T = motionEvent.getRawY();
                this.U = 0.0f;
                this.f70474b0 = false;
                this.W = true;
                this.V = false;
                b bVar2 = this.f70475c0;
                if (bVar2 != null) {
                    bVar2.a(DOWN, 0.0f, 0.0f);
                }
            } else if (action == 2 && this.W) {
                float y10 = y(motionEvent);
                float rawX = motionEvent.getRawX();
                float abs = Math.abs(y10 - this.T);
                float abs2 = Math.abs(rawX - this.R);
                if (abs2 > abs && abs2 > 3.0f) {
                    this.V = true;
                }
                if (abs > 3.0f && !this.V && !canChildScrollUp()) {
                    this.f70474b0 = true;
                }
            }
            if (!this.W || this.V) {
                return false;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        if (r0 != 3) goto L_0x0049;
     */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.h(r3, r0)
            java.lang.String r0 = r2.f70479g0
            java.lang.String r1 = "IDLE"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 != 0) goto L_0x0018
            boolean r0 = r2.W
            if (r0 != 0) goto L_0x0018
            boolean r3 = super.onTouchEvent(r3)
            return r3
        L_0x0018:
            int r0 = r3.getAction()
            r1 = 1
            if (r0 == r1) goto L_0x0038
            r1 = 2
            if (r0 == r1) goto L_0x0026
            r1 = 3
            if (r0 == r1) goto L_0x0038
            goto L_0x0049
        L_0x0026:
            boolean r0 = r2.W
            if (r0 == 0) goto L_0x0049
            boolean r0 = r2.canChildScrollUp()
            if (r0 != 0) goto L_0x0049
            boolean r0 = r2.f70474b0
            if (r0 == 0) goto L_0x0049
            r2.B(r3)
            goto L_0x0049
        L_0x0038:
            boolean r0 = r2.W
            if (r0 == 0) goto L_0x0043
            boolean r0 = r2.f70474b0
            if (r0 == 0) goto L_0x0043
            r2.C()
        L_0x0043:
            r0 = 0
            r2.W = r0
            r2.F()
        L_0x0049:
            boolean r3 = super.onTouchEvent(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setCurrentState(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f70479g0 = str;
    }

    public final void setOnSwipeActionListener(b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70475c0 = bVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70473a0 = IDLE_TRIGGER;
        this.f70476d0 = LazyKt.b(new c(this));
        this.f70477e0 = LazyKt.b(new d(this));
        this.f70478f0 = LazyKt.b(new e(this));
        this.f70479g0 = IDLE;
    }
}
