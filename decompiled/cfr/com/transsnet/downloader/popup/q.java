/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.view.View;
import com.blankj.utilcode.util.y;
import kotlin.jvm.internal.Intrinsics;

public final class q {
    public static final q a;

    static {
        q q8;
        a = q8 = new q();
    }

    private q() {
    }

    public final int[] a(View view, View view2) {
        Intrinsics.h(view, "anchorView");
        Intrinsics.h(view2, "contentView");
        int n8 = 2;
        int[] nArray = new int[n8];
        int[] nArray2 = new int[n8];
        view.getLocationOnScreen(nArray2);
        int n9 = view.getHeight();
        int n10 = y.c();
        int n11 = y.e();
        view2.measure(0, 0);
        int n12 = view2.getMeasuredHeight();
        int n13 = view2.getMeasuredWidth();
        int n14 = 1;
        n8 = nArray2[n14];
        n10 = n10 - n8 - n9;
        if (n10 < n12) {
            nArray[0] = n11 -= n13;
            nArray[n14] = n8 -= n12;
        } else {
            nArray[0] = n11 -= n13;
            nArray[n14] = n8 += n9;
        }
        return nArray;
    }
}

