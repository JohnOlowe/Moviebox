/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.linear;

import androidx.recyclerview.widget.DiffUtil$e;
import kotlin.jvm.internal.Intrinsics;
import tl.a;

public final class FilterView$a
extends DiffUtil$e {
    FilterView$a() {
    }

    public boolean a(a object, a object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((a)object).c();
        object2 = ((a)object2).c();
        return Intrinsics.c(object, object2);
    }

    public boolean b(a object, a object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((a)object).b();
        object2 = ((a)object2).b();
        return Intrinsics.c(object, object2);
    }
}

