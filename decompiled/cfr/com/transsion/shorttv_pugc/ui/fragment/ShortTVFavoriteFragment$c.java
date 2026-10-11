/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.shorttv_pugc.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVFavoriteFragment$c
extends DiffUtil$e {
    ShortTVFavoriteFragment$c() {
    }

    public boolean a(Subject object, Subject object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((Subject)object).getSubjectId();
        object2 = ((Subject)object2).getSubjectId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(Subject subject, Subject subject2) {
        Intrinsics.h(subject, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(subject2, string2);
        int n8 = subject.hashCode();
        int n9 = subject2.hashCode();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            subject = null;
        }
        return n8;
    }
}

