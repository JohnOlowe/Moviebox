/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.os.Bundle;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CommentDeleteDialogFragment$a {
    private CommentDeleteDialogFragment$a() {
    }

    public /* synthetic */ CommentDeleteDialogFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final CommentDeleteDialogFragment a(String string2, String string3, String string4) {
        Intrinsics.h(string4, "content");
        CommentDeleteDialogFragment commentDeleteDialogFragment = new CommentDeleteDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("commentId", string2);
        bundle.putString("TOPIC_TYPE", string3);
        bundle.putString("comment_content", string4);
        commentDeleteDialogFragment.setArguments(bundle);
        return commentDeleteDialogFragment;
    }
}

