package com.transsion.player.longvideo.intercept;

import android.widget.TextView;
import go.a;

/* compiled from: source */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackPremiumTipView f57017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57018b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f57019c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f57020d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57021e;

    public /* synthetic */ f0(PlaybackPremiumTipView playbackPremiumTipView, a aVar, TextView textView, String str, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57017a = playbackPremiumTipView;
        this.f57018b = aVar;
        this.f57019c = textView;
        this.f57020d = str;
        this.f57021e = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackPremiumTipView.i(this.f57017a, this.f57018b, this.f57019c, this.f57020d, this.f57021e);
    }
}
