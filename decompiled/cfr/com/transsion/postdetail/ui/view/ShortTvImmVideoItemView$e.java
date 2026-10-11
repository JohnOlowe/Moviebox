/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.share.share.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvImmVideoItemView$e
implements a {
    final /* synthetic */ ShortTvImmVideoItemView a;

    ShortTvImmVideoItemView$e(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        this.a = shortTvImmVideoItemView;
    }

    public void a(String string2, PostType postType) {
        Intrinsics.h(string2, "id");
    }

    public void b(String string2) {
        ShortTvImmVideoItemView.access$finishAfterReport(this.a, string2);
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
    }
}

