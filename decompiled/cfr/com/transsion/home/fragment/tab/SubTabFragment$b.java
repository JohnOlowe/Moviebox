/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class SubTabFragment$b
extends DiffUtil$e {
    SubTabFragment$b() {
    }

    public boolean a(OperateItem object, OperateItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((OperateItem)object).getFeedsSubject();
        String string2 = null;
        object = object != null ? ((Subject)object).getSubjectId() : null;
        object2 = ((OperateItem)object2).getFeedsSubject();
        if (object2 != null) {
            string2 = ((Subject)object2).getSubjectId();
        }
        return Intrinsics.c(object, string2);
    }

    public boolean b(OperateItem object, OperateItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((OperateItem)object).getFeedsSubject();
        Integer n8 = null;
        object = object != null ? ((Subject)object).getSubjectType() : null;
        object2 = ((OperateItem)object2).getFeedsSubject();
        if (object2 != null) {
            n8 = ((Subject)object2).getSubjectType();
        }
        return Intrinsics.c(object, n8);
    }
}

