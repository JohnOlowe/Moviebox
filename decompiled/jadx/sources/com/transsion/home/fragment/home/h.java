package com.transsion.home.fragment.home;

import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;

/* compiled from: source */
public final /* synthetic */ class h implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HorizontalScrollView f54283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomeFragment f54284b;

    public /* synthetic */ h(HorizontalScrollView horizontalScrollView, HomeFragment homeFragment) {
        this.f54283a = horizontalScrollView;
        this.f54284b = homeFragment;
    }

    public final void onScrollChanged() {
        HomeFragment.m1(this.f54283a, this.f54284b);
    }
}
