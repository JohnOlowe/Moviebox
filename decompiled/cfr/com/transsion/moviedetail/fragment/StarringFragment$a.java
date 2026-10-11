/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import android.view.ViewTreeObserver;
import cn.n;
import com.transsion.moviedetail.fragment.StarringFragment;

public final class StarringFragment$a
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ StarringFragment a;

    StarringFragment$a(StarringFragment starringFragment) {
        this.a = starringFragment;
    }

    public void onGlobalLayout() {
        Object object = (n)this.a.getMViewBinding();
        if (object != null && (object = ((n)object).b) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnGlobalLayoutListener(this);
        }
        if ((object = (n)this.a.getMViewBinding()) != null && (object = ((n)object).b) != null && (object = ((View)object).getParent()) != null) {
            object.requestLayout();
        }
    }
}

