package com.transsion.player.longvideo.member;

import android.view.View;
import com.transsion.memberapi.PayModule;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PayModule f57118a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ResolutionUnlockFragment f57119b;

    public /* synthetic */ n(PayModule payModule, ResolutionUnlockFragment resolutionUnlockFragment) {
        this.f57118a = payModule;
        this.f57119b = resolutionUnlockFragment;
    }

    public final void onClick(View view) {
        ResolutionUnlockFragment.s0(this.f57118a, this.f57119b, view);
    }
}
