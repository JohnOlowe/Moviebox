/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.memberapi.MemberCheckResult;
import com.transsion.player.longvideo.member.ResolutionAdView;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ ResolutionAdView a;
    public final /* synthetic */ MemberCheckResult b;
    public final /* synthetic */ ResolutionUnlockFragment c;

    public /* synthetic */ m(ResolutionAdView resolutionAdView, MemberCheckResult memberCheckResult, ResolutionUnlockFragment resolutionUnlockFragment) {
        this.a = resolutionAdView;
        this.b = memberCheckResult;
        this.c = resolutionUnlockFragment;
    }

    public final Object invoke(Object object) {
        ResolutionAdView resolutionAdView = this.a;
        MemberCheckResult memberCheckResult = this.b;
        ResolutionUnlockFragment resolutionUnlockFragment = this.c;
        boolean bl = (Boolean)object;
        return ResolutionUnlockFragment.d0(resolutionAdView, memberCheckResult, resolutionUnlockFragment, bl);
    }
}

