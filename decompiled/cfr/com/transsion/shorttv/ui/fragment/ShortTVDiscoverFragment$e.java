/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.shorttv.bean.Subject;
import kotlin.jvm.internal.Intrinsics;
import xs.a;

public final class ShortTVDiscoverFragment$e
extends DiffUtil$e {
    ShortTVDiscoverFragment$e() {
    }

    public boolean a(a object, a object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(object2, string2);
        int n8 = ((a)object).d();
        int n9 = 1;
        if (n8 == n9 && (n8 = ((a)object2).d()) == n9) {
            object = ((a)object).b();
            n8 = 0;
            string2 = null;
            if (object != null) {
                object = ((Subject)object).getSubjectId();
            } else {
                bl = false;
                object = null;
            }
            object2 = ((a)object2).b();
            if (object2 != null) {
                string2 = ((Subject)object2).getSubjectId();
            }
            bl = Intrinsics.c(object, string2);
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public boolean b(a object, a object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(object2, string2);
        int n8 = ((a)object).d();
        int n9 = ((a)object2).d();
        if (n8 != n9) {
            bl = false;
            object = null;
        } else {
            n8 = ((a)object).d();
            if (n8 == (n9 = 1)) {
                object = ((a)object).b();
                n8 = 0;
                string2 = null;
                if (object != null) {
                    object = ((Subject)object).getSubjectId();
                } else {
                    bl = false;
                    object = null;
                }
                object2 = ((a)object2).b();
                if (object2 != null) {
                    string2 = ((Subject)object2).getSubjectId();
                }
                bl = Intrinsics.c(object, string2);
            } else {
                bl = Intrinsics.c(object, object2);
            }
        }
        return bl;
    }
}

