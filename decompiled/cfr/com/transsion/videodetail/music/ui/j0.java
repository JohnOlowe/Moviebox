/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.player.mediasession.MediaItem;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment;
import kotlin.jvm.functions.Function1;

public final class j0
implements Function1 {
    public final /* synthetic */ MusicTabLikedFragment a;
    public final /* synthetic */ MediaItem b;

    public /* synthetic */ j0(MusicTabLikedFragment musicTabLikedFragment, MediaItem mediaItem) {
        this.a = musicTabLikedFragment;
        this.b = mediaItem;
    }

    public final Object invoke(Object object) {
        MusicTabLikedFragment musicTabLikedFragment = this.a;
        MediaItem mediaItem = this.b;
        object = (String)object;
        return MusicTabLikedFragment.R0(musicTabLikedFragment, mediaItem, (String)object);
    }
}

