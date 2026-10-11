/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

public final class i
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ a b;
    public final /* synthetic */ FloatActionType c;
    public final /* synthetic */ MovieDetailFragment d;

    public /* synthetic */ i(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, MovieDetailFragment movieDetailFragment) {
        this.a = fragmentActivity;
        this.b = a9;
        this.c = floatActionType;
        this.d = movieDetailFragment;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        a a9 = this.b;
        FloatActionType floatActionType = this.c;
        MovieDetailFragment movieDetailFragment = this.d;
        MovieDetailFragment.p0(fragmentActivity, a9, floatActionType, movieDetailFragment);
    }
}

