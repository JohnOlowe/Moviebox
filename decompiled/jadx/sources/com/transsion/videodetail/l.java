package com.transsion.videodetail;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StreamDetailFragment f69821a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f69822b;

    public /* synthetic */ l(StreamDetailFragment streamDetailFragment, Subject subject) {
        this.f69821a = streamDetailFragment;
        this.f69822b = subject;
    }

    public final void onClick(View view) {
        StreamDetailFragment.b2(this.f69821a, this.f69822b, view);
    }
}
