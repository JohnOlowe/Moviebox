/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCImmVideoCommentDialog$a {
    private UGCImmVideoCommentDialog$a() {
    }

    public /* synthetic */ UGCImmVideoCommentDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCImmVideoCommentDialog a(String object, int n8) {
        UGCImmVideoCommentDialog uGCImmVideoCommentDialog = new UGCImmVideoCommentDialog();
        object = TuplesKt.a("video_id", object);
        Serializable serializable = n8;
        serializable = TuplesKt.a("comment_count", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        uGCImmVideoCommentDialog.setArguments((Bundle)object);
        return uGCImmVideoCommentDialog;
    }
}

