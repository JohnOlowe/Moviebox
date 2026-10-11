/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.share;

import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;

public abstract class a$a {
    public static /* synthetic */ void a(a object, String string2, PostType postType, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                postType = null;
            }
            object.a(string2, postType);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        throw object;
    }

    public static void b(a a9, String string2) {
    }

    public static void c(a a9, String string2) {
    }
}

