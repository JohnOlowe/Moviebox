/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.StreamDetailFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ c(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (Pair)object;
        return StreamDetailFragment.x0(streamDetailFragment, (Pair)object);
    }
}

