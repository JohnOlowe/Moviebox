package com.transsion.postdetail.ui.fragment;

import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class r2 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostDetailFragment f58697a;

    public /* synthetic */ r2(PostDetailFragment postDetailFragment) {
        this.f58697a = postDetailFragment;
    }

    public final Object invoke(Object obj) {
        return PostDetailFragment.observeLike$lambda$28(this.f58697a, (LikeEvent) obj);
    }
}
