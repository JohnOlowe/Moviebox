package com.transsion.player.longvideo.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class LongVodPlayerView$screenHelper$2$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    LongVodPlayerView$screenHelper$2$2(Object obj) {
        super(1, obj, LongVodPlayerView.class, "autoScreenRotation", "autoScreenRotation(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.f74408a;
    }

    public final void invoke(boolean z10) {
        ((LongVodPlayerView) this.receiver).d0(z10);
    }
}
