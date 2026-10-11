/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ MusicTabLikedFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ l0(MusicTabLikedFragment musicTabLikedFragment, Subject subject) {
        this.a = musicTabLikedFragment;
        this.b = subject;
    }

    public final Object invoke(Object object) {
        MusicTabLikedFragment musicTabLikedFragment = this.a;
        Subject subject = this.b;
        object = (String)object;
        return MusicTabLikedFragment.M0(musicTabLikedFragment, subject, (String)object);
    }
}

