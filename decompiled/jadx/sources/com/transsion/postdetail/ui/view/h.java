package com.transsion.postdetail.ui.view;

import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58964a;

    public /* synthetic */ h(ImmVideoItemView immVideoItemView) {
        this.f58964a = immVideoItemView;
    }

    public final Object invoke(Object obj) {
        return ImmVideoItemView.M(this.f58964a, (LikeEvent) obj);
    }
}
