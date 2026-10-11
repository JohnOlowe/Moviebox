/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.view;

import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.subtitle.view.SubtitleOptionsView;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleOptionsView$c
implements v {
    final /* synthetic */ SubtitleOptionsView a;

    SubtitleOptionsView$c(SubtitleOptionsView subtitleOptionsView) {
        this.a = subtitleOptionsView;
    }

    public void a(SecondariesSeekBar secondariesSeekBar) {
        Intrinsics.h(secondariesSeekBar, "seekBar");
        int n8 = (int)secondariesSeekBar.getProgress();
        SubtitleOptionsView subtitleOptionsView = this.a;
        boolean bl = true;
        SubtitleOptionsView.access$setPosition(subtitleOptionsView, n8, bl, bl);
    }

    public void b(SecondariesSeekBar view, long l8, boolean bl) {
        Intrinsics.h(view, "seekBar");
        view = this.a;
        int n8 = (int)l8;
        SubtitleOptionsView.access$setPosition((SubtitleOptionsView)view, n8, true, false);
    }

    public void c(SecondariesSeekBar secondariesSeekBar) {
        Intrinsics.h(secondariesSeekBar, "seekBar");
    }
}

