/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.content.res.Resources;

public abstract class a {
    public static final int a(float f9) {
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        return (int)((double)(f9 * f10) + 0.5);
    }

    public static final int b(int n8) {
        float f9 = Resources.getSystem().getDisplayMetrics().density;
        return (int)((double)((float)n8 * f9) + 0.5);
    }
}

