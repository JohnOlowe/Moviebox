/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;

public final class d
implements Runnable {
    public final /* synthetic */ ImmVideoCommentDialog a;
    public final /* synthetic */ AppCompatTextView b;

    public /* synthetic */ d(ImmVideoCommentDialog immVideoCommentDialog, AppCompatTextView appCompatTextView) {
        this.a = immVideoCommentDialog;
        this.b = appCompatTextView;
    }

    public final void run() {
        ImmVideoCommentDialog immVideoCommentDialog = this.a;
        AppCompatTextView appCompatTextView = this.b;
        ImmVideoCommentDialog.o0(immVideoCommentDialog, appCompatTextView);
    }
}

