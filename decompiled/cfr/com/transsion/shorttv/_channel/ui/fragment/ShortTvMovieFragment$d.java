/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvMovieFragment$d
extends DiffUtil$e {
    ShortTvMovieFragment$d() {
    }

    public boolean a(ShortTvMovieItem object, ShortTvMovieItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((ShortTvMovieItem)object).getSubjectId();
        object2 = ((ShortTvMovieItem)object2).getSubjectId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(ShortTvMovieItem serializable, ShortTvMovieItem serializable2) {
        Intrinsics.h(serializable, "oldItem");
        Intrinsics.h(serializable2, "newItem");
        serializable = serializable.getSubjectType();
        serializable2 = serializable2.getSubjectType();
        return Intrinsics.c(serializable, serializable2);
    }
}

