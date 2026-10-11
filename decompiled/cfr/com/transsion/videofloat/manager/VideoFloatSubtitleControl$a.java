/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.VideoFloatSubtitleControl;
import i5.a;

public final class VideoFloatSubtitleControl$a
implements a {
    final /* synthetic */ VideoFloatSubtitleControl a;

    VideoFloatSubtitleControl$a(VideoFloatSubtitleControl videoFloatSubtitleControl) {
        this.a = videoFloatSubtitleControl;
    }

    public long getCurrentPosition() {
        return this.a.k();
    }

    public Float getSpeed() {
        return Float.valueOf(this.a.m());
    }

    public boolean isPlaying() {
        return this.a.p();
    }
}

