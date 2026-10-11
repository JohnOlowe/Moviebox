package com.transsion.moviedetail.viewmodel;

import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HotViewModel f56357a;

    public /* synthetic */ c(HotViewModel hotViewModel) {
        this.f56357a = hotViewModel;
    }

    public final Object invoke(Object obj) {
        return HotViewModel.i0(this.f56357a, (PublishEvent) obj);
    }
}
