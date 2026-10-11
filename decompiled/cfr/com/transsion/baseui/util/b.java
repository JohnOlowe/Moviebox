/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

public abstract class b {
    /*
     * WARNING - void declaration
     */
    public static final boolean a(Context object) {
        void var2_5;
        String string2 = "<this>";
        Intrinsics.h(object, string2);
        object = ((Context)object).getResources().getConfiguration();
        int bl = ((Configuration)object).screenLayout & 0xF;
        int n8 = 3;
        if (bl >= n8) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            object = null;
        }
        return (boolean)var2_5;
    }
}

