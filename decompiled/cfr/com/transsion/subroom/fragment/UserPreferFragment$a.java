/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.mb.config.download.UserPreferOption;
import kotlin.jvm.internal.Intrinsics;

public final class UserPreferFragment$a
extends DiffUtil$e {
    UserPreferFragment$a() {
    }

    public boolean a(UserPreferOption object, UserPreferOption object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((UserPreferOption)object).getId();
        object2 = ((UserPreferOption)object2).getId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(UserPreferOption object, UserPreferOption object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((UserPreferOption)object).getId();
        object2 = ((UserPreferOption)object2).getId();
        return Intrinsics.c(object, object2);
    }
}

