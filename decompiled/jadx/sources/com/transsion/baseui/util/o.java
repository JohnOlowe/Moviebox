package com.transsion.baseui.util;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public static final o f52727a = new o();

    private o() {
    }

    public final void a(View[] viewArr, View.OnClickListener onClickListener) {
        Intrinsics.h(viewArr, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(onClickListener, "click");
        for (View view : viewArr) {
            if (view != null) {
                view.setOnClickListener(onClickListener);
            }
        }
    }
}
