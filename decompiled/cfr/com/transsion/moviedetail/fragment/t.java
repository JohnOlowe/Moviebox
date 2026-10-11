/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ t(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final Object invoke(Object object) {
        FragmentActivity fragmentActivity = this.a;
        boolean bl = (Boolean)object;
        return MovieDetailFragment.v0(fragmentActivity, bl);
    }
}

