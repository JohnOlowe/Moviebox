package com.transsion.home.fragment.home;

import android.view.View;
import android.widget.ViewSwitcher;

/* compiled from: source */
public final /* synthetic */ class d0 implements ViewSwitcher.ViewFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeSearchViewManager f54278a;

    public /* synthetic */ d0(HomeSearchViewManager homeSearchViewManager) {
        this.f54278a = homeSearchViewManager;
    }

    public final View makeView() {
        return HomeSearchViewManager.B(this.f54278a);
    }
}
