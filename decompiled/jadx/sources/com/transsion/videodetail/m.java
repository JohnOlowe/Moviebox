package com.transsion.videodetail;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StreamDetailFragment f69825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f69826b;

    public /* synthetic */ m(StreamDetailFragment streamDetailFragment, Subject subject) {
        this.f69825a = streamDetailFragment;
        this.f69826b = subject;
    }

    public final void onClick(View view) {
        StreamDetailFragment.c2(this.f69825a, this.f69826b, view);
    }
}
