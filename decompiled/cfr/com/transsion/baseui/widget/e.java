/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.baseui.widget.f;

public final class e
implements View.OnTouchListener {
    public final /* synthetic */ f a;

    public /* synthetic */ e(f f9) {
        this.a = f9;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return f.a(this.a, view, motionEvent);
    }
}

