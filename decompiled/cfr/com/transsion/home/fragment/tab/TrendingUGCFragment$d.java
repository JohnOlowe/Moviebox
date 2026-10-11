/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCFragment$d
extends DiffUtil$e {
    TrendingUGCFragment$d() {
    }

    public boolean a(OperateItem object, OperateItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((OperateItem)object).getFeedsSubject();
        String string2 = null;
        object = object != null ? ((Subject)object).getSubjectId() : null;
        object = String.valueOf(object);
        object2 = ((OperateItem)object2).getFeedsSubject();
        if (object2 != null) {
            string2 = ((Subject)object2).getSubjectId();
        }
        object2 = String.valueOf(string2);
        return Intrinsics.c(object, object2);
    }

    public boolean b(OperateItem object, OperateItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((OperateItem)object).getType();
        object2 = ((OperateItem)object2).getType();
        return Intrinsics.c(object, object2);
    }
}

