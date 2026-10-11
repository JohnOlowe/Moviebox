package com.transsion.player.longvideo.intercept;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class e0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f57013a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackPremiumTipView f57014b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f57015c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57016d;

    public /* synthetic */ e0(String str, PlaybackPremiumTipView playbackPremiumTipView, String str2, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57013a = str;
        this.f57014b = playbackPremiumTipView;
        this.f57015c = str2;
        this.f57016d = playbackInterceptionManager;
    }

    public final void onClick(View view) {
        PlaybackPremiumTipView.h(this.f57013a, this.f57014b, this.f57015c, this.f57016d, view);
    }
}
