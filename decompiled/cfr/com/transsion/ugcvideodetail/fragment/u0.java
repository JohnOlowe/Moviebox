/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

public final class u0
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ a b;
    public final /* synthetic */ FloatActionType c;
    public final /* synthetic */ UGCVideoDetailFragment d;

    public /* synthetic */ u0(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = fragmentActivity;
        this.b = a9;
        this.c = floatActionType;
        this.d = uGCVideoDetailFragment;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        a a9 = this.b;
        FloatActionType floatActionType = this.c;
        UGCVideoDetailFragment uGCVideoDetailFragment = this.d;
        UGCVideoDetailFragment.W0(fragmentActivity, a9, floatActionType, uGCVideoDetailFragment);
    }
}

