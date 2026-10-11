/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.view;

import com.transsion.subtitle.view.SubtitleOptionsView;
import com.warkiz.widget.IndicatorSeekBar;
import com.warkiz.widget.e;
import com.warkiz.widget.f;

public final class SubtitleOptionsView$d
implements e {
    final /* synthetic */ SubtitleOptionsView a;

    SubtitleOptionsView$d(SubtitleOptionsView subtitleOptionsView) {
        this.a = subtitleOptionsView;
    }

    public void a(IndicatorSeekBar indicatorSeekBar) {
    }

    public void b(IndicatorSeekBar indicatorSeekBar) {
        int n8;
        if (indicatorSeekBar != null) {
            n8 = indicatorSeekBar.getProgress();
        } else {
            n8 = 0;
            indicatorSeekBar = null;
        }
        SubtitleOptionsView.access$setBackgroundOpacityStyle(this.a, n8, true);
    }

    public void c(f f9) {
        int n8;
        if (f9 != null) {
            n8 = f9.b;
        } else {
            n8 = 0;
            f9 = null;
        }
        SubtitleOptionsView.access$setBackgroundOpacityStyle(this.a, n8, true);
    }
}

