package com.transsion.search_pugc;

import android.content.Context;
import android.os.Build;
import android.text.style.ImageSpan;
import com.transsion.search.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class h {
    public static final ImageSpan a(Context context) {
        Intrinsics.h(context, "context");
        int i11 = R$drawable.ic_search_result_split;
        if (Build.VERSION.SDK_INT >= 29) {
            return new ImageSpan(context, i11, 2);
        }
        return new ImageSpan(context, i11, 1);
    }
}
