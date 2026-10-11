package com.transsion.moviedetail.fragment;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MovieDetailFragment f56052a;

    public /* synthetic */ a0(MovieDetailFragment movieDetailFragment) {
        this.f56052a = movieDetailFragment;
    }

    public final Object invoke(Object obj) {
        return MovieDetailFragment.w1(this.f56052a, (AddToDownloadEvent) obj);
    }
}
