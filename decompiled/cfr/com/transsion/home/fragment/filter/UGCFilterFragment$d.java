/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.home.bean.UGCFilterVideoItem;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterFragment$d
extends DiffUtil$e {
    UGCFilterFragment$d() {
    }

    public boolean a(UGCFilterVideoItem object, UGCFilterVideoItem object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        String string2 = ((UGCFilterVideoItem)object).getVideoId();
        String string3 = ((UGCFilterVideoItem)object2).getVideoId();
        boolean bl2 = Intrinsics.c(string2, string3);
        if (bl2 && (bl = Intrinsics.c(object = ((UGCFilterVideoItem)object).getTitle(), object2 = ((UGCFilterVideoItem)object2).getTitle()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public boolean b(UGCFilterVideoItem object, UGCFilterVideoItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((UGCFilterVideoItem)object).getVideoId();
        object2 = ((UGCFilterVideoItem)object2).getVideoId();
        return Intrinsics.c(object, object2);
    }
}

