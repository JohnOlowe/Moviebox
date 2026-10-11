package com.transsion.usercenter.setting.labelsfeedback;

import android.content.res.Resources;

/* compiled from: source */
public abstract class a {
    public static final int a(float f11) {
        return (int) (((double) (f11 * Resources.getSystem().getDisplayMetrics().density)) + 0.5d);
    }

    public static final int b(int i11) {
        return (int) (((double) (((float) i11) * Resources.getSystem().getDisplayMetrics().density)) + 0.5d);
    }
}
