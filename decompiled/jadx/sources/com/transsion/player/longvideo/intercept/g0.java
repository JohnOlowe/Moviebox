package com.transsion.player.longvideo.intercept;

import android.view.View;
import go.a;

/* compiled from: source */
public final /* synthetic */ class g0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f57023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f57024b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f57025c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57026d;

    public /* synthetic */ g0(String str, String str2, a aVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57023a = str;
        this.f57024b = str2;
        this.f57025c = aVar;
        this.f57026d = playbackInterceptionManager;
    }

    public final void onClick(View view) {
        PlaybackPremiumTipView.j(this.f57023a, this.f57024b, this.f57025c, this.f57026d, view);
    }
}
