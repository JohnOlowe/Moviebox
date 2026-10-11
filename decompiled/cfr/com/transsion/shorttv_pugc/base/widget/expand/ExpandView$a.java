/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.expand;

import android.view.ViewTreeObserver;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView;

class ExpandView$a
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ExpandView a;

    ExpandView$a(ExpandView expandView) {
        this.a = expandView;
    }

    public void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ExpandView expandView = this.a;
        CharSequence charSequence = ExpandView.f(expandView);
        expandView.setTitle(charSequence);
        ExpandView.g(this.a, true);
    }
}

