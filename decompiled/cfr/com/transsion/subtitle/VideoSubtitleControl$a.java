/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.subtitle.VideoSubtitleControl;
import i5.a;

public final class VideoSubtitleControl$a
implements a {
    final /* synthetic */ VideoSubtitleControl a;

    VideoSubtitleControl$a(VideoSubtitleControl videoSubtitleControl) {
        this.a = videoSubtitleControl;
    }

    public long getCurrentPosition() {
        return VideoSubtitleControl.g(this.a);
    }

    public Float getSpeed() {
        return Float.valueOf(VideoSubtitleControl.o(this.a));
    }

    public boolean isPlaying() {
        return this.a.L();
    }
}

