package com.transsion.usercenter.profile;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.usercenter.R$id;
import lg.a;

/* compiled from: source */
public class FixAppBarLayoutBehavior extends AppBarLayout.Behavior {
    private View A;
    private d B;
    private int C = -1;
    private int D = -1;
    private boolean E = false;
    private VelocityTracker F;
    private int G;
    private RecyclerView H;

    /* renamed from: q  reason: collision with root package name */
    private boolean f69177q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f69178r = false;

    /* renamed from: s  reason: collision with root package name */
    private float f69179s;

    /* renamed from: t  reason: collision with root package name */
    private float f69180t;

    /* renamed from: u  reason: collision with root package name */
    private int f69181u;

    /* renamed from: v  reason: collision with root package name */
    private int f69182v;

    /* renamed from: w  reason: collision with root package name */
    private int f69183w;

    /* renamed from: x  reason: collision with root package name */
    private int[] f69184x = null;

    /* renamed from: y  reason: collision with root package name */
    private View f69185y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ViewPager2 f69186z;

    /* compiled from: source */
    class a extends AppBarLayout.Behavior.a {
        a() {
        }

        public boolean a(AppBarLayout appBarLayout) {
            return true;
        }
    }

    /* compiled from: source */
    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            View childAt = FixAppBarLayoutBehavior.this.f69186z.getChildAt(i11);
            if (childAt != null) {
                FixAppBarLayoutBehavior.this.F0(childAt);
            }
        }
    }

    /* compiled from: source */
    public interface d {
        void a(float f11, boolean z10);
    }

    public FixAppBarLayoutBehavior() {
        R0();
    }

    private void D0() {
        ViewPager2 viewPager2 = this.f69186z;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(new b());
        }
    }

    private boolean E0() {
        RecyclerView.m layoutManager;
        RecyclerView recyclerView = this.H;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return true;
        }
        View findViewByPosition = layoutManager.findViewByPosition(0);
        if (findViewByPosition == null || findViewByPosition.getTop() < 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void F0(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt instanceof RecyclerView) {
                    this.H = (RecyclerView) childAt;
                }
            }
        }
    }

    private boolean H0() {
        if (this.f69185y != null) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(AppBarLayout appBarLayout, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f69185y.setScaleX(floatValue);
        this.f69185y.setScaleY(floatValue);
        O0(appBarLayout, (int) ((1.0f - valueAnimator.getAnimatedFraction()) * ((float) this.f69181u)));
        if (this.B != null) {
            this.B.a(Math.min((floatValue - 1.0f) / 0.3f, 1.0f), true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0 != 3) goto L_0x00d4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean M0(com.google.android.material.appbar.AppBarLayout r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r0 = r8.getActionMasked()
            int r1 = r6.D
            if (r1 >= 0) goto L_0x0016
            android.content.Context r1 = r7.getContext()
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r1)
            int r1 = r1.getScaledTouchSlop()
            r6.D = r1
        L_0x0016:
            r1 = 1056964608(0x3f000000, float:0.5)
            r2 = 0
            if (r0 == 0) goto L_0x00bc
            r3 = 1
            if (r0 == r3) goto L_0x0087
            r4 = 2
            if (r0 == r4) goto L_0x0026
            r7 = 3
            if (r0 == r7) goto L_0x00ac
            goto L_0x00d4
        L_0x0026:
            int r0 = r6.C
            int r0 = r8.findPointerIndex(r0)
            if (r0 >= 0) goto L_0x004f
            lg.a$a r7 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error processing scroll; pointer index for id "
            r0.append(r1)
            int r1 = r6.C
            r0.append(r1)
            java.lang.String r1 = " not found. Did any MotionEvents get skipped?"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FixAppBarLayoutBehavior"
            r7.i(r1, r0, r2)
            goto L_0x00d4
        L_0x004f:
            float r0 = r8.getY(r0)
            float r0 = r0 + r1
            int r0 = (int) r0
            int r1 = r6.G
            int r1 = r1 - r0
            boolean r4 = r6.E
            if (r4 != 0) goto L_0x006b
            int r4 = java.lang.Math.abs(r1)
            int r5 = r6.D
            if (r4 <= r5) goto L_0x006b
            r6.E = r3
            if (r1 <= 0) goto L_0x006a
            int r1 = r1 - r5
            goto L_0x006b
        L_0x006a:
            int r1 = r1 + r5
        L_0x006b:
            boolean r3 = r6.E
            if (r3 == 0) goto L_0x00d4
            r6.G = r0
            boolean r0 = r6.G0(r0)
            if (r0 == 0) goto L_0x007c
            boolean r7 = r6.Q0(r7, r7, r1)
            return r7
        L_0x007c:
            boolean r0 = r6.E0()
            if (r0 == 0) goto L_0x00d4
            boolean r7 = r6.Q0(r7, r7, r1)
            return r7
        L_0x0087:
            android.view.VelocityTracker r0 = r6.F
            if (r0 == 0) goto L_0x009e
            r0.addMovement(r8)
            android.view.VelocityTracker r0 = r6.F
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r1)
            android.view.VelocityTracker r0 = r6.F
            int r1 = r6.C
            float r0 = r0.getYVelocity(r1)
            goto L_0x009f
        L_0x009e:
            r0 = 0
        L_0x009f:
            r1 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L_0x00a6
            goto L_0x00a7
        L_0x00a6:
            r3 = r2
        L_0x00a7:
            r6.f69177q = r3
            r6.P0(r7)
        L_0x00ac:
            r6.E = r2
            r7 = -1
            r6.C = r7
            android.view.VelocityTracker r7 = r6.F
            if (r7 == 0) goto L_0x00d4
            r7.recycle()
            r7 = 0
            r6.F = r7
            goto L_0x00d4
        L_0x00bc:
            int r7 = r8.getPointerId(r2)
            r6.C = r7
            float r7 = r8.getY()
            float r7 = r7 + r1
            int r7 = (int) r7
            r6.G = r7
            android.view.VelocityTracker r7 = r6.F
            if (r7 != 0) goto L_0x00d4
            android.view.VelocityTracker r7 = android.view.VelocityTracker.obtain()
            r6.F = r7
        L_0x00d4:
            android.view.VelocityTracker r7 = r6.F
            if (r7 == 0) goto L_0x00db
            r7.addMovement(r8)
        L_0x00db:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.FixAppBarLayoutBehavior.M0(com.google.android.material.appbar.AppBarLayout, android.view.MotionEvent):boolean");
    }

    private void O0(ViewGroup viewGroup, int i11) {
        int childCount = viewGroup.getChildCount();
        int[] iArr = this.f69184x;
        if (iArr == null || iArr.length != childCount) {
            this.f69184x = new int[childCount];
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = viewGroup.getChildAt(i12);
                if (childAt != null) {
                    this.f69184x[i12] = childAt.getTop();
                } else {
                    this.f69184x[i12] = -1;
                }
            }
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = viewGroup.getChildAt(i13);
            if (childAt2.getId() != R$id.toolbar) {
                if (childAt2.getId() == R$id.collapsing) {
                    O0((ViewGroup) childAt2, i11);
                } else if (this.f69184x[i13] >= 0) {
                    childAt2.getMeasuredHeight();
                    childAt2.setTranslationY((float) i11);
                }
            }
        }
        ViewPager2 viewPager2 = this.f69186z;
        if (viewPager2 != null) {
            viewPager2.setTranslationY((float) i11);
        }
    }

    private void P0(AppBarLayout appBarLayout) {
        if (H0() && !this.f69178r && this.f69180t > 0.0f) {
            this.f69178r = true;
            this.f69180t = 0.0f;
            if (this.f69177q) {
                ValueAnimator duration = ValueAnimator.ofFloat(new float[]{this.f69179s, 1.0f}).setDuration(300);
                duration.addUpdateListener(new a(this, appBarLayout));
                duration.addListener(new c());
                duration.start();
                return;
            }
            this.f69185y.setScaleX(1.0f);
            this.f69185y.setScaleY(1.0f);
            O0(appBarLayout, 0);
            this.f69178r = false;
            d dVar = this.B;
            if (dVar != null) {
                dVar.a(0.0f, true);
            }
        }
    }

    private boolean Q0(AppBarLayout appBarLayout, View view, int i11) {
        if (this.f69178r || !H0() || ((i11 >= 0 || appBarLayout.getBottom() < this.f69182v) && (i11 <= 0 || appBarLayout.getBottom() <= this.f69182v))) {
            return false;
        }
        float f11 = this.f69180t + ((float) (-i11));
        this.f69180t = f11;
        float min = Math.min(f11, 500.0f);
        this.f69180t = min;
        float max = Math.max(1.0f, (min / 500.0f) + 1.0f);
        this.f69179s = max;
        this.f69181u = (int) (((float) (this.f69183w / 2)) * (max - 1.0f));
        this.f69185y.setScaleX(max);
        this.f69185y.setScaleY(this.f69179s);
        O0(appBarLayout, this.f69181u);
        view.setScrollY(0);
        if (this.B == null) {
            return true;
        }
        this.B.a(Math.min((this.f69179s - 1.0f) / 0.3f, 1.0f), false);
        return true;
    }

    private void R0() {
        u0(new a());
    }

    private void T0(int i11, AppBarLayout appBarLayout, View view, int i12) {
        if (i12 == 1) {
            int E2 = E();
            if ((i11 < 0 && E2 == 0) || (i11 > 0 && E2 == (-appBarLayout.getTotalScrollRange()))) {
                ViewCompat.stopNestedScroll(view, 1);
            }
        }
    }

    public boolean G0(int i11) {
        View view = this.A;
        if (view != null && i11 >= view.getTop()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004a, code lost:
        if (r0 != 3) goto L_0x00a7;
     */
    /* renamed from: J0 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r7, com.google.android.material.appbar.AppBarLayout r8, android.view.MotionEvent r9) {
        /*
            r6 = this;
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "---onInterceptTouchEvent isOnInterceptTouchEvent: "
            r1.append(r2)
            boolean r2 = super.k(r7, r8, r9)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FixAppBarLayoutBehavior"
            r3 = 0
            r0.c(r2, r1, r3)
            boolean r0 = r6.H0()
            if (r0 != 0) goto L_0x0028
            boolean r7 = super.k(r7, r8, r9)
            return r7
        L_0x0028:
            int r0 = r9.getActionMasked()
            int r1 = r6.D
            if (r1 >= 0) goto L_0x003e
            android.content.Context r1 = r8.getContext()
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r1)
            int r1 = r1.getScaledTouchSlop()
            r6.D = r1
        L_0x003e:
            r1 = 1056964608(0x3f000000, float:0.5)
            if (r0 == 0) goto L_0x007d
            r2 = -1
            r4 = 1
            if (r0 == r4) goto L_0x006e
            r5 = 2
            if (r0 == r5) goto L_0x004d
            r1 = 3
            if (r0 == r1) goto L_0x006e
            goto L_0x00a7
        L_0x004d:
            int r0 = r6.C
            if (r0 == r2) goto L_0x00a7
            int r0 = r9.findPointerIndex(r0)
            if (r0 >= 0) goto L_0x0058
            goto L_0x00a7
        L_0x0058:
            float r0 = r9.getY(r0)
            float r0 = r0 + r1
            int r0 = (int) r0
            int r1 = r6.G
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            int r2 = r6.D
            if (r1 <= r2) goto L_0x00a7
            r6.E = r4
            r6.G = r0
            return r4
        L_0x006e:
            r6.E = r3
            r6.C = r2
            android.view.VelocityTracker r0 = r6.F
            if (r0 == 0) goto L_0x00a7
            r0.recycle()
            r0 = 0
            r6.F = r0
            goto L_0x00a7
        L_0x007d:
            r6.E = r3
            float r0 = r9.getX()
            int r0 = (int) r0
            float r2 = r9.getY()
            int r2 = (int) r2
            boolean r0 = r7.isPointInChildBounds(r8, r0, r2)
            if (r0 == 0) goto L_0x00a7
            int r0 = r9.getPointerId(r3)
            r6.C = r0
            float r0 = r9.getY()
            float r0 = r0 + r1
            int r0 = (int) r0
            r6.G = r0
            android.view.VelocityTracker r0 = r6.F
            if (r0 != 0) goto L_0x00a7
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.F = r0
        L_0x00a7:
            android.view.VelocityTracker r0 = r6.F
            if (r0 == 0) goto L_0x00ae
            r0.addMovement(r9)
        L_0x00ae:
            boolean r7 = super.k(r7, r8, r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.FixAppBarLayoutBehavior.k(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.MotionEvent):boolean");
    }

    /* renamed from: K0 */
    public boolean o(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f11, float f12) {
        if (f12 > 100.0f) {
            this.f69177q = false;
        }
        return super.o(coordinatorLayout, appBarLayout, view, f11, f12);
    }

    /* renamed from: L0 */
    public void s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int i13, int i14, int i15) {
        super.s(coordinatorLayout, appBarLayout, view, i11, i12, i13, i14, i15);
        T0(i14, appBarLayout, view, i15);
    }

    /* renamed from: N0 */
    public boolean D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("FixAppBarLayoutBehavior", appBarLayout.getScrollY() + "   onTouchEvent " + motionEvent.toString(), false);
        if (!H0() || !M0(appBarLayout, motionEvent)) {
            return super.D(coordinatorLayout, appBarLayout, motionEvent);
        }
        return true;
    }

    public void S0(d dVar) {
        this.B = dVar;
    }

    /* renamed from: k0 */
    public boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i11) {
        boolean k02 = super.k0(coordinatorLayout, appBarLayout, i11);
        if (this.f69185y == null) {
            View findViewWithTag = coordinatorLayout.findViewWithTag("largeScale");
            this.f69185y = findViewWithTag;
            if (findViewWithTag != null) {
                appBarLayout.setClipChildren(false);
                this.f69183w = this.f69185y.getHeight();
            }
        }
        if (this.f69186z == null) {
            this.f69186z = (ViewPager2) coordinatorLayout.findViewWithTag("viewPager");
            D0();
        }
        if (this.A == null) {
            this.A = coordinatorLayout.findViewWithTag("emptyView");
        }
        this.f69182v = appBarLayout.getHeight();
        this.f69184x = null;
        return k02;
    }

    /* renamed from: m0 */
    public void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11, int i12, int[] iArr, int i13) {
        if (!E0() || !Q0(appBarLayout, view, i12)) {
            super.m0(coordinatorLayout, appBarLayout, view, i11, i12, iArr, i13);
            T0(i12, appBarLayout, view, i13);
        }
    }

    /* renamed from: q0 */
    public boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i11, int i12) {
        this.f69177q = true;
        return super.q0(coordinatorLayout, appBarLayout, view, view2, i11, i12);
    }

    /* renamed from: r0 */
    public void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i11) {
        if (H0()) {
            P0(appBarLayout);
        }
        super.r0(coordinatorLayout, appBarLayout, view, i11);
    }

    public FixAppBarLayoutBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        R0();
    }

    /* compiled from: source */
    class c implements Animator.AnimatorListener {
        c() {
        }

        public void onAnimationEnd(Animator animator) {
            FixAppBarLayoutBehavior.this.f69178r = false;
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }
}
