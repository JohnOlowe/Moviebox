/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ t(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (View)object;
        return StreamDetailFragment.l0(streamDetailFragment, (View)object);
    }
}

