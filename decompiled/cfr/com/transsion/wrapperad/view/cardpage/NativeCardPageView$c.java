/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$q;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsion.wrapperad.view.cardpage.i;
import kotlin.jvm.internal.Intrinsics;

public final class NativeCardPageView$c
implements RecyclerView$q {
    private float a;
    private boolean b;
    final /* synthetic */ NativeCardPageView c;

    NativeCardPageView$c(NativeCardPageView nativeCardPageView) {
        this.c = nativeCardPageView;
    }

    public static /* synthetic */ void d(NativeCardPageView nativeCardPageView) {
        NativeCardPageView$c.e(nativeCardPageView);
    }

    private static final void e(NativeCardPageView nativeCardPageView) {
        ViewPager2 viewPager2 = NativeCardPageView.access$getViewPager2$p(nativeCardPageView);
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        int n8 = NativeCardPageView.access$getLastPosition$p(nativeCardPageView);
        viewPager2.setCurrentItem(n8, false);
    }

    public void a(RecyclerView recyclerView, MotionEvent object) {
        int n8;
        Intrinsics.h(recyclerView, "rv");
        Object object2 = "e";
        Intrinsics.h(object, (String)object2);
        int n9 = this.b;
        if (n9 != 0 && ((n8 = ((MotionEvent)object).getAction()) == (n9 = 1) || n8 == (n9 = 3))) {
            object = this.c;
            object2 = new i((NativeCardPageView)object);
            recyclerView.post((Runnable)object2);
        }
    }

    public boolean b(RecyclerView viewGroup, MotionEvent object) {
        block6: {
            float f9;
            block3: {
                block4: {
                    float f10;
                    float f11;
                    int n8;
                    block5: {
                        String string2 = "rv";
                        Intrinsics.h(viewGroup, string2);
                        Intrinsics.h(object, "e");
                        viewGroup = NativeCardPageView.access$getViewPager2$p(this.c);
                        if (viewGroup == null) {
                            Intrinsics.z("viewPager2");
                            boolean n9 = false;
                            f9 = 0.0f;
                            viewGroup = null;
                        }
                        boolean bl = ((ViewPager2)viewGroup).isUserInputEnabled();
                        string2 = null;
                        if (!bl) {
                            return false;
                        }
                        int n9 = ((MotionEvent)object).getAction();
                        if (!n9) break block3;
                        n8 = 1;
                        if (n9 == n8) break block4;
                        int n10 = 2;
                        if (n9 == n10) break block5;
                        int n11 = 3;
                        float f12 = 4.2E-45f;
                        if (n9 == n11) break block4;
                        break block6;
                    }
                    f9 = ((MotionEvent)object).getX();
                    float f13 = this.a;
                    f9 -= f13;
                    object = this.c;
                    boolean bl = NativeCardPageView.access$getDisableRightSwipe$p((NativeCardPageView)object);
                    if (bl && (f11 = (f10 = f9 - (f13 = NativeCardPageView.access$getDisableRightSwipeThreshold$p((NativeCardPageView)(object = this.c)))) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) > 0) {
                        this.b = n8;
                        return n8 != 0;
                    }
                    break block6;
                }
                viewGroup = this.c;
                ((NativeCardPageView)viewGroup).startAutoScroll();
                break block6;
            }
            viewGroup = this.c;
            ((NativeCardPageView)viewGroup).pauseAutoScroll();
            this.a = f9 = ((MotionEvent)object).getX();
            this.b = false;
        }
        return false;
    }

    public void c(boolean bl) {
    }
}

