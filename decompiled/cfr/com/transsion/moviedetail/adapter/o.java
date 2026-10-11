/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import com.transsion.moviedetail.adapter.p;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ p a;

    public /* synthetic */ o(p p8) {
        this.a = p8;
    }

    public final Object invoke(Object object) {
        p p8 = this.a;
        object = (AddToDownloadEvent)object;
        return p.B1(p8, (AddToDownloadEvent)object);
    }
}

