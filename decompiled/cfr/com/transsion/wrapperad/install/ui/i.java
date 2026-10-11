/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.view.View;
import com.transsion.wrapperad.install.ui.StreamerIconAdView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ StreamerIconAdView a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ i(StreamerIconAdView streamerIconAdView, Activity activity) {
        this.a = streamerIconAdView;
        this.b = activity;
    }

    public final void onClick(View view) {
        StreamerIconAdView streamerIconAdView = this.a;
        Activity activity = this.b;
        StreamerIconAdView.a(streamerIconAdView, activity, view);
    }
}

