/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.StreamDetailFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ w(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (List)object;
        return StreamDetailFragment.B0(streamDetailFragment, (List)object);
    }
}

