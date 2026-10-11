package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.view.View;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;

/* compiled from: source */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppInstalledTipView f70312a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppChangeInfo f70313b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f70314c;

    public /* synthetic */ f(AppInstalledTipView appInstalledTipView, AppChangeInfo appChangeInfo, Activity activity) {
        this.f70312a = appInstalledTipView;
        this.f70313b = appChangeInfo;
        this.f70314c = activity;
    }

    public final void onClick(View view) {
        AppInstalledTipView.e(this.f70312a, this.f70313b, this.f70314c, view);
    }
}
