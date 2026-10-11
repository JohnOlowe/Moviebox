/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget.expand;

import android.view.ViewTreeObserver;
import com.transsion.ugcvideodetail.widget.expand.UGCImmExpandView;

class UGCImmExpandView$a
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ UGCImmExpandView a;

    UGCImmExpandView$a(UGCImmExpandView uGCImmExpandView) {
        this.a = uGCImmExpandView;
    }

    public void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        UGCImmExpandView uGCImmExpandView = this.a;
        CharSequence charSequence = UGCImmExpandView.f(uGCImmExpandView);
        uGCImmExpandView.setTitle(charSequence);
        UGCImmExpandView.g(this.a, true);
    }
}

