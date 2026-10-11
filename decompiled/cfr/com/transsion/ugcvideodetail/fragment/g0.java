/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

public final class g0
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ a b;
    public final /* synthetic */ FloatActionType c;
    public final /* synthetic */ UGCLocalVideoDetailFragment d;

    public /* synthetic */ g0(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        this.a = fragmentActivity;
        this.b = a9;
        this.c = floatActionType;
        this.d = uGCLocalVideoDetailFragment;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        a a9 = this.b;
        FloatActionType floatActionType = this.c;
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment = this.d;
        UGCLocalVideoDetailFragment.X0(fragmentActivity, a9, floatActionType, uGCLocalVideoDetailFragment);
    }
}

