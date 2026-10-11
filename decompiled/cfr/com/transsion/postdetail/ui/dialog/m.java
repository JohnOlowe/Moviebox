/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.view.View;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ PostConfirmDialog a;

    public /* synthetic */ m(PostConfirmDialog postConfirmDialog) {
        this.a = postConfirmDialog;
    }

    public final void onClick(View view) {
        PostConfirmDialog.n0(this.a, view);
    }
}

