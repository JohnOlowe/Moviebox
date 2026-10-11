package com.transsion.videodetail.music.ui;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class r implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MusicDetailFragment f69934a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f69935b;

    public /* synthetic */ r(MusicDetailFragment musicDetailFragment, Subject subject) {
        this.f69934a = musicDetailFragment;
        this.f69935b = subject;
    }

    public final void onClick(View view) {
        MusicDetailFragment.o2(this.f69934a, this.f69935b, view);
    }
}
