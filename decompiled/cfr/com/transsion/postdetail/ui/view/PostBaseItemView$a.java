/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.moviedetailapi.bean.Image;
import kotlin.jvm.internal.Intrinsics;

public final class PostBaseItemView$a
extends DiffUtil$e {
    PostBaseItemView$a() {
    }

    public boolean a(Image object, Image object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((Image)object).getUrl();
        object2 = ((Image)object2).getUrl();
        return Intrinsics.c(object, object2);
    }

    public boolean b(Image object, Image object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((Image)object).getUrl();
        object2 = ((Image)object2).getUrl();
        return Intrinsics.c(object, object2);
    }
}

