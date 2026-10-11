/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.KeyEvent;
import android.view.View;
import com.transsion.postdetail.shorttv.widget.ShortTVGuideView;

public final class h
implements View.OnKeyListener {
    public final /* synthetic */ ShortTVGuideView a;

    public /* synthetic */ h(ShortTVGuideView shortTVGuideView) {
        this.a = shortTVGuideView;
    }

    public final boolean onKey(View view, int n8, KeyEvent keyEvent) {
        return ShortTVGuideView.h(this.a, view, n8, keyEvent);
    }
}

