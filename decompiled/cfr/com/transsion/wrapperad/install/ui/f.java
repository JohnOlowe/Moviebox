/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.view.View;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import com.transsion.wrapperad.install.ui.AppInstalledTipView;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ AppInstalledTipView a;
    public final /* synthetic */ AppChangeInfo b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ f(AppInstalledTipView appInstalledTipView, AppChangeInfo appChangeInfo, Activity activity) {
        this.a = appInstalledTipView;
        this.b = appChangeInfo;
        this.c = activity;
    }

    public final void onClick(View view) {
        AppInstalledTipView appInstalledTipView = this.a;
        AppChangeInfo appChangeInfo = this.b;
        Activity activity = this.c;
        AppInstalledTipView.b(appInstalledTipView, appChangeInfo, activity, view);
    }
}

