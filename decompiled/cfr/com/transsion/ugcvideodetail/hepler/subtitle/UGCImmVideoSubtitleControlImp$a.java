/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import i5.a;

public final class UGCImmVideoSubtitleControlImp$a
implements a {
    final /* synthetic */ UGCImmVideoSubtitleControlImp a;

    UGCImmVideoSubtitleControlImp$a(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        this.a = uGCImmVideoSubtitleControlImp;
    }

    public long getCurrentPosition() {
        return UGCImmVideoSubtitleControlImp.l(this.a);
    }

    public Float getSpeed() {
        return Float.valueOf(UGCImmVideoSubtitleControlImp.m(this.a));
    }

    public boolean isPlaying() {
        return UGCImmVideoSubtitleControlImp.k(this.a);
    }
}

