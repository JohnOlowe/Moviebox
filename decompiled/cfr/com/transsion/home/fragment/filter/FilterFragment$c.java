/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.home.bean.MovieItem;
import kotlin.jvm.internal.Intrinsics;

public final class FilterFragment$c
extends DiffUtil$e {
    FilterFragment$c() {
    }

    public boolean a(MovieItem object, MovieItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((MovieItem)object).getSubjectId();
        object2 = ((MovieItem)object2).getSubjectId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(MovieItem serializable, MovieItem serializable2) {
        Intrinsics.h(serializable, "oldItem");
        Intrinsics.h(serializable2, "newItem");
        serializable = serializable.getSubjectType();
        serializable2 = serializable2.getSubjectType();
        return Intrinsics.c(serializable, serializable2);
    }
}

