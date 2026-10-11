/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.shorttv_pugc.base.widget.e;

public final class d
implements View.OnTouchListener {
    public final /* synthetic */ e a;

    public /* synthetic */ d(e e9) {
        this.a = e9;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return e.a(this.a, view, motionEvent);
    }
}

