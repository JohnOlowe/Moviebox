/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetail.fragment.ForYouFragment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import sj.a;

public final class ForYouFragment$c
implements a {
    final /* synthetic */ ForYouFragment a;

    ForYouFragment$c(ForYouFragment forYouFragment) {
        this.a = forYouFragment;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        object = this.a;
        try {
            // empty try
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
            return;
        }
        {
            ForYouFragment.r0((ForYouFragment)object, n8, l8);
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
    }
}

