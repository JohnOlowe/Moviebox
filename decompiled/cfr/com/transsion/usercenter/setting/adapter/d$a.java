/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import androidx.recyclerview.widget.DiffUtil$e;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

public final class d$a
extends DiffUtil$e {
    d$a() {
    }

    public boolean a(b object, b object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((b)object).b();
        object2 = ((b)object2).b();
        return Intrinsics.c(object, object2);
    }

    public boolean b(b b9, b b10) {
        Intrinsics.h(b9, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(b10, string2);
        int n8 = b9.i();
        int n9 = b10.i();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            b9 = null;
        }
        return n8;
    }
}

