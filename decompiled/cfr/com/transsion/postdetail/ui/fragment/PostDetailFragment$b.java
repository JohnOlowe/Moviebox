/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Intent;
import com.transsion.postdetail.ui.fragment.PostDetailFragment;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.share.share.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class PostDetailFragment$b
implements a {
    final /* synthetic */ PostDetailFragment a;

    PostDetailFragment$b(PostDetailFragment postDetailFragment) {
        this.a = postDetailFragment;
    }

    public void a(String string2, PostType postType) {
        Intrinsics.h(string2, "id");
        PostDetailFragment.access$getViewModel(this.a).r(string2);
    }

    public void b(String object) {
        Intent intent = new Intent();
        String string2 = "id";
        intent.putExtra(string2, (String)object);
        object = com.blankj.utilcode.util.a.b();
        if (object != null) {
            ((Activity)object).finish();
        }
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

