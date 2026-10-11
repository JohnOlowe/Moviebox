package com.transsion.videodetail;

import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class u implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RestrictTipsDialog f69976a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ StreamDetailFragment f69977b;

    public /* synthetic */ u(RestrictTipsDialog restrictTipsDialog, StreamDetailFragment streamDetailFragment) {
        this.f69976a = restrictTipsDialog;
        this.f69977b = streamDetailFragment;
    }

    public final Object invoke(Object obj) {
        return StreamDetailFragment.D1(this.f69976a, this.f69977b, ((Boolean) obj).booleanValue());
    }
}
