/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.view.View;
import com.transsion.subtitle.VideoSubtitleControl;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ VideoSubtitleControl a;

    public /* synthetic */ c(VideoSubtitleControl videoSubtitleControl) {
        this.a = videoSubtitleControl;
    }

    public final void onClick(View view) {
        VideoSubtitleControl.b(this.a, view);
    }
}

