/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.player.longvideo.member.ResolutionUnlockFragment;
import ok.b;
import ok.b$a;

public final class ResolutionUnlockFragment$b
implements b {
    final /* synthetic */ ResolutionUnlockFragment a;

    ResolutionUnlockFragment$b(ResolutionUnlockFragment resolutionUnlockFragment) {
        this.a = resolutionUnlockFragment;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
    }

    public void onSuccess() {
        ResolutionUnlockFragment.f0(this.a);
    }
}

