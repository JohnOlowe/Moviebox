package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.R$layout;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

/* compiled from: source */
public abstract class p {
    public static final void a(boolean z10, String str) {
        Intrinsics.h(str, "string");
        if (z10) {
            b.a.h(b.f35468a, R$layout.toast_success_layout, str, 17, 0, 0, 24, (Object) null);
        } else {
            b.a.h(b.f35468a, R$layout.toast_warning_layout, str, 17, 0, 0, 24, (Object) null);
        }
    }
}
