package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: source */
public final /* synthetic */ class g implements ViewPager2.PageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NativeCardPageView f70456a;

    public /* synthetic */ g(NativeCardPageView nativeCardPageView) {
        this.f70456a = nativeCardPageView;
    }

    public final void transformPage(View view, float f11) {
        NativeCardPageView.k(this.f70456a, view, f11);
    }
}
