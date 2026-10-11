package com.transsion.postdetail.ui.fragment;

import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d4 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostBaseFragment f58560a;

    public /* synthetic */ d4(RoomPostBaseFragment roomPostBaseFragment) {
        this.f58560a = roomPostBaseFragment;
    }

    public final Object invoke(Object obj) {
        return RoomPostBaseFragment.observePublish$lambda$18(this.f58560a, (PublishEvent) obj);
    }
}
