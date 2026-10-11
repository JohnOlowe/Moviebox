/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.ui.LongVodPlayerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class LongVodPlayerView$screenHelper$2$2
extends FunctionReferenceImpl
implements Function1 {
    LongVodPlayerView$screenHelper$2$2(Object object) {
        super(1, object, LongVodPlayerView.class, "autoScreenRotation", "autoScreenRotation(Z)V", 0);
    }

    public final void invoke(boolean bl) {
        LongVodPlayerView.access$autoScreenRotation((LongVodPlayerView)this.receiver, bl);
    }
}

