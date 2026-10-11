/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.music;

import android.view.View;
import com.transsion.moviedetail.music.MusicTrailerV2Fragment;

public final class MusicTrailerV2Fragment$b
implements View.OnClickListener {
    private long a;
    final /* synthetic */ MusicTrailerV2Fragment b;

    MusicTrailerV2Fragment$b(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        this.b = musicTrailerV2Fragment;
    }

    public void onClick(View object) {
        int n8;
        object = this.b;
        int n9 = MusicTrailerV2Fragment.r0((MusicTrailerV2Fragment)object);
        if (n9 == (n8 = 10)) {
            long l8;
            long l9;
            long l10 = System.currentTimeMillis();
            long l11 = this.a;
            long l12 = 0L;
            long l13 = l11 - l12;
            n9 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (n9 != 0 && (n9 = (int)((l9 = (l11 = l10 - l11) - (l8 = 500L)) == 0L ? 0 : (l9 < 0L ? -1 : 1))) <= 0) {
                this.a = l12;
                object = this.b;
                MusicTrailerV2Fragment.s0((MusicTrailerV2Fragment)object);
            } else {
                this.a = l10;
            }
        } else {
            object = this.b;
            MusicTrailerV2Fragment.t0((MusicTrailerV2Fragment)object);
        }
    }
}

