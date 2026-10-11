/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.HomePreferencesConfig;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ e a;
    public final /* synthetic */ HomePreferencesConfig b;

    public /* synthetic */ c(e e9, HomePreferencesConfig homePreferencesConfig) {
        this.a = e9;
        this.b = homePreferencesConfig;
    }

    public final void onClick(View view) {
        e e9 = this.a;
        HomePreferencesConfig homePreferencesConfig = this.b;
        e.z(e9, homePreferencesConfig, view);
    }
}

