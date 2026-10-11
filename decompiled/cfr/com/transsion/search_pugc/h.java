/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import android.content.Context;
import android.os.Build;
import android.text.style.ImageSpan;
import com.transsion.search.R$drawable;
import kotlin.jvm.internal.Intrinsics;

public abstract class h {
    public static final ImageSpan a(Context context) {
        ImageSpan imageSpan;
        String string2 = "context";
        Intrinsics.h(context, string2);
        int n8 = R$drawable.ic_search_result_split;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            n10 = 2;
            imageSpan = new ImageSpan(context, n8, n10);
        } else {
            n10 = 1;
            imageSpan = new ImageSpan(context, n8, n10);
        }
        return imageSpan;
    }
}

