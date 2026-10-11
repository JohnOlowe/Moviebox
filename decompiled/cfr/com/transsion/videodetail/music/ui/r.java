/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.ui.MusicDetailFragment;

public final class r
implements View.OnClickListener {
    public final /* synthetic */ MusicDetailFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ r(MusicDetailFragment musicDetailFragment, Subject subject) {
        this.a = musicDetailFragment;
        this.b = subject;
    }

    public final void onClick(View view) {
        MusicDetailFragment musicDetailFragment = this.a;
        Subject subject = this.b;
        MusicDetailFragment.I0(musicDetailFragment, subject, view);
    }
}

