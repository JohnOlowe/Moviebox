/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.subtitle.VideoSubtitleControl;
import eu.a;
import i5.b;

public final class e
implements b {
    public final /* synthetic */ VideoSubtitleControl a;
    public final /* synthetic */ SimpleSubtitleView b;
    public final /* synthetic */ a c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ SimpleSubtitleView e;

    public /* synthetic */ e(VideoSubtitleControl videoSubtitleControl, SimpleSubtitleView simpleSubtitleView, a a9, boolean bl, SimpleSubtitleView simpleSubtitleView2) {
        this.a = videoSubtitleControl;
        this.b = simpleSubtitleView;
        this.c = a9;
        this.d = bl;
        this.e = simpleSubtitleView2;
    }

    public final void a(boolean bl) {
        VideoSubtitleControl videoSubtitleControl = this.a;
        SimpleSubtitleView simpleSubtitleView = this.b;
        a a9 = this.c;
        boolean bl2 = this.d;
        SimpleSubtitleView simpleSubtitleView2 = this.e;
        VideoSubtitleControl.c(videoSubtitleControl, simpleSubtitleView, a9, bl2, simpleSubtitleView2, bl);
    }
}

