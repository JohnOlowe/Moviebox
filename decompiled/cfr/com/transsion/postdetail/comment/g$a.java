/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import android.text.Editable;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.comment.g;
import com.transsion.postdetail.comment.i0;
import kotlin.jvm.internal.Intrinsics;
import ro.a;

public final class g$a {
    private final Context a;
    private a b;

    public g$a(Context object) {
        Intrinsics.h(object, "context");
        this.a = object;
        this.b = object = new a();
    }

    public final g a() {
        Object object = this.a;
        g g9 = new g((Context)object, null);
        object = this.b;
        g9.k((a)object);
        return g9;
    }

    public final g$a b(Editable editable) {
        a a9 = this.b;
        if (a9 != null) {
            a9.g(editable);
        }
        return this;
    }

    public final g$a c(i0 i02) {
        a a9 = this.b;
        if (a9 != null) {
            a9.f(i02);
        }
        return this;
    }

    public final g$a d(int n8) {
        a a9 = this.b;
        if (a9 != null) {
            a9.h(n8);
        }
        return this;
    }

    public final g$a e(CommentBean commentBean) {
        a a9 = this.b;
        if (a9 != null) {
            a9.i(commentBean);
        }
        return this;
    }
}

