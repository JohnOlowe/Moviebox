/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView$AutoScrollRunnable;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView$a;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView$b;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView$c;
import com.transsion.wrapperad.view.cardpage.e;
import com.transsion.wrapperad.view.cardpage.e$a;
import com.transsion.wrapperad.view.cardpage.f;
import com.transsion.wrapperad.view.cardpage.g;
import com.transsion.wrapperad.view.cardpage.h;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class NativeCardPageView
extends FrameLayout {
    public static final NativeCardPageView$a Companion;
    public static final float STACK_OFFSET = 12.0f;
    private int a;
    private int b;
    private long c;
    private ViewPager2 d;
    private e e;
    private NativeCardPageView$AutoScrollRunnable f;
    private AtomicBoolean g;
    private List h;
    private ViewPager2$OnPageChangeCallback i;
    private ViewPager2$OnPageChangeCallback j;
    private boolean k;
    private float l;
    private int m;
    private int n;
    private boolean o;
    private float p;
    private float q;

    static {
        NativeCardPageView$a nativeCardPageView$a;
        Companion = nativeCardPageView$a = new NativeCardPageView$a(null);
    }

    public NativeCardPageView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public NativeCardPageView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public NativeCardPageView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = n9 = a0.a(12.0f);
        this.c = 30000L;
        this.g = object = new AtomicBoolean(false);
        this.h = object = CollectionsKt.l();
        this.l = 0.1f;
        this.o = true;
        this.p = 10.0f;
        this.q = 0.05f;
        this.d();
        this.i();
    }

    public /* synthetic */ NativeCardPageView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(NativeCardPageView nativeCardPageView, View view, float f9) {
        NativeCardPageView.k(nativeCardPageView, view, f9);
    }

    public static final /* synthetic */ boolean access$getDisableRightSwipe$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.o;
    }

    public static final /* synthetic */ float access$getDisableRightSwipeThreshold$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.p;
    }

    public static final /* synthetic */ int access$getLastPosition$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.n;
    }

    public static final /* synthetic */ long access$getScrollInterval$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.c;
    }

    public static final /* synthetic */ ViewPager2 access$getViewPager2$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.d;
    }

    public static final /* synthetic */ AtomicBoolean access$isAutoScrolling$p(NativeCardPageView nativeCardPageView) {
        return nativeCardPageView.g;
    }

    public static final /* synthetic */ void access$pageScrollStateChanged(NativeCardPageView nativeCardPageView, int n8) {
        nativeCardPageView.e(n8);
    }

    public static final /* synthetic */ void access$pageScrolled(NativeCardPageView nativeCardPageView, int n8, float f9, int n9) {
        nativeCardPageView.f(n8, f9, n9);
    }

    public static final /* synthetic */ void access$pageSelected(NativeCardPageView nativeCardPageView, int n8) {
        nativeCardPageView.g(n8);
    }

    public static /* synthetic */ void b(NativeCardPageView nativeCardPageView) {
        NativeCardPageView.setupTouchEventListener$lambda$5(nativeCardPageView);
    }

    private final int c(int n8) {
        List list2 = this.h;
        int n9 = list2.isEmpty();
        if (n9 != 0) {
            return 0;
        }
        n9 = this.h.size();
        return n8 % n9;
    }

    private final void d() {
        Object object = this.getContext();
        Object object2 = new ViewPager2((Context)object);
        this.d = object2;
        int n8 = y.e();
        int n9 = a0.a(24.0f);
        n8 -= n9;
        n9 = -2;
        object = new FrameLayout.LayoutParams(n8, n9);
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        object2 = this.d;
        object = "viewPager2";
        n8 = 0;
        Object object3 = null;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        n9 = 0;
        ((ViewGroup)object2).setClipChildren(false);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        ((ViewGroup)object2).setClipToPadding(false);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        int n10 = 2;
        ((View)object2).setOverScrollMode(n10);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        ((ViewPager2)object2).setOrientation(0);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        ((ViewPager2)object2).setUserInputEnabled(false);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        this.addView((View)object2);
        this.j = object2 = new NativeCardPageView$b(this);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        if ((object = this.j) == null) {
            object = "pageChangeCallback";
            Intrinsics.z((String)object);
        } else {
            object3 = object;
        }
        ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object3);
    }

    private final void e(int n8) {
        Object object = this.i;
        if (object != null) {
            ((ViewPager2$OnPageChangeCallback)object).onPageScrollStateChanged(n8);
        }
        if (n8 != 0) {
            int n9 = 1;
            if (n8 == n9) {
                this.k = n9;
            }
        } else {
            n8 = 0;
            this.m = 0;
            int n10 = this.k;
            Object object2 = null;
            String string2 = "viewPager2";
            if (n10 != 0) {
                int n11;
                object = this.d;
                if (object == null) {
                    Intrinsics.z(string2);
                    n10 = 0;
                    object = null;
                }
                if ((n10 = ((ViewPager2)object).getCurrentItem()) == (n11 = this.n)) {
                    this.h();
                } else {
                    n10 = this.o ? 1 : 0;
                    if (n10 != 0) {
                        object = this.d;
                        if (object == null) {
                            Intrinsics.z(string2);
                            n10 = 0;
                            object = null;
                        }
                        if ((n10 = ((ViewPager2)object).getCurrentItem()) < (n11 = this.n)) {
                            object = this.d;
                            if (object == null) {
                                Intrinsics.z(string2);
                                n10 = 0;
                                object = null;
                            }
                            n11 = this.n;
                            ((ViewPager2)object).setCurrentItem(n11, false);
                            this.h();
                        }
                    }
                }
            }
            if ((object = this.d) == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            this.n = n10 = ((ViewPager2)object2).getCurrentItem();
            this.k = false;
        }
    }

    private final void f(int n8, float f9, int n9) {
        float f10;
        float f11;
        boolean bl;
        Object object = this.i;
        if (object != null) {
            ((ViewPager2$OnPageChangeCallback)object).onPageScrolled(n8, f9, n9);
        }
        object = this.d;
        RecyclerView$b0 recyclerView$b0 = null;
        if (object == null) {
            Intrinsics.z("viewPager2");
            bl = false;
            object = null;
        }
        float f12 = 0.0f;
        boolean bl2 = (object = ((ViewGroup)object).getChildAt(0)) instanceof RecyclerView;
        if (bl2) {
            object = (RecyclerView)object;
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (f11 = (f10 = f9 - (f12 = this.q)) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) > 0 && (f11 = (float)this.m) == false) {
            Object object2;
            if (bl = (object2 = ((RecyclerView)object).findViewHolderForAdapterPosition(++n8)) instanceof e$a) {
                recyclerView$b0 = object2;
                recyclerView$b0 = (e$a)object2;
            }
            if (recyclerView$b0 != null) {
                n8 = this.c(n8);
                object2 = this.h;
                Object object3 = (f)object2.get(n8);
                object3 = ((e$a)recyclerView$b0).f((f)object3);
                Result.box-impl(object3);
            }
            this.m = n9;
        }
    }

    private final void g(int n8) {
        boolean bl;
        boolean bl2;
        int n9 = this.c(n8);
        Object object = this.i;
        if (object != null) {
            ((ViewPager2$OnPageChangeCallback)object).onPageSelected(n9);
        }
        object = this.d;
        RecyclerView$b0 recyclerView$b0 = null;
        if (object == null) {
            Intrinsics.z("viewPager2");
            bl2 = false;
            object = null;
        }
        if (bl = (object = ((ViewGroup)object).getChildAt(0)) instanceof RecyclerView) {
            object = (RecyclerView)object;
        } else {
            bl2 = false;
            object = null;
        }
        if (object != null) {
            Object object2 = ((RecyclerView)object).findViewHolderForAdapterPosition(n8);
            bl2 = object2 instanceof e$a;
            if (bl2) {
                recyclerView$b0 = object2;
                recyclerView$b0 = (e$a)object2;
            }
            if (recyclerView$b0 != null && (n8 = ((ViewGroup)(object2 = ((e$a)recyclerView$b0).g())).getChildCount()) <= 0) {
                object2 = (f)this.h.get(n9);
                ((e$a)recyclerView$b0).f((f)object2);
            }
        }
    }

    private final void h() {
        boolean bl;
        int n8;
        Object object = this.d;
        Object object2 = "viewPager2";
        Object object3 = null;
        if (object == null) {
            Intrinsics.z((String)object2);
            n8 = 0;
            object = null;
        }
        n8 = ((ViewPager2)object).getCurrentItem() + 1;
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.z((String)object2);
            bl = false;
            viewPager2 = null;
        }
        boolean bl2 = false;
        object2 = viewPager2.getChildAt(0);
        bl = object2 instanceof RecyclerView;
        if (bl) {
            object2 = (RecyclerView)object2;
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 != null) {
            object = ((RecyclerView)object2).findViewHolderForAdapterPosition(n8);
            bl2 = object instanceof e$a;
            if (bl2) {
                object3 = object;
                object3 = (e$a)object;
            }
            if (object3 != null && (object = ((e$a)object3).g()) != null) {
                ((ViewGroup)object).removeAllViews();
            }
        }
    }

    private final void i() {
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        h h9 = new h(this);
        viewPager2.post(h9);
    }

    private final CompositePageTransformer j() {
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        ViewPager2$PageTransformer viewPager2$PageTransformer = new MarginPageTransformer(10);
        compositePageTransformer.addTransformer(viewPager2$PageTransformer);
        viewPager2$PageTransformer = new g(this);
        compositePageTransformer.addTransformer(viewPager2$PageTransformer);
        return compositePageTransformer;
    }

    private static final void k(NativeCardPageView nativeCardPageView, View view, float f9) {
        Intrinsics.h(view, "page");
        int n8 = 0;
        float f10 = 0.0f;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            f10 = 1.0f;
            float f13 = nativeCardPageView.l * f9;
            f13 = f10 - f13;
            int n9 = nativeCardPageView.a;
            float f14 = n9;
            f14 *= (f10 -= f13);
            f10 = 2;
            f14 /= f10;
            n8 = -view.getWidth();
            f10 = (float)n8 * f9 + f14;
            int n10 = nativeCardPageView.b;
            float f15 = (float)n10 * f9;
            view.setScaleX(f13);
            view.setScaleY(f13);
            view.setTranslationX(f10 += f15);
            f15 = -f9;
            view.setTranslationZ(f15);
        } else {
            int n11 = 1065353216;
            float f16 = 1.0f;
            view.setScaleX(f16);
            view.setScaleY(f16);
            view.setTranslationX(0.0f);
            view.setTranslationZ(0.0f);
        }
    }

    private static final void setupTouchEventListener$lambda$5(NativeCardPageView view) {
        boolean bl;
        NativeCardPageView$c nativeCardPageView$c = new NativeCardPageView$c((NativeCardPageView)view);
        view = ((NativeCardPageView)view).d;
        View view2 = null;
        if (view == null) {
            Intrinsics.z("viewPager2");
            view = null;
        }
        if (bl = (view = ((ViewGroup)view).getChildAt(0)) instanceof RecyclerView) {
            view2 = view;
            view2 = (RecyclerView)view;
        }
        if (view2 != null) {
            ((RecyclerView)view2).removeOnItemTouchListener(nativeCardPageView$c);
        }
        if (view2 != null) {
            ((RecyclerView)view2).addOnItemTouchListener(nativeCardPageView$c);
        }
    }

    public final NativeCardPageView destroy() {
        boolean bl;
        Object object;
        this.pauseAutoScroll();
        Object object2 = this.d;
        Object object3 = "viewPager2";
        if (object2 == null) {
            Intrinsics.z((String)object3);
            object2 = null;
        }
        if ((object = this.j) == null) {
            Intrinsics.z("pageChangeCallback");
            object = null;
        }
        ((ViewPager2)object2).unregisterOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        object2 = this.d;
        if (object2 == null) {
            Intrinsics.z((String)object3);
            object2 = null;
        }
        ((ViewPager2)object2).setAdapter(null);
        this.i = null;
        object2 = ((Iterable)this.h).iterator();
        while (bl = object2.hasNext()) {
            object3 = (f)object2.next();
            object = ((f)object3).d().getParent();
            boolean bl2 = object instanceof ViewGroup;
            object = bl2 ? (ViewGroup)object : null;
            if (object != null) {
                NativeWrapperAdView nativeWrapperAdView = ((f)object3).d();
                ((ViewGroup)object).removeView(nativeWrapperAdView);
            }
            ((f)object3).g(null);
        }
        this.h = object2 = CollectionsKt.l();
        this.removeAllViews();
        return this;
    }

    public final int getContentWidth() {
        return this.a;
    }

    public final int getStackOffset() {
        return this.b;
    }

    public final ViewPager2 getViewPager() {
        ViewPager2 viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        return viewPager2;
    }

    public final NativeCardPageView pauseAutoScroll() {
        Object object = this.g;
        boolean bl = ((AtomicBoolean)object).get();
        if (!bl) {
            return this;
        }
        object = this.g;
        ViewPager2 viewPager2 = null;
        ((AtomicBoolean)object).set(false);
        object = this.f;
        if (object != null) {
            viewPager2 = this.d;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            viewPager2.removeCallbacks((Runnable)object);
        }
        return this;
    }

    public final void setContentWidth(int n8) {
        this.a = n8;
    }

    public final NativeCardPageView setDisableRightSwipe(boolean bl) {
        this.o = bl;
        return this;
    }

    public final NativeCardPageView setOnPageChangeListener(ViewPager2$OnPageChangeCallback viewPager2$OnPageChangeCallback) {
        Intrinsics.h(viewPager2$OnPageChangeCallback, "listener");
        this.i = viewPager2$OnPageChangeCallback;
        return this;
    }

    public final NativeCardPageView setPageData(List list2) {
        int n8;
        int n9;
        Intrinsics.h(list2, "data");
        this.h = list2;
        Object object = this.d;
        String string2 = "viewPager2";
        Object object2 = null;
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        n9 = ((View)object).getMeasuredWidth();
        int n10 = this.b + 5;
        List list3 = this.h;
        int n11 = list3.size();
        int n12 = 1;
        this.a = n9 -= (n10 *= (n11 -= n12));
        object = this.d;
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        Object object3 = this.j();
        ((ViewPager2)object).setPageTransformer((ViewPager2$PageTransformer)object3);
        object3 = this.h;
        n11 = this.a;
        this.e = object = new e((List)object3, n11);
        object = this.d;
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        if ((object3 = this.e) == null) {
            Intrinsics.z("pageAdapter");
            n10 = 0;
            object3 = null;
        }
        ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object3);
        object = this.d;
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        if ((n10 = list2.size()) > n12) {
            n10 = n12;
        } else {
            n10 = 0;
            object3 = null;
        }
        ((ViewPager2)object).setUserInputEnabled(n10 != 0);
        object = this.d;
        if (object == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object = null;
        }
        if ((object3 = this.d) == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object3;
        }
        boolean n13 = ((ViewPager2)object2).isUserInputEnabled();
        if (n13) {
            n8 = list2.size() - n12;
            int n14 = 2;
            n8 = RangesKt.i(n8, n14);
        } else {
            n8 = -1;
        }
        ((ViewPager2)object).setOffscreenPageLimit(n8);
        this.startAutoScroll();
        return this;
    }

    public final NativeCardPageView setScrollInterval(long l8) {
        this.c = l8;
        AtomicBoolean atomicBoolean = this.g;
        boolean bl = atomicBoolean.get();
        if (bl) {
            this.pauseAutoScroll();
            this.startAutoScroll();
        }
        return this;
    }

    public final void setStackOffset(int n8) {
        this.b = n8;
    }

    public final NativeCardPageView startAutoScroll() {
        boolean bl;
        Object object = this.d;
        Object object2 = null;
        String string2 = "viewPager2";
        if (object == null) {
            Intrinsics.z(string2);
            bl = false;
            object = null;
        }
        if ((bl = ((ViewPager2)object).isUserInputEnabled()) && !(bl = ((AtomicBoolean)(object = this.g)).get())) {
            object = this.g;
            boolean bl2 = true;
            ((AtomicBoolean)object).set(bl2);
            this.f = object = new NativeCardPageView$AutoScrollRunnable(this);
            object = this.d;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            object = this.f;
            Intrinsics.e(object);
            long l8 = this.c;
            ((View)object2).postDelayed((Runnable)object, l8);
        }
        return this;
    }
}

