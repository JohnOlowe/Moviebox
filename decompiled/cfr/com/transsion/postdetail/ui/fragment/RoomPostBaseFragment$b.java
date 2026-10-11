/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import kotlin.jvm.internal.Intrinsics;

public final class RoomPostBaseFragment$b
extends DiffUtil$e {
    RoomPostBaseFragment$b() {
    }

    public boolean a(PostSubjectItem object, PostSubjectItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((PostSubjectItem)object).getPostId();
        object2 = ((PostSubjectItem)object2).getPostId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(PostSubjectItem object, PostSubjectItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((PostSubjectItem)object).getPostId();
        object2 = ((PostSubjectItem)object2).getPostId();
        return Intrinsics.c(object, object2);
    }
}

