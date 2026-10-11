/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.player.longvideo.member.ResolutionUnlockFragment;
import ok.c;
import zm.b;

public final class ResolutionUnlockFragment$typeMember$1$1$2$1$a
implements b {
    final /* synthetic */ ResolutionUnlockFragment a;

    ResolutionUnlockFragment$typeMember$1$1$2$1$a(ResolutionUnlockFragment resolutionUnlockFragment) {
        this.a = resolutionUnlockFragment;
    }

    public void a() {
        c c9 = c.a;
        String string2 = ResolutionUnlockFragment.e0(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> typeMember() --> onFailed() --> \u5f00\u901a\u4f1a\u5458\u5931\u8d25");
        string2 = stringBuilder.toString();
        c9.a(string2);
    }

    public void onSuccess() {
        ResolutionUnlockFragment.f0(this.a);
    }
}

