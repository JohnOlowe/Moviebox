/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import androidx.lifecycle.c0;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.music.ui.MusicDetailFragment;

public final class z
implements c0 {
    public final /* synthetic */ MusicDetailFragment a;

    public /* synthetic */ z(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
    }

    public final void onChanged(Object object) {
        MusicDetailFragment musicDetailFragment = this.a;
        object = (VideoDetailStreamList)object;
        MusicDetailFragment.C0(musicDetailFragment, (VideoDetailStreamList)object);
    }
}

