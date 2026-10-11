package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StreamerIconAdView f70317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f70318b;

    public /* synthetic */ i(StreamerIconAdView streamerIconAdView, Activity activity) {
        this.f70317a = streamerIconAdView;
        this.f70318b = activity;
    }

    public final void onClick(View view) {
        StreamerIconAdView.k(this.f70317a, this.f70318b, view);
    }
}
