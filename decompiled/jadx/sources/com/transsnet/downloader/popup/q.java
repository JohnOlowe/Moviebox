package com.transsnet.downloader.popup;

import android.view.View;
import com.blankj.utilcode.util.y;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f71564a = new q();

    private q() {
    }

    public final int[] a(View view, View view2) {
        Intrinsics.h(view, "anchorView");
        Intrinsics.h(view2, "contentView");
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int c11 = y.c();
        int e11 = y.e();
        view2.measure(0, 0);
        int measuredHeight = view2.getMeasuredHeight();
        int measuredWidth = view2.getMeasuredWidth();
        int i11 = iArr2[1];
        if ((c11 - i11) - height < measuredHeight) {
            iArr[0] = e11 - measuredWidth;
            iArr[1] = i11 - measuredHeight;
        } else {
            iArr[0] = e11 - measuredWidth;
            iArr[1] = i11 + height;
        }
        return iArr;
    }
}
