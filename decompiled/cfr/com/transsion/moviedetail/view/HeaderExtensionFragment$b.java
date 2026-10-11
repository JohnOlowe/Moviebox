/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import com.transsion.mbwidget.d;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.share.share.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class HeaderExtensionFragment$b
implements a {
    HeaderExtensionFragment$b() {
    }

    public void a(String string2, PostType postType) {
        Intrinsics.h(string2, "id");
    }

    public void b(String string2) {
        a$a.b(this, string2);
    }

    public void c(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "fileSize");
        Intrinsics.h(string5, "fileImage");
    }

    public void d(String string2) {
        Intrinsics.h(string2, "id");
    }

    public void e(String string2) {
        a$a.c(this, string2);
        d.t(d.a, null, 1, null);
    }
}

