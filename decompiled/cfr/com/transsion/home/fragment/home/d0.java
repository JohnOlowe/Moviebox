/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.View;
import android.widget.ViewSwitcher;
import com.transsion.home.fragment.home.HomeSearchViewManager;

public final class d0
implements ViewSwitcher.ViewFactory {
    public final /* synthetic */ HomeSearchViewManager a;

    public /* synthetic */ d0(HomeSearchViewManager homeSearchViewManager) {
        this.a = homeSearchViewManager;
    }

    public final View makeView() {
        return HomeSearchViewManager.d(this.a);
    }
}

