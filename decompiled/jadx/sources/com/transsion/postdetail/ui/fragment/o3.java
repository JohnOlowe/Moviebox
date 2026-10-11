package com.transsion.postdetail.ui.fragment;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class o3 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostRecommendFragment f58660a;

    public /* synthetic */ o3(PostRecommendFragment postRecommendFragment) {
        this.f58660a = postRecommendFragment;
    }

    public final Object invoke(Object obj) {
        return PostRecommendFragment.f1(this.f58660a, (AddToDownloadEvent) obj);
    }
}
