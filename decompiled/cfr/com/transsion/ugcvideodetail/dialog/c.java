/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.view.View;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ UGCImmVideoCommentDialog a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        this.a = uGCImmVideoCommentDialog;
        this.b = view;
    }

    public final void onClick(View view) {
        UGCImmVideoCommentDialog uGCImmVideoCommentDialog = this.a;
        View view2 = this.b;
        UGCImmVideoCommentDialog.q0(uGCImmVideoCommentDialog, view2, view);
    }
}

