/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.startup.pref.consume.c;
import gl.z;

public final class TrendingFragment$c
implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ TrendingFragment a;

    TrendingFragment$c(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    public boolean onPreDraw() {
        Object object = (z)this.a.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnPreDrawListener(this);
        }
        object = c.a;
        FragmentActivity fragmentActivity = this.a.getActivity();
        ((c)object).o(fragmentActivity);
        return true;
    }
}

