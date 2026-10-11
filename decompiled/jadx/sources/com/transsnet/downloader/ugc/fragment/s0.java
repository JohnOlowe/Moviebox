package com.transsnet.downloader.ugc.fragment;

import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class s0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCStaggeredListBaseFragment f71807a;

    public /* synthetic */ s0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        this.f71807a = uGCStaggeredListBaseFragment;
    }

    public final Object invoke(Object obj) {
        return UGCStaggeredListBaseFragment.I0(this.f71807a, (DownloadRefreshEvent) obj);
    }
}
