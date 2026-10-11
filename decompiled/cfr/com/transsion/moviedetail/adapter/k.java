/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import com.transsion.moviedetail.adapter.l;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ l a;

    public /* synthetic */ k(l l8) {
        this.a = l8;
    }

    public final Object invoke(Object object) {
        l l8 = this.a;
        object = (AddToDownloadEvent)object;
        return l.B1(l8, (AddToDownloadEvent)object);
    }
}

