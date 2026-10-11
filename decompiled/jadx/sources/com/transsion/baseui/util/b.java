package com.transsion.baseui.util;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class b {
    public static final boolean a(Context context) {
        Intrinsics.h(context, "<this>");
        if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
            return true;
        }
        return false;
    }
}
