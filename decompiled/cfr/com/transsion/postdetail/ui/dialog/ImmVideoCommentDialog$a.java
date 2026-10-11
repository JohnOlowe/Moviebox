/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoCommentDialog$a {
    private ImmVideoCommentDialog$a() {
    }

    public /* synthetic */ ImmVideoCommentDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ ImmVideoCommentDialog b(ImmVideoCommentDialog$a immVideoCommentDialog$a, PostSubjectItem postSubjectItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "";
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        return immVideoCommentDialog$a.a(postSubjectItem, string2, string3, string4);
    }

    public final ImmVideoCommentDialog a(PostSubjectItem object, String object2, String object3, String object4) {
        Intrinsics.h(object2, "commentId");
        ImmVideoCommentDialog immVideoCommentDialog = new ImmVideoCommentDialog();
        object = TuplesKt.a("POST_ITEM", object);
        object2 = TuplesKt.a("comment_id", object2);
        object3 = TuplesKt.a("PAGE_NAME", object3);
        object4 = TuplesKt.a("page_from", object4);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4};
        object = d.b(pairArray);
        immVideoCommentDialog.setArguments((Bundle)object);
        return immVideoCommentDialog;
    }
}

