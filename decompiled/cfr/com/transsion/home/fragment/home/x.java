/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.View;
import com.transsion.home.fragment.home.HomeSearchViewManager;

public final class x
implements View.OnClickListener {
    public final /* synthetic */ HomeSearchViewManager a;

    public /* synthetic */ x(HomeSearchViewManager homeSearchViewManager) {
        this.a = homeSearchViewManager;
    }

    public final void onClick(View view) {
        HomeSearchViewManager.c(this.a, view);
    }
}

