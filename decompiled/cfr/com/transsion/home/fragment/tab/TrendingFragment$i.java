/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.tab.TrendingFragment;
import gl.z;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

public final class TrendingFragment$i
implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ TrendingFragment a;

    TrendingFragment$i(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean onPreDraw() {
        Object object;
        block7: {
            Throwable throwable2;
            block6: {
                object = this.a;
                try {
                    // empty try
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                object = ((Fragment)object).getActivity();
                if (object != null) {
                    ((ComponentActivity)object).reportFullyDrawn();
                    object = Unit.a;
                } else {
                    object = null;
                }
                Result.constructor-impl(object);
                break block7;
            }
            object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        object = (z)this.a.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnPreDrawListener(this);
        }
        return true;
    }
}

