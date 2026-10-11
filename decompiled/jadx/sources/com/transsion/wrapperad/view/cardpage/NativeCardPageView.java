package com.transsion.wrapperad.view.cardpage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@SourceDebugExtension
@SuppressLint({"ClickableViewAccessibility"})
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 b2\u00020\u0001:\u00026cB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010!\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0000¢\u0006\u0004\b%\u0010$J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0000¢\u0006\u0004\b5\u0010$R\"\u0010;\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u0012R\"\u0010?\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010\u0012R\u0016\u0010A\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010@R\u0016\u0010C\u001a\u0002028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0019\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010KR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010OR\u0016\u0010Q\u001a\u00020.8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010OR\u0016\u0010T\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u00107R\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u00107R\u0016\u0010]\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010SR\u0016\u0010_\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010VR\u0016\u0010a\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010V¨\u0006d"}, d2 = {"Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "()V", "Landroidx/viewpager2/widget/CompositePageTransformer;", "j", "()Landroidx/viewpager2/widget/CompositePageTransformer;", "position", "g", "(I)V", "", "positionOffset", "positionOffsetPixels", "f", "(IFI)V", "state", "e", "i", "h", "c", "(I)I", "", "Lcom/transsion/wrapperad/view/cardpage/f;", "data", "setPageData", "(Ljava/util/List;)Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "startAutoScroll", "()Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "pauseAutoScroll", "", "interval", "setScrollInterval", "(J)Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "", "disable", "setDisableRightSwipe", "(Z)Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "listener", "setOnPageChangeListener", "(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "destroy", "a", "I", "getContentWidth", "()I", "setContentWidth", "contentWidth", "b", "getStackOffset", "setStackOffset", "stackOffset", "J", "scrollInterval", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "Lcom/transsion/wrapperad/view/cardpage/e;", "Lcom/transsion/wrapperad/view/cardpage/e;", "pageAdapter", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView$AutoScrollRunnable;", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView$AutoScrollRunnable;", "autoScrollRunnable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isAutoScrolling", "Ljava/util/List;", "pageDataList", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageChangeListener", "pageChangeCallback", "k", "Z", "isScrolling", "l", "F", "stackPageScale", "m", "lastOffsetX", "n", "lastPosition", "o", "disableRightSwipe", "p", "disableRightSwipeThreshold", "q", "switchPagePercent", "Companion", "AutoScrollRunnable", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NativeCardPageView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final float STACK_OFFSET = 12.0f;

    /* renamed from: a  reason: collision with root package name */
    private int f70420a;

    /* renamed from: b  reason: collision with root package name */
    private int f70421b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f70422c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ViewPager2 f70423d;

    /* renamed from: e  reason: collision with root package name */
    private e f70424e;

    /* renamed from: f  reason: collision with root package name */
    private AutoScrollRunnable f70425f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public AtomicBoolean f70426g;

    /* renamed from: h  reason: collision with root package name */
    private List f70427h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPager2.OnPageChangeCallback f70428i;

    /* renamed from: j  reason: collision with root package name */
    private ViewPager2.OnPageChangeCallback f70429j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f70430k;

    /* renamed from: l  reason: collision with root package name */
    private float f70431l;

    /* renamed from: m  reason: collision with root package name */
    private int f70432m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f70433n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f70434o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public float f70435p;

    /* renamed from: q  reason: collision with root package name */
    private float f70436q;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView$AutoScrollRunnable;", "Ljava/lang/Runnable;", "nativeCardPageView", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;", "<init>", "(Lcom/transsion/wrapperad/view/cardpage/NativeCardPageView;)V", "nativeCardPageViewRef", "Ljava/lang/ref/WeakReference;", "run", "", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private static final class AutoScrollRunnable implements Runnable {
        private final WeakReference<NativeCardPageView> nativeCardPageViewRef;

        public AutoScrollRunnable(NativeCardPageView nativeCardPageView) {
            Intrinsics.h(nativeCardPageView, "nativeCardPageView");
            this.nativeCardPageViewRef = new WeakReference<>(nativeCardPageView);
        }

        public void run() {
            NativeCardPageView nativeCardPageView = this.nativeCardPageViewRef.get();
            if (nativeCardPageView != null && nativeCardPageView.f70426g.get()) {
                ViewPager2 access$getViewPager2$p = nativeCardPageView.f70423d;
                ViewPager2 viewPager2 = null;
                if (access$getViewPager2$p == null) {
                    Intrinsics.z("viewPager2");
                    access$getViewPager2$p = null;
                }
                int currentItem = access$getViewPager2$p.getCurrentItem() + 1;
                ViewPager2 access$getViewPager2$p2 = nativeCardPageView.f70423d;
                if (access$getViewPager2$p2 == null) {
                    Intrinsics.z("viewPager2");
                    access$getViewPager2$p2 = null;
                }
                access$getViewPager2$p2.setCurrentItem(currentItem, true);
                ViewPager2 access$getViewPager2$p3 = nativeCardPageView.f70423d;
                if (access$getViewPager2$p3 == null) {
                    Intrinsics.z("viewPager2");
                } else {
                    viewPager2 = access$getViewPager2$p3;
                }
                viewPager2.postDelayed(this, nativeCardPageView.f70422c);
            }
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NativeCardPageView f70437a;

        b(NativeCardPageView nativeCardPageView) {
            this.f70437a = nativeCardPageView;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            this.f70437a.e(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            this.f70437a.f(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            this.f70437a.g(i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeCardPageView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final int c(int i11) {
        if (this.f70427h.isEmpty()) {
            return 0;
        }
        return i11 % this.f70427h.size();
    }

    private final void d() {
        ViewPager2 viewPager2 = new ViewPager2(getContext());
        this.f70423d = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(y.e() - a0.a(24.0f), -2));
        ViewPager2 viewPager22 = this.f70423d;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = null;
        if (viewPager22 == null) {
            Intrinsics.z("viewPager2");
            viewPager22 = null;
        }
        viewPager22.setClipChildren(false);
        ViewPager2 viewPager23 = this.f70423d;
        if (viewPager23 == null) {
            Intrinsics.z("viewPager2");
            viewPager23 = null;
        }
        viewPager23.setClipToPadding(false);
        ViewPager2 viewPager24 = this.f70423d;
        if (viewPager24 == null) {
            Intrinsics.z("viewPager2");
            viewPager24 = null;
        }
        viewPager24.setOverScrollMode(2);
        ViewPager2 viewPager25 = this.f70423d;
        if (viewPager25 == null) {
            Intrinsics.z("viewPager2");
            viewPager25 = null;
        }
        viewPager25.setOrientation(0);
        ViewPager2 viewPager26 = this.f70423d;
        if (viewPager26 == null) {
            Intrinsics.z("viewPager2");
            viewPager26 = null;
        }
        viewPager26.setUserInputEnabled(false);
        ViewPager2 viewPager27 = this.f70423d;
        if (viewPager27 == null) {
            Intrinsics.z("viewPager2");
            viewPager27 = null;
        }
        addView(viewPager27);
        this.f70429j = new b(this);
        ViewPager2 viewPager28 = this.f70423d;
        if (viewPager28 == null) {
            Intrinsics.z("viewPager2");
            viewPager28 = null;
        }
        ViewPager2.OnPageChangeCallback onPageChangeCallback2 = this.f70429j;
        if (onPageChangeCallback2 == null) {
            Intrinsics.z("pageChangeCallback");
        } else {
            onPageChangeCallback = onPageChangeCallback2;
        }
        viewPager28.registerOnPageChangeCallback(onPageChangeCallback);
    }

    /* access modifiers changed from: private */
    public final void e(int i11) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f70428i;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i11);
        }
        if (i11 == 0) {
            this.f70432m = 0;
            ViewPager2 viewPager2 = null;
            if (this.f70430k) {
                ViewPager2 viewPager22 = this.f70423d;
                if (viewPager22 == null) {
                    Intrinsics.z("viewPager2");
                    viewPager22 = null;
                }
                if (viewPager22.getCurrentItem() == this.f70433n) {
                    h();
                } else if (this.f70434o) {
                    ViewPager2 viewPager23 = this.f70423d;
                    if (viewPager23 == null) {
                        Intrinsics.z("viewPager2");
                        viewPager23 = null;
                    }
                    if (viewPager23.getCurrentItem() < this.f70433n) {
                        ViewPager2 viewPager24 = this.f70423d;
                        if (viewPager24 == null) {
                            Intrinsics.z("viewPager2");
                            viewPager24 = null;
                        }
                        viewPager24.setCurrentItem(this.f70433n, false);
                        h();
                    }
                }
            }
            ViewPager2 viewPager25 = this.f70423d;
            if (viewPager25 == null) {
                Intrinsics.z("viewPager2");
            } else {
                viewPager2 = viewPager25;
            }
            this.f70433n = viewPager2.getCurrentItem();
            this.f70430k = false;
        } else if (i11 == 1) {
            this.f70430k = true;
        }
    }

    /* JADX WARNING: type inference failed for: r5v3, types: [androidx.recyclerview.widget.RecyclerView$b0] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(int r4, float r5, int r6) {
        /*
            r3 = this;
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r0 = r3.f70428i
            if (r0 == 0) goto L_0x0007
            r0.onPageScrolled(r4, r5, r6)
        L_0x0007:
            androidx.viewpager2.widget.ViewPager2 r0 = r3.f70423d
            r1 = 0
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = "viewPager2"
            kotlin.jvm.internal.Intrinsics.z(r0)
            r0 = r1
        L_0x0012:
            r2 = 0
            android.view.View r0 = r0.getChildAt(r2)
            boolean r2 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r2 == 0) goto L_0x001e
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            if (r0 == 0) goto L_0x004f
            float r2 = r3.f70436q
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x004f
            int r5 = r3.f70432m
            if (r5 != 0) goto L_0x004f
            int r4 = r4 + 1
            androidx.recyclerview.widget.RecyclerView$b0 r5 = r0.findViewHolderForAdapterPosition(r4)
            boolean r0 = r5 instanceof com.transsion.wrapperad.view.cardpage.e.a
            if (r0 == 0) goto L_0x0038
            r1 = r5
            com.transsion.wrapperad.view.cardpage.e$a r1 = (com.transsion.wrapperad.view.cardpage.e.a) r1
        L_0x0038:
            if (r1 == 0) goto L_0x004d
            int r4 = r3.c(r4)
            java.util.List r5 = r3.f70427h
            java.lang.Object r4 = r5.get(r4)
            com.transsion.wrapperad.view.cardpage.f r4 = (com.transsion.wrapperad.view.cardpage.f) r4
            java.lang.Object r4 = r1.f(r4)
            kotlin.Result.m0boximpl(r4)
        L_0x004d:
            r3.f70432m = r6
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.cardpage.NativeCardPageView.f(int, float, int):void");
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [androidx.recyclerview.widget.RecyclerView$b0] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(int r5) {
        /*
            r4 = this;
            int r0 = r4.c(r5)
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r1 = r4.f70428i
            if (r1 == 0) goto L_0x000b
            r1.onPageSelected(r0)
        L_0x000b:
            androidx.viewpager2.widget.ViewPager2 r1 = r4.f70423d
            r2 = 0
            if (r1 != 0) goto L_0x0016
            java.lang.String r1 = "viewPager2"
            kotlin.jvm.internal.Intrinsics.z(r1)
            r1 = r2
        L_0x0016:
            r3 = 0
            android.view.View r1 = r1.getChildAt(r3)
            boolean r3 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r3 == 0) goto L_0x0022
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            goto L_0x0023
        L_0x0022:
            r1 = r2
        L_0x0023:
            if (r1 == 0) goto L_0x0047
            androidx.recyclerview.widget.RecyclerView$b0 r5 = r1.findViewHolderForAdapterPosition(r5)
            boolean r1 = r5 instanceof com.transsion.wrapperad.view.cardpage.e.a
            if (r1 == 0) goto L_0x0030
            r2 = r5
            com.transsion.wrapperad.view.cardpage.e$a r2 = (com.transsion.wrapperad.view.cardpage.e.a) r2
        L_0x0030:
            if (r2 == 0) goto L_0x0047
            android.widget.FrameLayout r5 = r2.g()
            int r5 = r5.getChildCount()
            if (r5 > 0) goto L_0x0047
            java.util.List r5 = r4.f70427h
            java.lang.Object r5 = r5.get(r0)
            com.transsion.wrapperad.view.cardpage.f r5 = (com.transsion.wrapperad.view.cardpage.f) r5
            r2.f(r5)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.cardpage.NativeCardPageView.g(int):void");
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.recyclerview.widget.RecyclerView$b0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void h() {
        /*
            r4 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r4.f70423d
            java.lang.String r1 = "viewPager2"
            r2 = 0
            if (r0 != 0) goto L_0x000b
            kotlin.jvm.internal.Intrinsics.z(r1)
            r0 = r2
        L_0x000b:
            int r0 = r0.getCurrentItem()
            int r0 = r0 + 1
            androidx.viewpager2.widget.ViewPager2 r3 = r4.f70423d
            if (r3 != 0) goto L_0x0019
            kotlin.jvm.internal.Intrinsics.z(r1)
            r3 = r2
        L_0x0019:
            r1 = 0
            android.view.View r1 = r3.getChildAt(r1)
            boolean r3 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r3 == 0) goto L_0x0025
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            goto L_0x0026
        L_0x0025:
            r1 = r2
        L_0x0026:
            if (r1 == 0) goto L_0x003e
            androidx.recyclerview.widget.RecyclerView$b0 r0 = r1.findViewHolderForAdapterPosition(r0)
            boolean r1 = r0 instanceof com.transsion.wrapperad.view.cardpage.e.a
            if (r1 == 0) goto L_0x0033
            r2 = r0
            com.transsion.wrapperad.view.cardpage.e$a r2 = (com.transsion.wrapperad.view.cardpage.e.a) r2
        L_0x0033:
            if (r2 == 0) goto L_0x003e
            android.widget.FrameLayout r0 = r2.g()
            if (r0 == 0) goto L_0x003e
            r0.removeAllViews()
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.cardpage.NativeCardPageView.h():void");
    }

    private final void i() {
        ViewPager2 viewPager2 = this.f70423d;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        viewPager2.post(new h(this));
    }

    private final CompositePageTransformer j() {
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer(10));
        compositePageTransformer.addTransformer(new g(this));
        return compositePageTransformer;
    }

    /* access modifiers changed from: private */
    public static final void k(NativeCardPageView nativeCardPageView, View view, float f11) {
        Intrinsics.h(view, "page");
        if (f11 > 0.0f) {
            float f12 = (float) 1;
            float f13 = f12 - (nativeCardPageView.f70431l * f11);
            float f14 = (((float) nativeCardPageView.f70420a) * (f12 - f13)) / ((float) 2);
            view.setScaleX(f13);
            view.setScaleY(f13);
            view.setTranslationX((((float) (-view.getWidth())) * f11) + f14 + (((float) nativeCardPageView.f70421b) * f11));
            view.setTranslationZ(-f11);
            return;
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationZ(0.0f);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setupTouchEventListener$lambda$5(com.transsion.wrapperad.view.cardpage.NativeCardPageView r3) {
        /*
            com.transsion.wrapperad.view.cardpage.NativeCardPageView$c r0 = new com.transsion.wrapperad.view.cardpage.NativeCardPageView$c
            r0.<init>(r3)
            androidx.viewpager2.widget.ViewPager2 r3 = r3.f70423d
            r1 = 0
            if (r3 != 0) goto L_0x0010
            java.lang.String r3 = "viewPager2"
            kotlin.jvm.internal.Intrinsics.z(r3)
            r3 = r1
        L_0x0010:
            r2 = 0
            android.view.View r3 = r3.getChildAt(r2)
            boolean r2 = r3 instanceof androidx.recyclerview.widget.RecyclerView
            if (r2 == 0) goto L_0x001c
            r1 = r3
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
        L_0x001c:
            if (r1 == 0) goto L_0x0021
            r1.removeOnItemTouchListener(r0)
        L_0x0021:
            if (r1 == 0) goto L_0x0026
            r1.addOnItemTouchListener(r0)
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.cardpage.NativeCardPageView.setupTouchEventListener$lambda$5(com.transsion.wrapperad.view.cardpage.NativeCardPageView):void");
    }

    public final NativeCardPageView destroy() {
        ViewGroup viewGroup;
        pauseAutoScroll();
        ViewPager2 viewPager2 = this.f70423d;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f70429j;
        if (onPageChangeCallback == null) {
            Intrinsics.z("pageChangeCallback");
            onPageChangeCallback = null;
        }
        viewPager2.unregisterOnPageChangeCallback(onPageChangeCallback);
        ViewPager2 viewPager22 = this.f70423d;
        if (viewPager22 == null) {
            Intrinsics.z("viewPager2");
            viewPager22 = null;
        }
        viewPager22.setAdapter((RecyclerView.Adapter) null);
        this.f70428i = null;
        for (f fVar : this.f70427h) {
            ViewParent parent = fVar.d().getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(fVar.d());
            }
            fVar.g((NativeCardPageAdHelper) null);
        }
        this.f70427h = CollectionsKt.l();
        removeAllViews();
        return this;
    }

    public final int getContentWidth() {
        return this.f70420a;
    }

    public final int getStackOffset() {
        return this.f70421b;
    }

    public final ViewPager2 getViewPager() {
        ViewPager2 viewPager2 = this.f70423d;
        if (viewPager2 != null) {
            return viewPager2;
        }
        Intrinsics.z("viewPager2");
        return null;
    }

    public final NativeCardPageView pauseAutoScroll() {
        if (!this.f70426g.get()) {
            return this;
        }
        this.f70426g.set(false);
        AutoScrollRunnable autoScrollRunnable = this.f70425f;
        if (autoScrollRunnable != null) {
            ViewPager2 viewPager2 = this.f70423d;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            viewPager2.removeCallbacks(autoScrollRunnable);
        }
        return this;
    }

    public final void setContentWidth(int i11) {
        this.f70420a = i11;
    }

    public final NativeCardPageView setDisableRightSwipe(boolean z10) {
        this.f70434o = z10;
        return this;
    }

    public final NativeCardPageView setOnPageChangeListener(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        Intrinsics.h(onPageChangeCallback, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70428i = onPageChangeCallback;
        return this;
    }

    public final NativeCardPageView setPageData(List<f> list) {
        boolean z10;
        int i11;
        Intrinsics.h(list, "data");
        this.f70427h = list;
        ViewPager2 viewPager2 = this.f70423d;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        this.f70420a = viewPager2.getMeasuredWidth() - ((this.f70421b + 5) * (this.f70427h.size() - 1));
        ViewPager2 viewPager23 = this.f70423d;
        if (viewPager23 == null) {
            Intrinsics.z("viewPager2");
            viewPager23 = null;
        }
        viewPager23.setPageTransformer(j());
        this.f70424e = new e(this.f70427h, this.f70420a);
        ViewPager2 viewPager24 = this.f70423d;
        if (viewPager24 == null) {
            Intrinsics.z("viewPager2");
            viewPager24 = null;
        }
        e eVar = this.f70424e;
        if (eVar == null) {
            Intrinsics.z("pageAdapter");
            eVar = null;
        }
        viewPager24.setAdapter(eVar);
        ViewPager2 viewPager25 = this.f70423d;
        if (viewPager25 == null) {
            Intrinsics.z("viewPager2");
            viewPager25 = null;
        }
        if (list.size() > 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        viewPager25.setUserInputEnabled(z10);
        ViewPager2 viewPager26 = this.f70423d;
        if (viewPager26 == null) {
            Intrinsics.z("viewPager2");
            viewPager26 = null;
        }
        ViewPager2 viewPager27 = this.f70423d;
        if (viewPager27 == null) {
            Intrinsics.z("viewPager2");
        } else {
            viewPager22 = viewPager27;
        }
        if (viewPager22.isUserInputEnabled()) {
            i11 = RangesKt.i(list.size() - 1, 2);
        } else {
            i11 = -1;
        }
        viewPager26.setOffscreenPageLimit(i11);
        startAutoScroll();
        return this;
    }

    public final NativeCardPageView setScrollInterval(long j11) {
        this.f70422c = j11;
        if (this.f70426g.get()) {
            pauseAutoScroll();
            startAutoScroll();
        }
        return this;
    }

    public final void setStackOffset(int i11) {
        this.f70421b = i11;
    }

    public final NativeCardPageView startAutoScroll() {
        ViewPager2 viewPager2 = this.f70423d;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        if (viewPager2.isUserInputEnabled() && !this.f70426g.get()) {
            this.f70426g.set(true);
            this.f70425f = new AutoScrollRunnable(this);
            ViewPager2 viewPager23 = this.f70423d;
            if (viewPager23 == null) {
                Intrinsics.z("viewPager2");
            } else {
                viewPager22 = viewPager23;
            }
            AutoScrollRunnable autoScrollRunnable = this.f70425f;
            Intrinsics.e(autoScrollRunnable);
            viewPager22.postDelayed(autoScrollRunnable, this.f70422c);
        }
        return this;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeCardPageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NativeCardPageView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeCardPageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f70421b = a0.a(12.0f);
        this.f70422c = 30000;
        this.f70426g = new AtomicBoolean(false);
        this.f70427h = CollectionsKt.l();
        this.f70431l = 0.1f;
        this.f70434o = true;
        this.f70435p = 10.0f;
        this.f70436q = 0.05f;
        d();
        i();
    }

    /* compiled from: source */
    public static final class c implements RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        private float f70438a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f70439b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ NativeCardPageView f70440c;

        c(NativeCardPageView nativeCardPageView) {
            this.f70440c = nativeCardPageView;
        }

        /* access modifiers changed from: private */
        public static final void e(NativeCardPageView nativeCardPageView) {
            ViewPager2 access$getViewPager2$p = nativeCardPageView.f70423d;
            if (access$getViewPager2$p == null) {
                Intrinsics.z("viewPager2");
                access$getViewPager2$p = null;
            }
            access$getViewPager2$p.setCurrentItem(nativeCardPageView.f70433n, false);
        }

        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            Intrinsics.h(recyclerView, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
            Intrinsics.h(motionEvent, "e");
            if (this.f70439b) {
                int action = motionEvent.getAction();
                if (action == 1 || action == 3) {
                    recyclerView.post(new i(this.f70440c));
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
            if (r4 != 3) goto L_0x005f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean b(androidx.recyclerview.widget.RecyclerView r4, android.view.MotionEvent r5) {
            /*
                r3 = this;
                java.lang.String r0 = "rv"
                kotlin.jvm.internal.Intrinsics.h(r4, r0)
                java.lang.String r4 = "e"
                kotlin.jvm.internal.Intrinsics.h(r5, r4)
                com.transsion.wrapperad.view.cardpage.NativeCardPageView r4 = r3.f70440c
                androidx.viewpager2.widget.ViewPager2 r4 = r4.f70423d
                if (r4 != 0) goto L_0x0018
                java.lang.String r4 = "viewPager2"
                kotlin.jvm.internal.Intrinsics.z(r4)
                r4 = 0
            L_0x0018:
                boolean r4 = r4.isUserInputEnabled()
                r0 = 0
                if (r4 != 0) goto L_0x0020
                return r0
            L_0x0020:
                int r4 = r5.getAction()
                if (r4 == 0) goto L_0x0052
                r1 = 1
                if (r4 == r1) goto L_0x004c
                r2 = 2
                if (r4 == r2) goto L_0x0030
                r5 = 3
                if (r4 == r5) goto L_0x004c
                goto L_0x005f
            L_0x0030:
                float r4 = r5.getX()
                float r5 = r3.f70438a
                float r4 = r4 - r5
                com.transsion.wrapperad.view.cardpage.NativeCardPageView r5 = r3.f70440c
                boolean r5 = r5.f70434o
                if (r5 == 0) goto L_0x005f
                com.transsion.wrapperad.view.cardpage.NativeCardPageView r5 = r3.f70440c
                float r5 = r5.f70435p
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 <= 0) goto L_0x005f
                r3.f70439b = r1
                return r1
            L_0x004c:
                com.transsion.wrapperad.view.cardpage.NativeCardPageView r4 = r3.f70440c
                r4.startAutoScroll()
                goto L_0x005f
            L_0x0052:
                com.transsion.wrapperad.view.cardpage.NativeCardPageView r4 = r3.f70440c
                r4.pauseAutoScroll()
                float r4 = r5.getX()
                r3.f70438a = r4
                r3.f70439b = r0
            L_0x005f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.cardpage.NativeCardPageView.c.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
        }

        public void c(boolean z10) {
        }
    }
}
