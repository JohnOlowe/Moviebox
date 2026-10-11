/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.ui.MusicDetailFragment;

public final class q
implements View.OnClickListener {
    public final /* synthetic */ MusicDetailFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ q(MusicDetailFragment musicDetailFragment, Subject subject) {
        this.a = musicDetailFragment;
        this.b = subject;
    }

    public final void onClick(View view) {
        MusicDetailFragment musicDetailFragment = this.a;
        Subject subject = this.b;
        MusicDetailFragment.o0(musicDetailFragment, subject, view);
    }
}

