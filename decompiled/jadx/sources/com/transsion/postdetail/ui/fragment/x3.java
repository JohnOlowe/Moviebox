package com.transsion.postdetail.ui.fragment;

import com.transsion.user.action.sync.event.CommentEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class x3 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostBaseFragment f58742a;

    public /* synthetic */ x3(RoomPostBaseFragment roomPostBaseFragment) {
        this.f58742a = roomPostBaseFragment;
    }

    public final Object invoke(Object obj) {
        return RoomPostBaseFragment.observeComment$lambda$23(this.f58742a, (CommentEvent) obj);
    }
}
