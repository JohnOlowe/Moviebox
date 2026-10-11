package com.transsion.postdetail.util;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f59051a = new e();

    private e() {
    }

    /* access modifiers changed from: private */
    public static final void c(Function0 function0, View view) {
        function0.invoke();
    }

    public final void b(View[] viewArr, Function0 function0) {
        Intrinsics.h(viewArr, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(function0, "click");
        for (View onClickListener : viewArr) {
            onClickListener.setOnClickListener(new d(function0));
        }
    }
}
