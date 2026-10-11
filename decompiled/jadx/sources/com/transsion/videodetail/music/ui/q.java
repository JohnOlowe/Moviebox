package com.transsion.videodetail.music.ui;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MusicDetailFragment f69931a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f69932b;

    public /* synthetic */ q(MusicDetailFragment musicDetailFragment, Subject subject) {
        this.f69931a = musicDetailFragment;
        this.f69932b = subject;
    }

    public final void onClick(View view) {
        MusicDetailFragment.n2(this.f69931a, this.f69932b, view);
    }
}
