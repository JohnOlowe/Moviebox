package com.transsion.postdetail.ui.fragment;

import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class y3 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostBaseFragment f58749a;

    public /* synthetic */ y3(RoomPostBaseFragment roomPostBaseFragment) {
        this.f58749a = roomPostBaseFragment;
    }

    public final Object invoke(Object obj) {
        return RoomPostBaseFragment.observeLike$lambda$29(this.f58749a, (LikeEvent) obj);
    }
}
