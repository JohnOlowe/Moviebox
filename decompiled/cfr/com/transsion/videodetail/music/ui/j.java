/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ MusicDetailFragment a;

    public /* synthetic */ j(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
    }

    public final Object invoke(Object object) {
        MusicDetailFragment musicDetailFragment = this.a;
        object = (ResourcesSeasonList)object;
        return MusicDetailFragment.j0(musicDetailFragment, (ResourcesSeasonList)object);
    }
}

