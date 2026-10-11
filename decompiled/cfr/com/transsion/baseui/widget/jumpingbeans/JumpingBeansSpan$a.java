/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.jumpingbeans;

import android.animation.TimeInterpolator;

class JumpingBeansSpan$a
implements TimeInterpolator {
    private final float a;

    public JumpingBeansSpan$a(float f9) {
        this.a = f9 = Math.abs(f9);
    }

    public float getInterpolation(float f9) {
        float f10 = this.a;
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            return 0.0f;
        }
        return (float)Math.sin((double)(f9 / f10) * Math.PI);
    }
}

