/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

final class NativeCardPageView$AutoScrollRunnable
implements Runnable {
    private final WeakReference nativeCardPageViewRef;

    public NativeCardPageView$AutoScrollRunnable(NativeCardPageView nativeCardPageView) {
        WeakReference<NativeCardPageView> weakReference;
        Intrinsics.h(nativeCardPageView, "nativeCardPageView");
        this.nativeCardPageViewRef = weakReference = new WeakReference<NativeCardPageView>(nativeCardPageView);
    }

    public void run() {
        Object object;
        int n8;
        NativeCardPageView nativeCardPageView = (NativeCardPageView)this.nativeCardPageViewRef.get();
        if (nativeCardPageView != null && (n8 = ((AtomicBoolean)(object = NativeCardPageView.access$isAutoScrolling$p(nativeCardPageView))).get()) != 0) {
            object = NativeCardPageView.access$getViewPager2$p(nativeCardPageView);
            Object object2 = null;
            String string2 = "viewPager2";
            if (object == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object = null;
            }
            n8 = ((ViewPager2)object).getCurrentItem();
            int n9 = 1;
            n8 += n9;
            ViewPager2 viewPager2 = NativeCardPageView.access$getViewPager2$p(nativeCardPageView);
            if (viewPager2 == null) {
                Intrinsics.z(string2);
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(n8, n9 != 0);
            object = NativeCardPageView.access$getViewPager2$p(nativeCardPageView);
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            long l8 = NativeCardPageView.access$getScrollInterval$p(nativeCardPageView);
            ((View)object2).postDelayed(this, l8);
        }
    }
}

