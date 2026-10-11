/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.view.View;
import com.transsion.memberapi.PayModule;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ PayModule a;
    public final /* synthetic */ ResolutionUnlockFragment b;

    public /* synthetic */ n(PayModule payModule, ResolutionUnlockFragment resolutionUnlockFragment) {
        this.a = payModule;
        this.b = resolutionUnlockFragment;
    }

    public final void onClick(View view) {
        PayModule payModule = this.a;
        ResolutionUnlockFragment resolutionUnlockFragment = this.b;
        ResolutionUnlockFragment.c0(payModule, resolutionUnlockFragment, view);
    }
}

