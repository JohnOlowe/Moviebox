/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.R$layout;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public abstract class p {
    public static final void a(boolean bl, String string2) {
        String string3 = "string";
        Intrinsics.h(string2, string3);
        if (bl) {
            b$a b$a = b.a;
            int n8 = R$layout.toast_success_layout;
            int n9 = 24;
            int n10 = 17;
            b$a.h(b$a, n8, string2, n10, 0, 0, n9, null);
        } else {
            b$a b$a = b.a;
            int n11 = R$layout.toast_warning_layout;
            int n12 = 24;
            int n13 = 17;
            b$a.h(b$a, n11, string2, n13, 0, 0, n12, null);
        }
    }
}

