/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.graphics.drawable.BitmapDrawable;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;

    public /* synthetic */ o(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        object = (BitmapDrawable)object;
        return StreamDetailFragment.t0(streamDetailFragment, (BitmapDrawable)object);
    }
}

