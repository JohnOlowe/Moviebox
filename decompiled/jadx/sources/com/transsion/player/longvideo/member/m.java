package com.transsion.player.longvideo.member;

import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ResolutionAdView f57115a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberCheckResult f57116b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ResolutionUnlockFragment f57117c;

    public /* synthetic */ m(ResolutionAdView resolutionAdView, MemberCheckResult memberCheckResult, ResolutionUnlockFragment resolutionUnlockFragment) {
        this.f57115a = resolutionAdView;
        this.f57116b = memberCheckResult;
        this.f57117c = resolutionUnlockFragment;
    }

    public final Object invoke(Object obj) {
        return ResolutionUnlockFragment.m0(this.f57115a, this.f57116b, this.f57117c, ((Boolean) obj).booleanValue());
    }
}
