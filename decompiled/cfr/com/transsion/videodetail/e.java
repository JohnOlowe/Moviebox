/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videodetail.StreamDetailFragment;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ StreamDetailFragment a;
    public final /* synthetic */ FragmentActivity b;

    public /* synthetic */ e(StreamDetailFragment streamDetailFragment, FragmentActivity fragmentActivity) {
        this.a = streamDetailFragment;
        this.b = fragmentActivity;
    }

    public final Object invoke(Object object) {
        StreamDetailFragment streamDetailFragment = this.a;
        FragmentActivity fragmentActivity = this.b;
        boolean bl = (Boolean)object;
        return StreamDetailFragment.n0(streamDetailFragment, fragmentActivity, bl);
    }
}

