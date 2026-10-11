/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.bean.CommentBody;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.functions.Function2;

public final class e
implements Function2 {
    public final /* synthetic */ CommentBody a;
    public final /* synthetic */ CommentFragment b;

    public /* synthetic */ e(CommentBody commentBody, CommentFragment commentFragment) {
        this.a = commentBody;
        this.b = commentFragment;
    }

    public final Object invoke(Object object, Object object2) {
        CommentBody commentBody = this.a;
        CommentFragment commentFragment = this.b;
        object = (String)object;
        object2 = (String)object2;
        return CommentFragment.i0(commentBody, commentFragment, (String)object, (String)object2);
    }
}

