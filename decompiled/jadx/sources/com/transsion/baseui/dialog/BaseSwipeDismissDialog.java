package com.transsion.baseui.dialog;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.collection.s;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import ck.k;
import ck.l;
import ck.m;
import ck.n;
import ck.o;
import ck.p;
import ck.q;
import ck.r;
import ck.t;
import com.google.android.material.card.MaterialCardView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0002|}B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J3\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0003J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003J\u0017\u00108\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b8\u0010\bJ\u000f\u00109\u001a\u00020\u0006H\u0004¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\u0010H\u0014¢\u0006\u0004\b:\u0010\u001fJ\u000f\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>H\u0014¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020;H\u0014¢\u0006\u0004\bB\u0010=J\u000f\u0010C\u001a\u00020;H\u0014¢\u0006\u0004\bC\u0010=J\u000f\u0010D\u001a\u00020 H\u0014¢\u0006\u0004\bD\u0010\"J\u000f\u0010E\u001a\u00020;H\u0014¢\u0006\u0004\bE\u0010=J\u000f\u0010F\u001a\u00020;H\u0014¢\u0006\u0004\bF\u0010=J\u000f\u0010G\u001a\u00020;H\u0014¢\u0006\u0004\bG\u0010=J\u0011\u0010H\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\bJ\u0010IJ\u001f\u0010M\u001a\u00020\u00062\u0006\u0010K\u001a\u00020 2\u0006\u0010L\u001a\u00020 H\u0014¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020;H\u0014¢\u0006\u0004\bO\u0010=J\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0003J\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\u0003R\u0018\u0010T\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010g\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001b\u0010s\u001a\u00020;8BX\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010=R\u001a\u0010y\u001a\u00020t8\u0014X\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0016\u0010{\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010^¨\u0006~"}, d2 = {"Lcom/transsion/baseui/dialog/BaseSwipeDismissDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/Window;", "window", "", "O0", "(Landroid/view/Window;)V", "Landroid/view/View;", "root", "l1", "(Landroid/view/View;)Landroid/view/View;", "P0", "Landroid/view/MotionEvent;", "event", "", "g1", "(Landroid/view/MotionEvent;Landroid/view/View;)Z", "p1", "target", "m1", "(Landroid/view/View;)V", "scrollView", "o1", "disallowParentIntercept", "captureOnDown", "requireNestedScrollAtTop", "e1", "(Landroid/view/MotionEvent;ZZZ)Z", "K0", "()Z", "", "M0", "()F", "k1", "currentRawY", "d1", "(F)V", "velocityY", "c1", "B0", "D0", "L0", "q1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "N0", "F0", "f1", "", "V0", "()I", "Landroidx/core/view/WindowInsetsCompat;", "insets", "h1", "(Landroidx/core/view/WindowInsetsCompat;)V", "S0", "R0", "W0", "a1", "T0", "Y0", "Z0", "()Landroid/view/View;", "i1", "translationY", "progress", "j1", "(FF)V", "U0", "dismissAllowingStateLoss", "onDestroyView", "c", "Landroid/view/View;", "swipeTargetView", "Landroid/view/GestureDetector;", "d", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/view/VelocityTracker;", "e", "Landroid/view/VelocityTracker;", "velocityTracker", "f", "Z", "isDragging", "g", "F", "dragStartY", "h", "currentTranslationY", "i", "I", "activeTouchPointerId", "Landroid/animation/ValueAnimator;", "j", "Landroid/animation/ValueAnimator;", "currentAnimator", "Lkotlin/Function0;", "k", "Lkotlin/jvm/functions/Function0;", "onSwipeDismissListener", "l", "Lkotlin/Lazy;", "b1", "touchSlop", "Lcom/transsion/baseui/dialog/BaseSwipeDismissDialog$a;", "m", "Lcom/transsion/baseui/dialog/BaseSwipeDismissDialog$a;", "X0", "()Lcom/transsion/baseui/dialog/BaseSwipeDismissDialog$a;", "swipeConfig", "n", "outsideDismissTapConfigured", "a", "b", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class BaseSwipeDismissDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private View f52615c;

    /* renamed from: d  reason: collision with root package name */
    private GestureDetector f52616d;

    /* renamed from: e  reason: collision with root package name */
    private VelocityTracker f52617e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f52618f;

    /* renamed from: g  reason: collision with root package name */
    private float f52619g;

    /* renamed from: h  reason: collision with root package name */
    private float f52620h;

    /* renamed from: i  reason: collision with root package name */
    private int f52621i = -1;

    /* renamed from: j  reason: collision with root package name */
    private ValueAnimator f52622j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public Function0 f52623k;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f52624l = LazyKt.b(new l(this));

    /* renamed from: m  reason: collision with root package name */
    private final a f52625m = new a(0.0f, 0.0f, 0, 0, 0.0f, false, 63, (DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private boolean f52626n;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final float f52627a;

        /* renamed from: b  reason: collision with root package name */
        private final float f52628b;

        /* renamed from: c  reason: collision with root package name */
        private final long f52629c;

        /* renamed from: d  reason: collision with root package name */
        private final long f52630d;

        /* renamed from: e  reason: collision with root package name */
        private final float f52631e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f52632f;

        public a() {
            this(0.0f, 0.0f, 0, 0, 0.0f, false, 63, (DefaultConstructorMarker) null);
        }

        public final boolean a() {
            return this.f52632f;
        }

        public final long b() {
            return this.f52630d;
        }

        public final float c() {
            return this.f52627a;
        }

        public final float d() {
            return this.f52628b;
        }

        public final long e() {
            return this.f52629c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f52627a, aVar.f52627a) == 0 && Float.compare(this.f52628b, aVar.f52628b) == 0 && this.f52629c == aVar.f52629c && this.f52630d == aVar.f52630d && Float.compare(this.f52631e, aVar.f52631e) == 0 && this.f52632f == aVar.f52632f) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.f52627a) * 31) + Float.floatToIntBits(this.f52628b)) * 31) + s.a(this.f52629c)) * 31) + s.a(this.f52630d)) * 31) + Float.floatToIntBits(this.f52631e)) * 31) + androidx.compose.foundation.e.a(this.f52632f);
        }

        public String toString() {
            float f11 = this.f52627a;
            float f12 = this.f52628b;
            long j11 = this.f52629c;
            long j12 = this.f52630d;
            float f13 = this.f52631e;
            boolean z10 = this.f52632f;
            return "SwipeConfig(dismissThreshold=" + f11 + ", dismissVelocity=" + f12 + ", restoreDuration=" + j11 + ", dismissDuration=" + j12 + ", minAlpha=" + f13 + ", dimWithContent=" + z10 + ")";
        }

        public a(float f11, float f12, long j11, long j12, float f13, boolean z10) {
            this.f52627a = f11;
            this.f52628b = f12;
            this.f52629c = j11;
            this.f52630d = j12;
            this.f52631e = f13;
            this.f52632f = z10;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(float r9, float r10, long r11, long r13, float r15, boolean r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            /*
                r8 = this;
                r0 = r17 & 1
                if (r0 == 0) goto L_0x0007
                r0 = 1128792064(0x43480000, float:200.0)
                goto L_0x0008
            L_0x0007:
                r0 = r9
            L_0x0008:
                r1 = r17 & 2
                if (r1 == 0) goto L_0x000f
                r1 = 1145569280(0x44480000, float:800.0)
                goto L_0x0010
            L_0x000f:
                r1 = r10
            L_0x0010:
                r2 = r17 & 4
                if (r2 == 0) goto L_0x0017
                r2 = 250(0xfa, double:1.235E-321)
                goto L_0x0018
            L_0x0017:
                r2 = r11
            L_0x0018:
                r4 = r17 & 8
                if (r4 == 0) goto L_0x001f
                r4 = 200(0xc8, double:9.9E-322)
                goto L_0x0020
            L_0x001f:
                r4 = r13
            L_0x0020:
                r6 = r17 & 16
                if (r6 == 0) goto L_0x0028
                r6 = 1058642330(0x3f19999a, float:0.6)
                goto L_0x0029
            L_0x0028:
                r6 = r15
            L_0x0029:
                r7 = r17 & 32
                if (r7 == 0) goto L_0x002f
                r7 = 0
                goto L_0x0031
            L_0x002f:
                r7 = r16
            L_0x0031:
                r9 = r8
                r10 = r0
                r11 = r1
                r12 = r2
                r14 = r4
                r16 = r6
                r17 = r7
                r9.<init>(r10, r11, r12, r14, r16, r17)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.dialog.BaseSwipeDismissDialog.a.<init>(float, float, long, long, float, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* compiled from: source */
    private final class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            if (!BaseSwipeDismissDialog.this.f52618f || f12 <= BaseSwipeDismissDialog.this.X0().d()) {
                return false;
            }
            BaseSwipeDismissDialog.this.B0();
            return true;
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseSwipeDismissDialog f52636a;

        e(BaseSwipeDismissDialog baseSwipeDismissDialog) {
            this.f52636a = baseSwipeDismissDialog;
        }

        public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
            Intrinsics.h(recyclerView, "recyclerView");
            Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return this.f52636a.e1(motionEvent, true, false, true);
        }
    }

    /* access modifiers changed from: private */
    public final void B0() {
        View view = this.f52615c;
        if (view == null) {
            dismissAllowingStateLoss();
            return;
        }
        L0();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(X0().b());
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new k(view, view.getTranslationY(), (float) view.getHeight()));
        Intrinsics.e(ofFloat);
        ofFloat.addListener(new c(this));
        ofFloat.start();
        this.f52622j = ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void C0(View view, float f11, float f12, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(f11 + ((f12 - f11) * ((Float) animatedValue).floatValue()));
    }

    private final void D0() {
        View view = this.f52615c;
        if (view != null) {
            L0();
            float translationY = view.getTranslationY();
            if (translationY != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                ofFloat.setDuration(X0().e());
                ofFloat.setInterpolator(new DecelerateInterpolator());
                ofFloat.addUpdateListener(new m(view, translationY));
                Intrinsics.e(ofFloat);
                ofFloat.addListener(new d(view));
                ofFloat.start();
                this.f52622j = ofFloat;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(View view, float f11, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(f11 * (1.0f - ((Float) animatedValue).floatValue()));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001f, code lost:
        if (r2.intValue() > 0) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit G0(com.transsion.baseui.dialog.BaseSwipeDismissDialog r2, android.widget.FrameLayout r3, float r4, android.view.View r5) {
        /*
            android.app.Dialog r2 = r2.getDialog()
            r0 = 0
            if (r2 == 0) goto L_0x0022
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L_0x0022
            android.view.View r2 = r2.getDecorView()
            if (r2 == 0) goto L_0x0022
            int r2 = r2.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r1 = r2.intValue()
            if (r1 <= 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r2 = r0
        L_0x0023:
            int r3 = r3.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r1 = r3.intValue()
            if (r1 <= 0) goto L_0x0032
            r0 = r3
        L_0x0032:
            if (r2 == 0) goto L_0x0039
            int r2 = r2.intValue()
            goto L_0x0044
        L_0x0039:
            if (r0 == 0) goto L_0x0040
            int r2 = r0.intValue()
            goto L_0x0044
        L_0x0040:
            int r2 = com.blankj.utilcode.util.y.c()
        L_0x0044:
            float r2 = (float) r2
            float r2 = r2 * r4
            int r2 = (int) r2
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r4 = -1
            r0 = 80
            r3.<init>(r4, r2, r0)
            r5.setLayoutParams(r3)
            kotlin.Unit r2 = kotlin.Unit.f74408a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.dialog.BaseSwipeDismissDialog.G0(com.transsion.baseui.dialog.BaseSwipeDismissDialog, android.widget.FrameLayout, float, android.view.View):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final void H0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        function0.invoke();
        baseSwipeDismissDialog.P0();
    }

    /* access modifiers changed from: private */
    public static final void I0(Function0 function0, BaseSwipeDismissDialog baseSwipeDismissDialog) {
        function0.invoke();
        baseSwipeDismissDialog.P0();
    }

    /* access modifiers changed from: private */
    public static final void J0(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        baseSwipeDismissDialog.P0();
    }

    private final boolean K0() {
        View Z0 = Z0();
        if (Z0 instanceof RecyclerView) {
            return !((RecyclerView) Z0).canScrollVertically(-1);
        }
        return true;
    }

    private final void L0() {
        ValueAnimator valueAnimator = this.f52622j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f52622j = null;
    }

    private final float M0() {
        VelocityTracker velocityTracker = this.f52617e;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
        }
        VelocityTracker velocityTracker2 = this.f52617e;
        if (velocityTracker2 != null) {
            return velocityTracker2.getYVelocity();
        }
        return 0.0f;
    }

    private final void O0(Window window) {
        ViewGroup.LayoutParams layoutParams;
        window.setLayout(-1, -1);
        View decorView = window.getDecorView();
        Intrinsics.g(decorView, "getDecorView(...)");
        decorView.setPadding(0, 0, 0, 0);
        if (decorView instanceof ViewGroup) {
            ((ViewGroup) decorView).setClipToPadding(false);
            View findViewById = decorView.findViewById(16908290);
            if (findViewById != null) {
                findViewById.setPadding(0, 0, 0, 0);
            }
            if (!(findViewById == null || (layoutParams = findViewById.getLayoutParams()) == null)) {
                layoutParams.height = -1;
            }
        }
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -1;
            } else {
                layoutParams2 = null;
            }
            view.setLayoutParams(layoutParams2);
            view.setPadding(0, 0, 0, 0);
        }
    }

    private final void P0() {
        View view;
        if (!this.f52626n && f1()) {
            int V0 = V0();
            if (V0 != 0) {
                View view2 = getView();
                if (view2 != null) {
                    view = view2.findViewById(V0);
                } else {
                    view = null;
                }
            } else {
                view = getView();
            }
            if (view != null) {
                view.setClickable(true);
                view.setOnTouchListener(new t(this));
                this.f52626n = true;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean Q0(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        Intrinsics.e(motionEvent);
        Intrinsics.e(view);
        if (!baseSwipeDismissDialog.g1(motionEvent, view)) {
            return false;
        }
        baseSwipeDismissDialog.dismissAllowingStateLoss();
        return true;
    }

    private final int b1() {
        return ((Number) this.f52624l.getValue()).intValue();
    }

    private final void c1(float f11) {
        if (this.f52620h > X0().c() || (this.f52620h > ((float) b1()) && f11 > X0().d())) {
            B0();
        } else {
            D0();
        }
    }

    private final void d1(float f11) {
        View view;
        Dialog dialog;
        Window window;
        float f12 = f11 - this.f52619g;
        if (f12 >= 0.0f && (view = this.f52615c) != null) {
            this.f52620h = f12;
            view.setTranslationY(f12);
            float l11 = RangesKt.l(this.f52620h / (((float) view.getHeight()) * 0.5f), 0.0f, 1.0f);
            if (!(!X0().a() || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount((1.0f - l11) * 0.5f);
            }
            j1(this.f52620h, l11);
        }
    }

    /* access modifiers changed from: private */
    public final boolean e1(MotionEvent motionEvent, boolean z10, boolean z11, boolean z12) {
        View view;
        ViewParent parent;
        ValueAnimator valueAnimator = this.f52622j;
        int i11 = 1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    VelocityTracker velocityTracker = this.f52617e;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    float rawY = motionEvent.getRawY() - this.f52619g;
                    if (!this.f52618f) {
                        if (rawY <= ((float) b1())) {
                            return false;
                        }
                        if (z12 && !K0()) {
                            return false;
                        }
                        this.f52618f = true;
                        L0();
                        if (!(!z10 || (view = this.f52615c) == null || (parent = view.getParent()) == null)) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (!this.f52618f) {
                        return false;
                    }
                    d1(motionEvent.getRawY());
                    return true;
                } else if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return false;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.f52621i) {
                        if (actionIndex != 0) {
                            i11 = 0;
                        }
                        if (i11 < motionEvent.getPointerCount()) {
                            this.f52621i = motionEvent.getPointerId(i11);
                            this.f52619g = motionEvent.getY(i11) + (motionEvent.getRawY() - motionEvent.getY());
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f52617e;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    return this.f52618f;
                }
            }
            VelocityTracker velocityTracker3 = this.f52617e;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            if (!this.f52618f) {
                k1();
                return false;
            }
            this.f52618f = false;
            c1(M0());
            k1();
            return true;
        }
        this.f52621i = motionEvent.getPointerId(0);
        this.f52619g = motionEvent.getRawY();
        this.f52618f = false;
        VelocityTracker velocityTracker4 = this.f52617e;
        if (velocityTracker4 != null) {
            velocityTracker4.recycle();
        }
        VelocityTracker obtain = VelocityTracker.obtain();
        this.f52617e = obtain;
        if (obtain != null) {
            obtain.addMovement(motionEvent);
        }
        return z11;
    }

    private final boolean g1(MotionEvent motionEvent, View view) {
        View view2;
        int R0 = R0();
        if (R0 != 0) {
            view2 = view.findViewById(R0);
        } else {
            view2 = this.f52615c;
        }
        if (view2 == null) {
            return true;
        }
        if (motionEvent.getY() < ((float) view2.getTop()) + view2.getTranslationY()) {
            return true;
        }
        return false;
    }

    private final void k1() {
        VelocityTracker velocityTracker = this.f52617e;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f52617e = null;
    }

    private final View l1(View view) {
        View findViewById;
        View findViewById2;
        int a12 = a1();
        if (a12 != 0 && (findViewById2 = view.findViewById(a12)) != null) {
            return findViewById2;
        }
        int S0 = S0();
        if (S0 == 0 || (findViewById = view.findViewById(S0)) == null) {
            return view;
        }
        return findViewById;
    }

    private final void m1(View view) {
        view.setOnTouchListener(new ck.s(this));
    }

    /* access modifiers changed from: private */
    public static final boolean n1(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, MotionEvent motionEvent) {
        Intrinsics.e(motionEvent);
        return baseSwipeDismissDialog.e1(motionEvent, true, true, false);
    }

    private final void o1(View view) {
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).addOnItemTouchListener(new e(this));
        }
    }

    private final void p1() {
        View view;
        View findViewById;
        this.f52616d = new GestureDetector(requireContext(), new b());
        int Y0 = Y0();
        if (!(Y0 == 0 || (view = getView()) == null || (findViewById = view.findViewById(Y0)) == null)) {
            m1(findViewById);
        }
        View Z0 = Z0();
        if (Z0 != null) {
            o1(Z0);
        }
        View i12 = i1();
        if (i12 != null && Y0 == 0) {
            m1(i12);
        }
    }

    private final void q1() {
        View view = getView();
        if (view != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new r(this));
        }
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat r1(BaseSwipeDismissDialog baseSwipeDismissDialog, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "v");
        Intrinsics.h(windowInsetsCompat, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
        baseSwipeDismissDialog.h1(windowInsetsCompat);
        return windowInsetsCompat;
    }

    /* access modifiers changed from: private */
    public static final int s1(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        return ViewConfiguration.get(baseSwipeDismissDialog.requireContext()).getScaledTouchSlop();
    }

    /* access modifiers changed from: protected */
    public final void F0() {
        View findViewById;
        FrameLayout frameLayout;
        Window window;
        int R0 = R0();
        if (R0 == 0) {
            View view = getView();
            if (view != null) {
                view.post(new n(this));
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null && (findViewById = view2.findViewById(R0)) != null) {
            ViewParent parent = findViewById.getParent();
            View view3 = null;
            if (parent instanceof FrameLayout) {
                frameLayout = (FrameLayout) parent;
            } else {
                frameLayout = null;
            }
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
                o oVar = new o(this, frameLayout, W0(), findViewById);
                Dialog dialog = getDialog();
                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                    view3 = window.getDecorView();
                }
                if (view3 != null && view3.getHeight() > 0) {
                    oVar.invoke();
                    P0();
                } else if (view3 != null) {
                    view3.post(new p(oVar, this));
                } else {
                    frameLayout.post(new q(oVar, this));
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void N0(Window window) {
        Intrinsics.h(window, "window");
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(201326592);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(U0());
        if (Build.VERSION.SDK_INT >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
    }

    /* access modifiers changed from: protected */
    public int R0() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int S0() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int T0() {
        return S0();
    }

    /* access modifiers changed from: protected */
    public int U0() {
        return Color.parseColor("#000000");
    }

    /* access modifiers changed from: protected */
    public int V0() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public float W0() {
        return 0.75f;
    }

    /* access modifiers changed from: protected */
    public a X0() {
        return this.f52625m;
    }

    /* access modifiers changed from: protected */
    public int Y0() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public View Z0() {
        return null;
    }

    /* access modifiers changed from: protected */
    public int a1() {
        int R0 = R0();
        if (R0 != 0) {
            return R0;
        }
        return S0();
    }

    public void dismissAllowingStateLoss() {
        Window window;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setWindowAnimations(0);
        }
        super.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: protected */
    public boolean f1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void h1(WindowInsetsCompat windowInsetsCompat) {
        View view;
        Intrinsics.h(windowInsetsCompat, "insets");
        int T0 = T0();
        if (T0 != 0) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(T0);
            } else {
                view = null;
            }
        } else {
            view = this.f52615c;
        }
        if (view != null) {
            int i11 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).f21406d;
            int i12 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).f21406d;
            if (i11 <= 0) {
                i11 = i12;
            }
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i11);
        }
    }

    /* access modifiers changed from: protected */
    public View i1() {
        return null;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.SwipeDismissDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        onCreateDialog.setCanceledOnTouchOutside(f1());
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
            window.setGravity(MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START);
            window.setLayout(-1, -1);
            window.setSoftInputMode(48);
            window.setBackgroundDrawable((Drawable) null);
            N0(window);
        }
        return onCreateDialog;
    }

    public void onDestroyView() {
        View view;
        this.f52626n = false;
        int V0 = V0();
        if (V0 != 0) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(V0);
            } else {
                view = null;
            }
        } else {
            view = getView();
        }
        if (view != null) {
            view.setOnTouchListener((View.OnTouchListener) null);
        }
        L0();
        k1();
        this.f52616d = null;
        this.f52615c = null;
        super.onDestroyView();
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            N0(window);
            O0(window);
        }
        F0();
        View view = getView();
        if (view != null) {
            ViewCompat.requestApplyInsets(view);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f52615c = l1(view);
        p1();
        q1();
    }

    /* compiled from: source */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseSwipeDismissDialog f52634a;

        public c(BaseSwipeDismissDialog baseSwipeDismissDialog) {
            this.f52634a = baseSwipeDismissDialog;
        }

        public void onAnimationEnd(Animator animator) {
            Window window;
            Function0 y02 = this.f52634a.f52623k;
            if (y02 != null) {
                y02.invoke();
            }
            Dialog dialog = this.f52634a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setWindowAnimations(0);
            }
            this.f52634a.dismissAllowingStateLoss();
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: source */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f52635a;

        public d(View view) {
            this.f52635a = view;
        }

        public void onAnimationEnd(Animator animator) {
            this.f52635a.setTranslationY(0.0f);
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    /* access modifiers changed from: protected */
    public void j1(float f11, float f12) {
    }
}
