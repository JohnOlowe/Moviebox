/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectListFragment$d
extends DiffUtil$e {
    SubjectListFragment$d() {
    }

    public boolean a(PostSubjectItem object, PostSubjectItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = String.valueOf(((PostSubjectItem)object).getPostId());
        object2 = String.valueOf(((PostSubjectItem)object2).getPostId());
        return Intrinsics.c(object, object2);
    }

    public boolean b(PostSubjectItem object, PostSubjectItem serializable) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(serializable, "newItem");
        object = ((PostSubjectItem)object).getSubject();
        String string2 = null;
        object = object != null ? ((Subject)object).getSubjectId() : null;
        serializable = ((PostSubjectItem)serializable).getSubject();
        if (serializable != null) {
            string2 = ((Subject)serializable).getSubjectId();
        }
        return Intrinsics.c(object, string2);
    }
}

