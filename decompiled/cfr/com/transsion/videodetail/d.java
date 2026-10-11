/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

public final class d
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ a b;
    public final /* synthetic */ FloatActionType c;
    public final /* synthetic */ StreamDetailFragment d;

    public /* synthetic */ d(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, StreamDetailFragment streamDetailFragment) {
        this.a = fragmentActivity;
        this.b = a9;
        this.c = floatActionType;
        this.d = streamDetailFragment;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        a a9 = this.b;
        FloatActionType floatActionType = this.c;
        StreamDetailFragment streamDetailFragment = this.d;
        StreamDetailFragment.k0(fragmentActivity, a9, floatActionType, streamDetailFragment);
    }
}

