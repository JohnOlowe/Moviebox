/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import android.os.Bundle;
import com.transsion.postdetail.comment.ui.CommentListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class CommentListFragment$a {
    private CommentListFragment$a() {
    }

    public /* synthetic */ CommentListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ CommentListFragment b(CommentListFragment$a commentListFragment$a, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        return commentListFragment$a.a(bl);
    }

    public final CommentListFragment a(boolean bl) {
        CommentListFragment commentListFragment = new CommentListFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("arg_embed_in_parent", bl);
        commentListFragment.setArguments(bundle);
        return commentListFragment;
    }
}

