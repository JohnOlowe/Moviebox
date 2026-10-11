package com.transsion.room.viewmodel;

import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomHotViewModel f60718a;

    public /* synthetic */ l(RoomHotViewModel roomHotViewModel) {
        this.f60718a = roomHotViewModel;
    }

    public final Object invoke(Object obj) {
        return RoomHotViewModel.c0(this.f60718a, (PublishEvent) obj);
    }
}
