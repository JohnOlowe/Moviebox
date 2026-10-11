package com.transsnet.downloader.ugc.fragment;

import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class r0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCStaggeredListBaseFragment f71805a;

    public /* synthetic */ r0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        this.f71805a = uGCStaggeredListBaseFragment;
    }

    public final Object invoke(Object obj) {
        return UGCStaggeredListBaseFragment.H0(this.f71805a, (LocalVideoEvent) obj);
    }
}
