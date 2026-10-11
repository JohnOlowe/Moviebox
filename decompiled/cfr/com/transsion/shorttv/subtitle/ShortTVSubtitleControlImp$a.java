/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import i5.a;

public final class ShortTVSubtitleControlImp$a
implements a {
    final /* synthetic */ ShortTVSubtitleControlImp a;

    ShortTVSubtitleControlImp$a(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        this.a = shortTVSubtitleControlImp;
    }

    public long getCurrentPosition() {
        return ShortTVSubtitleControlImp.o(this.a);
    }

    public Float getSpeed() {
        return Float.valueOf(ShortTVSubtitleControlImp.p(this.a));
    }

    public boolean isPlaying() {
        return ShortTVSubtitleControlImp.n(this.a);
    }
}

