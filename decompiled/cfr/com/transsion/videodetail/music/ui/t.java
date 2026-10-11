/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ MusicDetailFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ t(MusicDetailFragment musicDetailFragment, Subject subject) {
        this.a = musicDetailFragment;
        this.b = subject;
    }

    public final Object invoke(Object object) {
        MusicDetailFragment musicDetailFragment = this.a;
        Subject subject = this.b;
        object = (String)object;
        return MusicDetailFragment.y0(musicDetailFragment, subject, (String)object);
    }
}

