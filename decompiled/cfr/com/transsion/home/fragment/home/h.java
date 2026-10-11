/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.transsion.home.fragment.home.HomeFragment;

public final class h
implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ HorizontalScrollView a;
    public final /* synthetic */ HomeFragment b;

    public /* synthetic */ h(HorizontalScrollView horizontalScrollView, HomeFragment homeFragment) {
        this.a = horizontalScrollView;
        this.b = homeFragment;
    }

    public final void onScrollChanged() {
        HorizontalScrollView horizontalScrollView = this.a;
        HomeFragment homeFragment = this.b;
        HomeFragment.d0(horizontalScrollView, homeFragment);
    }
}

