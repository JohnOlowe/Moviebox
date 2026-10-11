/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ HotViewModel a;

    public /* synthetic */ c(HotViewModel hotViewModel) {
        this.a = hotViewModel;
    }

    public final Object invoke(Object object) {
        HotViewModel hotViewModel = this.a;
        object = (PublishEvent)object;
        return HotViewModel.P(hotViewModel, (PublishEvent)object);
    }
}

