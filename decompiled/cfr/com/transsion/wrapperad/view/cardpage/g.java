/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;

public final class g
implements ViewPager2$PageTransformer {
    public final /* synthetic */ NativeCardPageView a;

    public /* synthetic */ g(NativeCardPageView nativeCardPageView) {
        this.a = nativeCardPageView;
    }

    public final void transformPage(View view, float f9) {
        NativeCardPageView.a(this.a, view, f9);
    }
}

