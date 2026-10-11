/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import com.transsion.moviedetail.adapter.n;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ n a;

    public /* synthetic */ m(n n8) {
        this.a = n8;
    }

    public final Object invoke(Object object) {
        n n8 = this.a;
        object = (AddToDownloadEvent)object;
        return n.B1(n8, (AddToDownloadEvent)object);
    }
}

